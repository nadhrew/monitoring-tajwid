@extends('admin.layouts.app')

@section('content')
    <div class="mb-10 flex flex-col sm:flex-row sm:items-center sm:justify-between">
        <div>
            <h1 class="text-3xl font-bold text-slate-800 tracking-tight">Audio Submissions</h1>
             <p class="text-slate-500 mt-1">Review student task submissions and recordings.</p>
        </div>
    </div>

    <div class="bg-white rounded-2xl shadow-sm border border-slate-200 overflow-hidden">
        <div class="overflow-x-auto">
            <table class="w-full text-sm text-left">
                <thead class="text-xs text-slate-500 uppercase bg-slate-50/50 border-b border-slate-200">
                    <tr>
                        <th scope="col" class="px-6 py-4 font-semibold">Submitted At</th>
                        <th scope="col" class="px-6 py-4 font-semibold">Student Info</th>
                        <th scope="col" class="px-6 py-4 font-semibold">Task Details</th>
                        <th scope="col" class="px-6 py-4 font-semibold">Recording</th>
                        <th scope="col" class="px-6 py-4 font-semibold text-right">Actions</th>
                    </tr>
                </thead>
                <tbody class="divide-y divide-slate-100">
                    @forelse($submissions as $submission)
                        <tr class="hover:bg-slate-50/80 transition-colors duration-150 group">
                            <td class="px-6 py-4 whitespace-nowrap text-slate-500">
                                {{ \Carbon\Carbon::parse($submission->submitted_at)->format('d M Y, H:i') }}
                            </td>
                            <td class="px-6 py-4">
                                <div>
                                    <div class="font-semibold text-slate-800">{{ $submission->student->name ?? 'Unknown Student' }}</div>
                                    <div class="text-xs text-slate-500">@ {{ $submission->student->username ?? '-' }}</div>
                                </div>
                            </td>
                            <td class="px-6 py-4">
                                <div class="text-slate-800 font-medium">{{ $submission->task->halaqoh->name ?? 'Deleted Class' }}</div>
                                <div class="text-xs font-semibold text-emerald-600 mt-0.5 bg-emerald-50 inline-block px-1.5 py-0.5 rounded border border-emerald-100">
                                    {{ $submission->task->surah_name ?? 'Unknown Surah' }} :
                                    {{ $submission->task->ayat_start ?? '' }}-{{ $submission->task->ayat_end ?? '' }}
                                </div>
                            </td>
                            <td class="px-6 py-4">
                                @if($submission->audio_file_path)
                                    <div class="flex items-center">
                                        <audio controls class="h-8 w-60 rounded-lg shadow-sm">
                                            <source src="{{ asset('storage/' . $submission->audio_file_path) }}" type="audio/mpeg">
                                            <source src="{{ asset('storage/' . $submission->audio_file_path) }}" type="audio/3gpp">
                                            Your browser does not support the audio element.
                                        </audio>
                                    </div>
                                @else
                                    <span class="inline-flex items-center px-2.5 py-1 rounded-full text-xs font-medium bg-slate-100 text-slate-500">
                                        No Audio
                                    </span>
                                @endif
                            </td>
                            <td class="px-6 py-4 text-right">
                                <form action="{{ route('admin.submissions.destroy', $submission->id) }}" method="POST"
                                    onsubmit="return confirm('Are you sure you want to delete this submission? This cannot be undone.');" class="inline-block opacity-0 group-hover:opacity-100 transition-opacity duration-200">
                                    @csrf
                                    @method('DELETE')
                                    <button type="submit" class="p-1.5 bg-white border border-slate-200 rounded-lg text-slate-400 hover:text-rose-600 hover:border-rose-200 transition-colors shadow-sm" title="Delete Submission">
                                        <svg class="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
                                        </svg>
                                    </button>
                                </form>
                            </td>
                        </tr>
                    @empty
                        <tr>
                            <td colspan="5" class="px-6 py-12 text-center text-slate-500">
                                <div class="flex flex-col items-center justify-center">
                                    <div class="bg-slate-50 rounded-full p-4 mb-3">
                                        <svg class="h-8 w-8 text-slate-300" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11a7 7 0 01-7 7m0 0a7 7 0 01-7-7m7 7v4m0 0H8m4 0h4m-4-8a3 3 0 01-3-3V5a3 3 0 116 0v6a3 3 0 01-3 3z" />
                                        </svg>
                                    </div>
                                    <p class="text-slate-500 font-medium">No audio submissions found.</p>
                                </div>
                            </td>
                        </tr>
                    @endforelse
                </tbody>
            </table>
        </div>

        <div class="px-6 py-4 border-t border-slate-200">
            {{ $submissions->links() }}
        </div>
    </div>
@endsection