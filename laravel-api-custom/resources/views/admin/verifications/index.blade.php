@extends('admin.layouts.app')

@section('content')
    <div class="mb-6">
        <h1 class="text-3xl font-bold text-gray-800">Guru Verification</h1>
        <p class="text-gray-600">Review pending guru registrations</p>
    </div>

    <!-- Pending List -->
    <div class="bg-white rounded-lg shadow overflow-hidden">
        @if($pending_gurus->count() > 0)
            <table class="w-full text-sm text-left text-gray-500">
                <thead class="text-xs text-gray-700 uppercase bg-gray-50">
                    <tr>
                        <th scope="col" class="px-6 py-3">Name</th>
                        <th scope="col" class="px-6 py-3">Email</th>
                        <th scope="col" class="px-6 py-3">Registered At</th>
                        <th scope="col" class="px-6 py-3">Documents</th>
                        <th scope="col" class="px-6 py-3">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    @foreach($pending_gurus as $guru)
                        <tr class="bg-white border-b hover:bg-gray-50">
                            <td class="px-6 py-4 font-medium text-gray-900">{{ $guru->name }}</td>
                            <td class="px-6 py-4">{{ $guru->email }}</td>
                            <td class="px-6 py-4">{{ $guru->created_at->format('d M Y H:i') }}</td>
                            <td class="px-6 py-4">
                                @if($guru->certification_document)
                                    <a href="{{ Storage::url($guru->certification_document) }}" target="_blank"
                                        class="text-blue-600 hover:underline">View Certificate</a>
                                @else
                                    <span class="text-gray-400">No document</span>
                                @endif
                            </td>
                            <td class="px-6 py-4">
                                <div class="flex space-x-2">
                                    <form action="{{ route('admin.verifications.approve', $guru->id) }}" method="POST"
                                        class="inline">
                                        @csrf
                                        <button type="submit"
                                            class="bg-green-600 text-white px-3 py-1 rounded text-xs hover:bg-green-700">Approve</button>
                                    </form>
                                    <form action="{{ route('admin.verifications.reject', $guru->id) }}" method="POST" class="inline"
                                        onsubmit="return confirm('Reject this account?');">
                                        @csrf
                                        <button type="submit"
                                            class="bg-red-600 text-white px-3 py-1 rounded text-xs hover:bg-red-700">Reject</button>
                                    </form>
                                </div>
                            </td>
                        </tr>

                        <!-- Details Row (Simplified) -->
                        @if($guru->certification_details)
                            <tr class="bg-gray-50">
                                <td colspan="5" class="px-6 py-3">
                                    <p class="text-xs font-semibold text-gray-600 mb-1">NOTES:</p>
                                    <p class="text-sm text-gray-800">{{ $guru->certification_details }}</p>
                                </td>
                            </tr>
                        @endif
                    @endforeach
                </tbody>
            </table>

            <div class="px-6 py-4 border-t border-gray-200">
                {{ $pending_gurus->links() }}
            </div>
        @else
            <div class="p-8 text-center">
                <div class="inline-flex items-center justify-center w-16 h-16 rounded-full bg-green-100 mb-4">
                    <svg class="w-8 h-8 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path>
                    </svg>
                </div>
                <h3 class="text-lg font-medium text-gray-900">All caught up!</h3>
                <p class="text-gray-500 mt-1">There are no pending guru verification requests at the moment.</p>
            </div>
        @endif
    </div>
@endsection