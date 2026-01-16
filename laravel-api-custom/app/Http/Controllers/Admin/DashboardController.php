<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\User;
use App\Models\Halaqoh;
use App\Models\Submission;

class DashboardController extends Controller
{
    public function index()
    {
        $stats = [
            'total_guru' => User::where('role', 'guru')->count(),
            'total_santri' => User::where('role', 'santri')->count(),
            'pending_verifications' => User::where('role', 'guru')->where('status', 'pending')->count(),
            'active_halaqohs' => Halaqoh::count(),
            'total_submissions' => Submission::count(),
        ];

        $latest_users = User::latest()->take(5)->get();

        return view('admin.dashboard', compact('stats', 'latest_users'));
    }
}
