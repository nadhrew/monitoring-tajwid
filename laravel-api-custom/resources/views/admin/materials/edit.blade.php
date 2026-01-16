@extends('admin.layouts.app')

@section('content')
    <div class="mb-6 flex justify-between items-center">
        <div>
            <h1 class="text-3xl font-bold text-gray-800">Edit Material</h1>
        </div>
        <a href="{{ route('admin.materials.index') }}"
            class="bg-gray-500 text-white px-4 py-2 rounded hover:bg-gray-600">Back</a>
    </div>

    <div class="bg-white rounded-lg shadow p-6 max-w-2xl">
        <form action="{{ route('admin.materials.update', $material->id) }}" method="POST">
            @csrf
            @method('PUT')

            <div class="mb-4">
                <label class="block text-gray-700 text-sm font-bold mb-2">Title</label>
                <input type="text" name="title" value="{{ $material->title }}" class="w-full border p-2 rounded" required>
            </div>

            <div class="mb-4 grid grid-cols-2 gap-4">
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Category</label>
                    <select name="category" class="w-full border p-2 rounded">
                        @foreach(['Hukum Nun', 'Hukum Mim', 'Mad', 'Makhraj', 'Sifat', 'Lainnya'] as $cat)
                            <option value="{{ $cat }}" {{ $material->category == $cat ? 'selected' : '' }}>{{ $cat }}</option>
                        @endforeach
                    </select>
                </div>
                <div>
                    <label class="block text-gray-700 text-sm font-bold mb-2">Type</label>
                    <select name="type" class="w-full border p-2 rounded">
                        @foreach(['article', 'video', 'pdf'] as $type)
                            <option value="{{ $type }}" {{ $material->type == $type ? 'selected' : '' }}>{{ ucfirst($type) }}
                            </option>
                        @endforeach
                    </select>
                </div>
            </div>

            <div class="mb-4">
                <label class="block text-gray-700 text-sm font-bold mb-2">URL / Link</label>
                <input type="url" name="url" value="{{ $material->url }}" class="w-full border p-2 rounded" required>
            </div>

            <div class="mb-4">
                <label class="block text-gray-700 text-sm font-bold mb-2">Description</label>
                <textarea name="description" class="w-full border p-2 rounded h-32">{{ $material->description }}</textarea>
            </div>

            <div class="mt-6">
                <button type="submit" class="bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700 w-full">Update
                    Material</button>
            </div>
        </form>
    </div>
@endsection