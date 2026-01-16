<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;
use App\Models\Halaqoh;
use App\Models\Submission;

class DashboardController extends Controller
{
    public function teacherIndex()
    {
        $user = Auth::user();

        // 1. Total Halaqoh
        $totalHalaqoh = Halaqoh::where('teacher_id', $user->id)->count();

        // 2. Total Santri (Unique count across all halaqohs)
        // Adjust logic if a santri can be in multiple halaqohs of same teacher
        // 2. Total Santri (Unique count across all halaqohs)
        // Adjust logic if a santri can be in multiple halaqohs of same teacher
        $totalSantri = Halaqoh::where('teacher_id', $user->id)
            ->withCount('students')
            ->get()
            ->sum('students_count');

        // 3. Recent Submissions
        // Get submissions for tasks in halaqohs owned by this teacher
        $recentSubmissions = Submission::whereHas('task.halaqoh', function ($query) use ($user) {
            $query->where('teacher_id', $user->id);
        })
            ->with(['student', 'task'])
            ->latest('submitted_at')
            ->take(5)
            ->get();

        // 4. Active Halaqohs
        $activeHalaqohs = Halaqoh::where('teacher_id', $user->id)
            ->withCount('students')
            ->latest()
            ->get();

        return response()->json([
            'success' => true,
            'data' => [
                'stats' => [
                    'total_halaqoh' => $totalHalaqoh,
                    'total_santri' => $totalSantri,
                ],
                'recent_submissions' => $recentSubmissions,
                'active_halaqohs' => $activeHalaqohs
            ]
        ]);
    }
}
