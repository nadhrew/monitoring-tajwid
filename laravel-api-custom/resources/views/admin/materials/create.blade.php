@extends('admin.layouts.app')

@section('content')
    <div class="mb-6 flex justify-between items-center">
        <div>
            <h1 class="text-3xl font-bold text-gray-800">Add New Material</h1>
        </div>
        <a href="{{ route('admin.materials.index') }}"
            class="bg-gray-500 text-white px-4 py-2 rounded hover:bg-gray-600">Back</a>
    </div>

    <div class="bg-white rounded-lg shadow p-6 max-w-2xl">
        <form action="{{ route('admin.materials.store') }}" method="POST">
            @csrf

            <div class="mb-4">
                <label class="block text-gray-700 text-sm font-bold mb-2">Title</label>
                <input type="text" name="title" class="w-full border p-2 rounded" required>
            </div>

            <div class="mb-4 grid grid-cols-2 gap-4">
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Category</label>
                    <select name="category" class="w-full border p-2 rounded">
                        <option value="Hukum Nun">Hukum Nun</option>
                        <option value="Hukum Mim">Hukum Mim</option>
                        <option value="Mad">Mad</option>
                        <option value="Makhraj">Makhraj</option>
                        <option value="Sifat">Sifat</option>
                        <option value="Lainnya">Lainnya</option>
                    </select>
                </div>
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Type</label>
                    <select name="type" class="w-full border p-2 rounded">
                        <option value="article">Article</option>
                        <option value="video">Video</option>
                        <option value="pdf">PDF</option>
                    </select>
                </div>
            </div>

            <div class="mb-4">
                <label class="block text-gray-700 text-sm font-bold mb-2">URL / Link</label>
                <input type="url" name="url" class="w-full border p-2 rounded" placeholder="https://..." required>
            </div>

            <div class="mb-4">
                <label class="block text-gray-700 text-sm font-bold mb-2">Description</label>
                <textarea name="description" class="w-full border p-2 rounded h-32"></textarea>
            </div>

            <div class="mt-6">
                <button type="submit" class="bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700 w-full">Save
                    Material</button>
            </div>
        </form>
    </div>
@endsection