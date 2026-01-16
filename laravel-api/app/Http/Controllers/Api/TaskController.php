<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Task;
use Illuminate\Http\Request;

class TaskController extends Controller
{
    public function store(Request $request, $halaqohId)
    {
        $request->validate([
            'title' => 'required',
            'surah_name' => 'required',
            'ayat_start' => 'required|integer',
            'ayat_end' => 'required|integer',
            'deadline' => 'required|date'
        ]);

        $task = Task::create([
            'halaqoh_id' => $halaqohId,
            'title' => $request->title,
            'surah_name' => $request->surah_name,
            'ayat_start' => $request->ayat_start,
            'ayat_end' => $request->ayat_end,
            'notes' => $request->notes ?? $request->description,
            'deadline' => $request->deadline,
            'type' => $request->type ?? 'hafalan'
        ]);

        return response()->json($task, 201);
    }

    public function indexStudent(Request $request)
    {
        // Get tasks from all halaqohs the student is in
        $halaqohIds = $request->user()->halaqohsAsStudent()->pluck('halaqohs.id');

        // Filter out tasks that have been submitted by this user
        return Task::whereIn('halaqoh_id', $halaqohIds)
            ->whereDoesntHave('submissions', function ($query) use ($request) {
                $query->where('student_id', $request->user()->id);
            })
            ->with(['halaqoh'])
            ->orderBy('deadline', 'asc')
            ->get();
    }
}
