<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Submission;
use Illuminate\Http\Request;

class SubmissionController extends Controller
{
    public function index()
    {
        $submissions = Submission::with(['task.halaqoh', 'student'])
            ->latest('submitted_at')
            ->paginate(15);

        return view('admin.submissions.index', compact('submissions'));
    }

    public function destroy($id)
    {
        $submission = Submission::findOrFail($id);

        if ($submission->audio_file_path) {
            \Illuminate\Support\Facades\Storage::disk('public')->delete($submission->audio_file_path);
        }

        $submission->delete();

        return redirect()->route('admin.submissions.index')
            ->with('success', 'Submission deleted successfully.');
    }
}
