<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\User;
use App\Models\Halaqoh;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Response;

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
            fputcsv($handle, ['ID', 'Name', 'Username', 'Role', 'Status', 'Joined Date']);

            foreach ($list as $row) {
                fputcsv($handle, [$row->id, $row->name, $row->username, $row->role, $row->status, $row->created_at]);
            }
            fclose($handle);
        };

        return response()->stream($callback, 200, $headers);
    }

    public function exportHalaqohActivity()
    {
        $headers = [
            'Cache-Control' => 'must-revalidate, post-check=0, pre-check=0',
            'Content-type' => 'text/csv',
            'Content-Disposition' => 'attachment; filename=halaqoh_activity_report.csv',
            'Expires' => '0',
            'Pragma' => 'public'
        ];

        $list = Halaqoh::with(['teacher', 'tasks', 'students'])->withCount(['tasks', 'students'])->get();

        $callback = function () use ($list) {
            $handle = fopen('php://output', 'w');
            fputcsv($handle, [
                'ID',
                'Halaqoh Name',
                'Teacher',
                'Schedule',
                'Students Count',
                'Tasks Created',
                'Created Date'
            ]);

            foreach ($list as $row) {
                fputcsv($handle, [
                    $row->id,
                    $row->name,
                    $row->teacher->name ?? 'Unknown',
                    $row->schedule,
                    $row->students_count,
                    $row->tasks_count,
                    $row->created_at
                ]);
            }
            fclose($handle);
        };

        return response()->stream($callback, 200, $headers);
    }
}
