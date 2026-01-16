@extends('admin.layouts.app')

@section('content')
    <div class="mb-6">
        <h1 class="text-3xl font-bold text-gray-800">System Reports</h1>
        <p class="text-gray-600">Export system data</p>
    </div>

    <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
        <!-- User Report -->
        <div class="bg-white p-6 rounded-lg shadow">
            <h3 class="text-lg font-bold text-gray-800 mb-2">User Data Report</h3>
            <p class="text-gray-600 mb-4 text-sm">Export all registered users (Gurus and Santris) including their current
                status and registration dates.</p>
            <form action="{{ route('admin.reports.users') }}" method="POST">
                @csrf
                <button type="submit" class="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700 flex items-center">
                    <svg class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M12 10v6m0 0l-3-3m3 3l3-3m2 8H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z">
                        </path>
                    </svg>
                    Download CSV
                </button>
            </form>
        </div>

        <!-- coming soon -->
        <div class="bg-white p-6 rounded-lg shadow opacity-50">
            <h3 class="text-lg font-bold text-gray-800 mb-2">Halaqoh Activity Report</h3>
            <p class="text-gray-600 mb-4 text-sm">Detailed report on classes, task submissions, and grading statistics.</p>
            <button disabled class="bg-gray-400 text-white px-4 py-2 rounded cursor-not-allowed">Coming Soon</button>
        </div>
    </div>
@endsection