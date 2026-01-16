<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Submission;
use App\Models\Grade;
use App\Models\Task;
use Illuminate\Http\Request;

class SubmissionController extends Controller
{
    public function store(Request $request, $taskId)
    {
        $request->validate([
            'audio_file' => 'required|file|mimes:mp3,wav,m4a',
            'duration' => 'required|integer'
        ]);

        $task = Task::findOrFail($taskId);

        // TODO: Validate user is member of halaqoh

        $path = $request->file('audio_file')->store('submissions', 'public');

        $submission = Submission::create([
            'task_id' => $taskId,
            'student_id' => $request->user()->id,
            'audio_file_path' => $path,
            'duration_seconds' => $request->duration,
            'student_notes' => $request->notes,
            'status' => 'pending',
            'submitted_at' => now()
        ]);

        return response()->json($submission, 201);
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
}
