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
            ->paginate(10);

        return view('admin.verifications.index', compact('pending_gurus'));
    }

    public function approve($id)
    {
        $guru = User::findOrFail($id);

        if ($guru->role !== 'guru') {
            return back()->with('error', 'User is not a Guru.');
        }

        $guru->status = 'active';
        $guru->save();

        // TODO: Send notification email

        return back()->with('success', 'Guru account approved successfully.');
    }

    public function reject($id)
    {
        $guru = User::findOrFail($id);

        if ($guru->role !== 'guru') {
            return back()->with('error', 'User is not a Guru.');
        }

        $guru->status = 'rejected';
        $guru->save();

        // TODO: Send rejection email

        return back()->with('success', 'Guru account rejected.');
    }
}
