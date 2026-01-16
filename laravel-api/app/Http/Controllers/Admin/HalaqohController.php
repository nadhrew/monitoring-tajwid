<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Halaqoh;
use Illuminate\Http\Request;

class HalaqohController extends Controller
{
    public function index()
    {
        $halaqohs = Halaqoh::with(['teacher', 'students'])->latest()->get();
        return view('admin.halaqohs.index', compact('halaqohs'));
    }
}
