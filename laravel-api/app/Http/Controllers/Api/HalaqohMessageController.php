<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Halaqoh;
use App\Models\Message;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;

class HalaqohMessageController extends Controller
{
    public function index(Request $request, $halaqohId)
    {
        $halaqoh = Halaqoh::findOrFail($halaqohId);
        $user = Auth::user();

        // Check if user is teacher or student of this halaqoh
        $isTeacher = $halaqoh->teacher_id == $user->id;
        $isStudent = $halaqoh->students()->where('student_id', $user->id)->exists();

        if (!$isTeacher && !$isStudent && !$user->isAdmin()) {
            return response()->json(['message' => 'Unauthorized'], 403);
        }

        $messages = Message::where('halaqoh_id', $halaqohId)
            ->with(['user:id,name,avatar'])
            ->orderBy('created_at', 'asc')
            ->get()
            ->filter(function ($message) use ($user) {
                // Filter out messages deleted for this user
                $deletedFor = $message->deleted_for_users ?? [];
                return !in_array($user->id, $deletedFor);
            })
            ->map(function ($message) {
                // Modify content if deleted for everyone
                if ($message->is_deleted_for_everyone) {
                    $message->content = "🚫 Pesan telah dihapus";
                }
                return $message;
            })
            ->values(); // Reset keys after filter

        return response()->json([
            'success' => true,
            'data' => $messages
        ]);
    }

    public function store(Request $request, $halaqohId)
    {
        $request->validate([
            'content' => 'required|string',
        ]);

        $halaqoh = Halaqoh::findOrFail($halaqohId);
        $user = Auth::user();

        // Check if user is teacher or student of this halaqoh
        $isTeacher = $halaqoh->teacher_id == $user->id;
        $isStudent = $halaqoh->students()->where('student_id', $user->id)->exists();

        if (!$isTeacher && !$isStudent && !$user->isAdmin()) {
            return response()->json(['message' => 'Unauthorized'], 403);
        }

        $message = Message::create([
            'halaqoh_id' => $halaqohId,
            'user_id' => $user->id,
            'content' => $request->content,
            'deleted_for_users' => [],
            'is_deleted_for_everyone' => false
        ]);

        return response()->json([
            'success' => true,
            'data' => $message->load(['user:id,name,avatar']),
        ], 201);
    }

    public function destroy(Request $request, $id)
    {
        $message = Message::findOrFail($id);
        $user = Auth::user();
        $type = $request->query('type', 'me'); // 'me' or 'everyone'

        // Allow deletion if user is the sender OR the teacher of the halaqoh
        $isSender = $message->user_id == $user->id;
        $halaqoh = $message->halaqoh;
        $isTeacher = $halaqoh && $halaqoh->teacher_id == $user->id;

        if (!$isSender && !$isTeacher && !$user->isAdmin()) {
            return response()->json(['message' => 'Unauthorized'], 403);
        }

        if ($type === 'everyone') {
            // Only sender (or maybe admin/teacher) can delete for everyone
            if (!($isSender || $isTeacher)) { // Allow teacher to moderate too
                return response()->json(['message' => 'Unauthorized to delete for everyone'], 403);
            }

            $message->delete();

            return response()->json([
                'success' => true,
                'message' => 'Message deleted for everyone'
            ]);

        } else {
            // Delete for me
            $deletedFor = $message->deleted_for_users ?? [];
            if (!in_array($user->id, $deletedFor)) {
                $deletedFor[] = $user->id;
                $message->deleted_for_users = $deletedFor;
                $message->save();
            }

            return response()->json([
                'success' => true,
                'message' => 'Message deleted for you'
            ]);
        }
    }
}
