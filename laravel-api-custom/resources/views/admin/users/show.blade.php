@extends('admin.layouts.app')

@section('content')
    <div class="mb-6 flex justify-between items-center">
        <div>
            <h1 class="text-3xl font-bold text-gray-800">User Details</h1>
            <p class="text-gray-600">Viewing {{ $user->role }} profile</p>
        </div>
        <a href="{{ route('admin.users.index') }}"
            class="bg-gray-500 text-white px-4 py-2 rounded hover:bg-gray-600">Back</a>
    </div>

    <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
        <!-- Profile Card -->
        <div class="md:col-span-1">
            <div class="bg-white shadow rounded-lg p-6">
                <div class="flex flex-col items-center">
                    <div
                        class="w-32 h-32 bg-gray-200 rounded-full flex items-center justify-center text-4xl font-bold text-gray-500 mb-4">
                        {{ substr($user->name, 0, 1) }}
                    </div>
                    <h2 class="text-xl font-bold text-gray-900">{{ $user->name }}</h2>
                    <p class="text-gray-500">{{ $user->email }}</p>
                    <div class="mt-4">
                        <span
                            class="px-3 py-1 rounded-full text-sm font-semibold {{ $user->role === 'guru' ? 'bg-purple-100 text-purple-800' : 'bg-blue-100 text-blue-800' }}">
                            {{ ucfirst($user->role) }}
                        </span>
                        <span
                            class="ml-2 px-3 py-1 rounded-full text-sm font-semibold {{ $user->status === 'active' ? 'bg-green-100 text-green-800' : ($user->status === 'pending' ? 'bg-yellow-100 text-yellow-800' : 'bg-red-100 text-red-800') }}">
                            {{ ucfirst($user->status) }}
                        </span>
                    </div>
                </div>

                <div class="mt-6 border-t pt-4">
                    <div class="flex justify-between py-2">
                        <span class="font-semibold text-gray-600">Joined</span>
                        <span>{{ $user->created_at->format('M d, Y') }}</span>
                    </div>
                    <!-- Add more details if needed -->
                </div>
            </div>
        </div>

        <!-- Stats / Details -->
        <div class="md:col-span-2">
            <div class="bg-white shadow rounded-lg p-6 mb-6">
                <h3 class="text-lg font-bold text-gray-800 mb-4">Activity Overview</h3>

                @if($user->role === 'guru')
                    <div class="grid grid-cols-3 gap-4">
                        <div class="bg-gray-50 p-4 rounded text-center">
                            <span class="block text-2xl font-bold">{{ $user->halaqohsAsTeacher()->count() }}</span>
                            <span class="text-sm text-gray-500">Halaqohs</span>
                        </div>
                        <!-- Add more stats -->
                    </div>
                @elseif($user->role === 'santri')
                    <div class="grid grid-cols-3 gap-4">
                        <div class="bg-gray-50 p-4 rounded text-center">
                            <span class="block text-2xl font-bold">{{ $user->halaqohsAsStudent()->count() }}</span>
                            <span class="text-sm text-gray-500">Joined Halaqohs</span>
                        </div>
                        <div class="bg-gray-50 p-4 rounded text-center">
                            <span class="block text-2xl font-bold">{{ $user->submissions()->count() }}</span>
                            <span class="text-sm text-gray-500">Submissions</span>
                        </div>
                    </div>
                @endif
            </div>

            @if($user->role === 'guru' && $user->certifications)
                <!-- Certifications -->
                <div class="bg-white shadow rounded-lg p-6">
                    <h3 class="text-lg font-bold text-gray-800 mb-4">Certification Details</h3>
                    <!-- Show certifications logic -->
                </div>
            @endif
        </div>
    </div>
@endsection