<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\User;
use Illuminate\Http\Request;

class VerificationController extends Controller
{
    public function index()
    {
        $pending_gurus = User::where('role', 'guru')
            ->where('status', 'pending')
            ->orderBy('created_at', 'asc')
            ->paginate(10, ['*'], 'gurus_page');

        $pending_santris = User::where('role', 'santri')
            ->where('status', 'pending')
            ->orderBy('created_at', 'asc')
            ->paginate(10, ['*'], 'santris_page');

        return view('admin.verifications.index', compact('pending_gurus', 'pending_santris'));
    }

    public function approve($id)
    {
        $user = User::findOrFail($id);

        if (!in_array($user->role, ['guru', 'santri'])) {
            return back()->with('error', 'Invalid user role for verification.');
        }

        $user->status = 'active';
        $user->save();

        // TODO: Send notification email

        return back()->with('success', ucfirst($user->role) . ' account approved successfully.');
    }

    public function reject($id)
    {
        $user = User::findOrFail($id);

        if (!in_array($user->role, ['guru', 'santri'])) {
            return back()->with('error', 'Invalid user role for verification.');
        }

        $user->status = 'rejected';
        $user->save();

        // TODO: Send rejection email

        return back()->with('success', ucfirst($user->role) . ' account rejected.');
    }
}
