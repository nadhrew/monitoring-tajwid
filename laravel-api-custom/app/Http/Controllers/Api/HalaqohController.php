<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Halaqoh;
use Illuminate\Http\Request;
use Illuminate\Support\Str;

class HalaqohController extends Controller
{
    public function indexTeacher(Request $request)
    {
        return $request->user()->halaqohsAsTeacher()->withCount('students')->get();
    }

    public function indexStudent(Request $request)
    {
        return $request->user()->halaqohsAsStudent()->with('teacher')->get();
    }

    public function store(Request $request)
    {
        $request->validate([
            'name' => 'required|string|max:255',
            'schedule' => 'required|string',
        ]);

        $halaqoh = Halaqoh::create([
            'teacher_id' => $request->user()->id,
            'name' => $request->name,
            'schedule' => $request->schedule,
            'day' => $request->day,
            'access_code' => strtoupper(Str::random(6)),
        ]);

        return response()->json($halaqoh, 201);
    }

    public function join(Request $request)
    {
        $request->validate([
            'code' => 'required|string|size:6'
        ]);

        $halaqoh = Halaqoh::where('access_code', $request->code)->first();

        if (!$halaqoh) {
            return response()->json(['message' => 'Invalid code'], 404);
        }

        // Check if already joined
        if ($halaqoh->students()->where('student_id', $request->user()->id)->exists()) {
            return response()->json(['message' => 'Already joined'], 400);
        }

        $halaqoh->students()->attach($request->user()->id);

        return response()->json(['message' => 'Successfully joined halaqoh', 'halaqoh' => $halaqoh]);
    }

    public function show($id)
    {
        return Halaqoh::with(['teacher', 'students'])->findOrFail($id);
    }
}
