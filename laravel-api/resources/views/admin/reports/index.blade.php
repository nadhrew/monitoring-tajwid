@extends('admin.layouts.app')

@section('content')
    <div class="mb-10">
        <h1 class="text-3xl font-bold text-slate-800 tracking-tight">System Reports</h1>
        <p class="text-slate-500 mt-1">Export system data and analytics.</p>
    </div>

    <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
        <!-- User Report -->
        <div
            class="bg-white p-8 rounded-2xl shadow-sm border border-slate-200 hover:shadow-md transition-shadow duration-200 flex flex-col items-start relative overflow-hidden group">
            <div
                class="absolute top-0 right-0 p-8 transform translate-x-1/4 -translate-y-1/4 opacity-10 group-hover:opacity-20 transition-opacity">
                <svg class="w-40 h-40 text-blue-500" fill="currentColor" viewBox="0 0 20 20">
                    <path
                        d="M13 6a3 3 0 11-6 0 3 3 0 016 0zM18 8a2 2 0 11-4 0 2 2 0 014 0zM14 15a4 4 0 00-8 0v3h8v-3zM6 8a2 2 0 11-4 0 2 2 0 014 0zM16 18v-3a5.972 5.972 0 00-.75-2.906A3.005 3.005 0 0119 15v3h-3zM4.75 12.094A5.973 5.973 0 004 15v3H1v-3a3 3 0 013.75-2.906z">
                    </path>
                </svg>
            </div>

            <div class="h-12 w-12 rounded-xl bg-blue-50 flex items-center justify-center text-blue-600 mb-5 relative z-10">
                <svg class="w-6 h-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                        d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z" />
                </svg>
            </div>

            <h3 class="text-xl font-bold text-slate-800 mb-2 relative z-10">User Data Report</h3>
            <p class="text-slate-500 mb-6 text-sm leading-relaxed relative z-10">Export a complete list of all registered
                users (Teachers and Students), including their registration dates, roles, and account status.</p>

            <form action="{{ route('admin.reports.users') }}" method="POST" class="w-full relative z-10 mt-auto">
                @csrf
                <button type="submit"
                    class="w-full bg-blue-600 text-white px-4 py-2.5 rounded-xl hover:bg-blue-700 flex items-center justify-center font-medium shadow-sm active:bg-blue-800 transition-colors">
                    <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"></path>
                    </svg>
                    Download User Report (CSV)
                </button>
            </form>
        </div>

        <!-- Halaqoh Activity Report -->
        <div
            class="bg-white p-8 rounded-2xl shadow-sm border border-slate-200 hover:shadow-md transition-shadow duration-200 flex flex-col items-start relative overflow-hidden group">
            <div
                class="absolute top-0 right-0 p-8 transform translate-x-1/4 -translate-y-1/4 opacity-10 group-hover:opacity-20 transition-opacity">
                <svg class="w-40 h-40 text-emerald-500" fill="currentColor" viewBox="0 0 20 20">
                    <path fill-rule="evenodd"
                        d="M6 2a1 1 0 00-1 1v1H4a2 2 0 00-2 2v10a2 2 0 002 2h12a2 2 0 002-2V6a2 2 0 00-2-2h-1V3a1 1 0 10-2 0v1H7V3a1 1 0 00-1-1zm0 5a1 1 0 000 2h8a1 1 0 100-2H6z"
                        clip-rule="evenodd" />
                </svg>
            </div>

            <div
                class="h-12 w-12 rounded-xl bg-emerald-50 flex items-center justify-center text-emerald-600 mb-5 relative z-10">
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                        d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2m-3 7h3m-3 4h3m-6-4h.01M9 16h.01">
                    </path>
                </svg>
            </div>

            <h3 class="text-xl font-bold text-slate-800 mb-2 relative z-10">Halaqoh Activity Report</h3>
            <p class="text-slate-500 mb-6 text-sm leading-relaxed relative z-10">Generate a comprehensive report on class
                activities, including task submissions, student engagement, and assessment statistics.</p>

            <form action="{{ route('admin.reports.halaqoh-activity') }}" method="POST" class="w-full relative z-10 mt-auto">
                @csrf
                <button type="submit"
                    class="w-full bg-emerald-600 text-white px-4 py-2.5 rounded-xl hover:bg-emerald-700 flex items-center justify-center font-medium shadow-sm active:bg-emerald-800 transition-colors">
                    <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"></path>
                    </svg>
                    Download Activity Report (CSV)
                </button>
            </form>
        </div>
    </div>
@endsection