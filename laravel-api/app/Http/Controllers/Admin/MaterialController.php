<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Material;
use Illuminate\Http\Request;

class MaterialController extends Controller
{
    public function index()
    {
        $materials = Material::latest()->paginate(10);
        return view('admin.materials.index', compact('materials'));
    }

    public function create()
    {
        return view('admin.materials.create');
    }

    public function store(Request $request)
    {
        $request->validate([
            'title' => 'required',
            'category' => 'required',
            'type' => 'required|in:video,article,pdf',
            'url' => 'required|url', // simplified
        ]);

        Material::create($request->all());

        return redirect()->route('admin.materials.index')->with('success', 'Material created successfully.');
    }

    public function edit($id)
    {
        $material = Material::findOrFail($id);
        return view('admin.materials.edit', compact('material'));
    }

    public function update(Request $request, $id)
    {
        $material = Material::findOrFail($id);

        $request->validate([
            'title' => 'required',
            'category' => 'required',
            'type' => 'required|in:video,article,pdf',
            'url' => 'required|url',
        ]);

        $material->update($request->all());

        return redirect()->route('admin.materials.index')->with('success', 'Material updated successfully.');
    }

    public function destroy($id)
    {
        Material::findOrFail($id)->delete();
        return back()->with('success', 'Material deleted successfully.');
    }
}
