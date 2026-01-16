<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Halaqoh;
use Illuminate\Http\Request;
use Illuminate\Support\Str;

class HalaqohController extends Controller
{
    public function indexTeacher(Request $request)
    {
        return $request->user()->halaqohsAsTeacher()->withCount('students')->get();
    }

    public function indexStudent(Request $request)
    {
        return $request->user()->halaqohsAsStudent()->with('teacher')->get();
    }

    public function store(Request $request)
    {
        $request->validate([
            'name' => 'required|string|max:255',
            'schedule' => 'required|string',
            'description' => 'nullable|string',
        ]);

        // LIMIT: Max 3 Halaqohs per Teacher
        $currentHalaqohCount = $request->user()->halaqohsAsTeacher()->count();
        if ($currentHalaqohCount >= 3) {
            return response()->json(['message' => 'Maksimal 3 halaqoh yang dapat dibuat.'], 403);
        }

        $halaqoh = Halaqoh::create([
            'teacher_id' => $request->user()->id,
            'name' => $request->name,
            'schedule' => $request->schedule,
            'description' => $request->description,
            'day' => $request->day,
            'access_code' => strtoupper(Str::random(6)),
        ]);

        return response()->json($halaqoh, 201);
    }

    public function update(Request $request, $id)
    {
        $halaqoh = $request->user()->halaqohsAsTeacher()->findOrFail($id);

        $request->validate([
            'name' => 'required|string|max:255',
            'schedule' => 'required|string',
            'description' => 'nullable|string',
            'cover_image' => 'nullable|image|max:2048', // Max 2MB
        ]);

        $data = [
            'name' => $request->name,
            'schedule' => $request->schedule,
            'description' => $request->description,
        ];

        // Handle Image Upload
        if ($request->hasFile('cover_image')) {
            $path = $request->file('cover_image')->store('covers', 'public');
            $data['cover_image'] = $path;
        }

        $halaqoh->update($data);

        return response()->json($halaqoh);
    }

    public function join(Request $request)
    {
        $request->validate([
            'code' => 'required|string|size:6'
        ]);

        $halaqoh = Halaqoh::where('access_code', $request->code)->first();

        if (!$halaqoh) {
            return response()->json(['message' => 'Invalid code'], 404);
        }

        // Check if already joined
        if ($halaqoh->students()->where('student_id', $request->user()->id)->exists()) {
            return response()->json(['message' => 'Already joined'], 400);
        }

        // LIMIT: Max 25 Santri per Halaqoh
        $currentStudentCount = $halaqoh->students()->count();
        if ($currentStudentCount >= 25) {
            return response()->json(['message' => 'Halaqoh ini sudah penuh (maksimal 25 santri).'], 403);
        }

        $halaqoh->students()->attach($request->user()->id);

        return response()->json($halaqoh);
    }

    public function show($id)
    {
        $halaqoh = Halaqoh::with(['teacher', 'students'])->findOrFail($id);

        // Calculate stats
        $totalSubmissions = \App\Models\Submission::whereHas('task', function ($q) use ($id) {
            $q->where('halaqoh_id', $id);
        })->count();

        $averageScore = \App\Models\Grade::whereHas('submission.task', function ($q) use ($id) {
            $q->where('halaqoh_id', $id);
        })->avg('total_score') ?? 0;

        $stats = [
            'total_setoran' => $totalSubmissions,
            'average_score' => round($averageScore, 1),
            'active_santri' => $halaqoh->students->count()
        ];

        // Append stats to halaqoh object
        $halaqoh->stats = $stats;

        // Map students to 'members' structure expected by Android
        $halaqoh->members = $halaqoh->students->map(function ($student) use ($id) {
            return [
                'id' => $student->pivot->id ?? 0,
                'halaqoh_id' => $id,
                'santri_id' => $student->id,
                'joined_at' => $student->pivot->created_at ?? null,
                'santri' => $student
            ];
        });

        return response()->json($halaqoh);
    }

    public function refreshCode(Request $request, $id)
    {
        $halaqoh = $request->user()->halaqohsAsTeacher()->findOrFail($id);

        $halaqoh->update([
            'access_code' => strtoupper(Str::random(6))
        ]);

        return response()->json([
            'message' => 'Access code refreshed successfully',
            'access_code' => $halaqoh->access_code
        ]);
    }

    public function removeStudent(Request $request, $id, $studentId)
    {
        $halaqoh = $request->user()->halaqohsAsTeacher()->findOrFail($id);
        $halaqoh->students()->detach($studentId);

        return response()->json(['message' => 'Student removed successfully']);
    }

    public function destroy(Request $request, $id)
    {
        $halaqoh = $request->user()->halaqohsAsTeacher()->findOrFail($id);
        $halaqoh->delete();

        return response()->json(['message' => 'Halaqoh deleted successfully']);
    }

    public function leave(Request $request, $id)
    {
        $halaqoh = Halaqoh::findOrFail($id);

        // Detach the student
        $halaqoh->students()->detach($request->user()->id);

        return response()->json(['message' => 'Berhasil keluar dari halaqoh']);
    }
}
