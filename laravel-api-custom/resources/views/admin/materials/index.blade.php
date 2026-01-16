@extends('admin.layouts.app')

@section('content')
    <div class="mb-6 flex justify-between items-center">
        <div>
            <h1 class="text-3xl font-bold text-gray-800">Learning Materials</h1>
            <p class="text-gray-600">Manage Tajwid resources</p>
        </div>
        <a href="{{ route('admin.materials.create') }}"
            class="bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700">Add New Material</a>
    </div>

    <!-- List -->
    <div class="bg-white rounded-lg shadow overflow-hidden">
        <table class="w-full text-sm text-left text-gray-500">
            <thead class="text-xs text-gray-700 uppercase bg-gray-50">
                <tr>
                    <th scope="col" class="px-6 py-3">Title</th>
                    <th scope="col" class="px-6 py-3">Category</th>
                    <th scope="col" class="px-6 py-3">Type</th>
                    <th scope="col" class="px-6 py-3">Actions</th>
                </tr>
            </thead>
            <tbody>
                @foreach($materials as $material)
                    <tr class="bg-white border-b hover:bg-gray-50">
                        <td class="px-6 py-4 font-medium text-gray-900">{{ $material->title }}</td>
                        <td class="px-6 py-4">{{ $material->category }}</td>
                        <td class="px-6 py-4 uppercase text-xs font-bold">
                            <span class="bg-gray-100 text-gray-800 px-2 py-1 rounded">{{ $material->type }}</span>
                        </td>
                        <td class="px-6 py-4">
                            <div class="flex space-x-2">
                                <a href="{{ route('admin.materials.edit', $material->id) }}"
                                    class="text-blue-600 hover:text-blue-900">Edit</a>
                                <form action="{{ route('admin.materials.destroy', $material->id) }}" method="POST"
                                    onsubmit="return confirm('Delete this material?');" class="inline">
                                    @csrf
                                    @method('DELETE')
                                    <button type="submit" class="text-red-600 hover:text-red-900">Delete</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                @endforeach
            </tbody>
        </table>
        <div class="px-6 py-4 border-t border-gray-200">
            {{ $materials->links() }}
        </div>
    </div>
@endsection