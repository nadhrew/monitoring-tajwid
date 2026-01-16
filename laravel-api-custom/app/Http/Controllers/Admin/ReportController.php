<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\User;
use App\Models\Halaqoh;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Response; // Correct import

class ReportController extends Controller
{
    public function index()
    {
        return view('admin.reports.index');
    }

    public function exportUsers()
    {
        $headers = [
            'Cache-Control' => 'must-revalidate, post-check=0, pre-check=0',
            'Content-type' => 'text/csv',
            'Content-Disposition' => 'attachment; filename=users_report.csv',
            'Expires' => '0',
            'Pragma' => 'public'
        ];

        $list = User::all();
        $callback = function () use ($list) {
            $handle = fopen('php://output', 'w');
            fputcsv($handle, ['ID', 'Name', 'Email', 'Role', 'Status', 'Joined Date']);

            foreach ($list as $row) {
                fputcsv($handle, [$row->id, $row->name, $row->email, $row->role, $row->status, $row->created_at]);
            }
            fclose($handle);
        };

        return response()->stream($callback, 200, $headers);
    }
}
