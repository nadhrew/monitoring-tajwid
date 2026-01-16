<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Submission;
use App\Models\Grade;
use App\Models\Task;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;

class SubmissionController extends Controller
{
    public function store(Request $request, $taskId)
    {
        $request->validate([
            'audio_file' => 'required|file|mimes:mp3,wav,m4a,mp4,3gp', // Expanded mime types
            'duration' => 'required|integer'
        ]);

        $task = Task::findOrFail($taskId);

        // Validate user is member of halaqoh
        $studentId = $request->user()->id;
        $halaqohId = $task->halaqoh_id;

        $isMember = DB::table('halaqoh_members')
            ->where('halaqoh_id', $halaqohId)
            ->where('student_id', $studentId)
            ->exists();

        if (!$isMember) {
            return response()->json(['message' => 'You are not a member of this halaqoh'], 403);
        }

        $path = $request->file('audio_file')->store('submissions', 'public');

        $submission = Submission::create([
            'task_id' => $taskId,
            'student_id' => $studentId,
            'audio_file_path' => $path,
            'duration_seconds' => $request->duration,
            'student_notes' => $request->notes,
            'status' => 'pending',
            'submitted_at' => now()
        ]);

        return response()->json($submission, 201);
    }

    public function index(Request $request)
    {
        $user = $request->user();
        $status = $request->query('status');

        $query = Submission::whereHas('task.halaqoh', function ($q) use ($user) {
            $q->where('teacher_id', $user->id);
        })->with(['student', 'task', 'grade']);

        if ($status) {
            $query->where('status', $status);
        }

        $submissions = $query->latest('submitted_at')->get();

        return response()->json($submissions);
    }

    public function indexByTask($taskId)
    {
        return Submission::where('task_id', $taskId)
            ->with(['student', 'grade'])
            ->get();
    }

    public function grade(Request $request, $id)
    {
        $submission = Submission::findOrFail($id);

        // TODO: Validate teacher owns the halaqoh

        $request->validate([
            'makhraj' => 'required|integer',
            'sifat' => 'required|integer',
            'total_score' => 'required|integer',
            'grade_letter' => 'required|string'
        ]);

        $grade = Grade::updateOrCreate(
            ['submission_id' => $submission->id],
            [
                'teacher_id' => $request->user()->id,
                'score_makhraj' => $request->makhraj,
                'score_sifat' => $request->sifat,
                'score_mad' => $request->mad ?? 0,
                'score_gunnah' => $request->gunnah ?? 0,
                'score_kelancaran' => $request->kelancaran ?? 0,
                'total_score' => $request->total_score,
                'grade_letter' => $request->grade_letter,
                'feedback_notes' => $request->notes
            ]
        );

        $submission->update(['status' => 'graded']);

        return response()->json($grade);
    }
    public function show($id)
    {
        $submission = Submission::with(['task', 'student', 'grade'])->findOrFail($id);
        return response()->json($submission);
    }
}
