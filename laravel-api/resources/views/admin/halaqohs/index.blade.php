@extends('admin.layouts.app')

@section('content')
    <div class="mb-10 flex flex-col sm:flex-row sm:items-center sm:justify-between">
        <div>
            <h1 class="text-3xl font-bold text-slate-800 tracking-tight">Halaqoh Management</h1>
            <p class="text-slate-500 mt-1">List of all Halaqoh (Classes) and their members.</p>
        </div>
    </div>

    <div class="bg-white rounded-2xl shadow-sm border border-slate-200 overflow-hidden">
        <div class="overflow-x-auto">
            <table class="w-full text-sm text-left">
                <thead class="text-xs text-slate-500 uppercase bg-slate-50/50 border-b border-slate-200">
                    <tr>
                        <th scope="col" class="px-6 py-4 font-semibold">Halaqoh Details</th>
                        <th scope="col" class="px-6 py-4 font-semibold">Access Code</th>
                        <th scope="col" class="px-6 py-4 font-semibold">Teacher (Guru)</th>
                        <th scope="col" class="px-6 py-4 font-semibold">Students</th>
                        <th scope="col" class="px-6 py-4 font-semibold">Members List</th>
                    </tr>
                </thead>
                <tbody class="divide-y divide-slate-100">
                    @forelse($halaqohs as $index => $halaqoh)
                        <tr class="hover:bg-slate-50/80 transition-colors duration-150">
                            <td class="px-6 py-4">
                                <div class="font-bold text-slate-800 text-base">{{ $halaqoh->name }}</div>
                            </td>
                            <td class="px-6 py-4">
                                <span class="inline-flex items-center px-2.5 py-1 rounded-lg text-xs font-mono font-medium bg-slate-100 text-slate-700 border border-slate-200 shadow-sm select-all">
                                    {{ $halaqoh->access_code }}
                                </span>
                            </td>
                            <td class="px-6 py-4">
                                <div class="flex items-center">
                                    @if($halaqoh->teacher && $halaqoh->teacher->avatar)
                                        <img class="w-8 h-8 rounded-full mr-3 border border-slate-200 shadow-sm" src="{{ $halaqoh->teacher->avatar }}" alt="{{ $halaqoh->teacher->name }}">
                                    @else
                                        <div class="w-8 h-8 rounded-full bg-indigo-100 text-indigo-600 border border-indigo-200 flex items-center justify-center mr-3 text-xs font-bold shadow-sm">
                                            {{ $halaqoh->teacher ? substr($halaqoh->teacher->name, 0, 1) : '?' }}
                                        </div>
                                    @endif
                                    <span class="font-medium text-slate-700">{{ $halaqoh->teacher ? $halaqoh->teacher->name : 'No assigned teacher' }}</span>
                                </div>
                            </td>
                            <td class="px-6 py-4">
                                <span class="inline-flex items-center px-2.5 py-1 rounded-full text-xs font-medium bg-emerald-50 text-emerald-700 border border-emerald-100">
                                    <svg class="w-3 h-3 mr-1" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z" /></svg>
                                    {{ $halaqoh->students->count() }} Students
                                </span>
                            </td>
                            <td class="px-6 py-4">
                                @if($halaqoh->students->count() > 0)
                                    <div class="flex flex-wrap gap-1.5 max-w-xs">
                                        @foreach($halaqoh->students->take(5) as $student)
                                            <span class="inline-flex items-center px-2 py-0.5 rounded text-xs font-medium bg-slate-50 text-slate-600 border border-slate-200" title="{{ $student->name }}">
                                                {{ Str::limit($student->name, 10) }}
                                            </span>
                                        @endforeach
                                        @if($halaqoh->students->count() > 5)
                                            <span class="inline-flex items-center px-2 py-0.5 rounded text-xs font-medium bg-slate-100 text-slate-500 border border-slate-200">
                                                +{{ $halaqoh->students->count() - 5 }}
                                            </span>
                                        @endif
                                    </div>
                                @else
                                    <span class="text-slate-400 italic text-xs">No students yet</span>
                                @endif
                            </td>
                        </tr>
                    @empty
                        <tr>
                            <td colspan="5" class="px-6 py-12 text-center text-slate-500">
                                <div class="flex flex-col items-center justify-center">
                                    <div class="bg-slate-50 rounded-full p-4 mb-3">
                                        <svg class="h-8 w-8 text-slate-300" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10" />
                                        </svg>
                                    </div>
                                    <p class="text-slate-500 font-medium">No Halaqohs found in the system.</p>
                                </div>
                            </td>
                        </tr>
                    @endforelse
                </tbody>
            </table>
        </div>
    </div>
@endsection
