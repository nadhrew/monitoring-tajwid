@extends('admin.layouts.app')

@section('content')
    <div class="mb-10">
        <h1 class="text-3xl font-bold text-slate-800 tracking-tight">User Verification</h1>
        <p class="text-slate-500 mt-1">Review pending registration requests for Teachers and Students.</p>
    </div>

    <!-- Guru Verification Section -->
    <div class="mb-12">
        <div class="flex items-center justify-between mb-4 px-1">
            <h2 class="text-xl font-bold text-slate-800 flex items-center">
                <span class="bg-indigo-100 text-indigo-600 p-2 rounded-lg mr-3">
                    <svg class="w-5 h-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z" />
                    </svg>
                </span>
                Pending Teachers (Guru)
            </h2>
            @if($pending_gurus->count() > 0)
                <span
                    class="px-3 py-1 bg-indigo-50 text-indigo-600 text-xs font-semibold rounded-full border border-indigo-100">
                    {{ $pending_gurus->total() }} Request(s)
                </span>
            @endif
        </div>

        <div class="bg-white rounded-2xl shadow-sm border border-slate-200 overflow-hidden">
            @if($pending_gurus->count() > 0)
                <div class="overflow-x-auto">
                    <table class="w-full text-sm text-left">
                        <thead class="text-xs text-slate-500 uppercase bg-slate-50/50 border-b border-slate-200">
                            <tr>
                                <th scope="col" class="px-6 py-4 font-semibold">Teacher Name</th>
                                <th scope="col" class="px-6 py-4 font-semibold">Username</th>
                                <th scope="col" class="px-6 py-4 font-semibold">Registered</th>
                                <th scope="col" class="px-6 py-4 font-semibold">Certification</th>
                                <th scope="col" class="px-6 py-4 font-semibold text-right">Decisions</th>
                            </tr>
                        </thead>
                        <tbody class="divide-y divide-slate-100">
                            @foreach($pending_gurus as $guru)
                                <tr class="hover:bg-slate-50/80 transition-colors duration-150">
                                    <td class="px-6 py-4 font-medium text-slate-800">
                                        {{ $guru->name }}
                                        @if($guru->certification_details)
                                            <p class="text-xs text-slate-500 font-normal mt-1">
                                                {{ Str::limit($guru->certification_details, 50) }}</p>
                                        @endif
                                    </td>
                                    <td class="px-6 py-4 text-slate-600">{{ $guru->username }}</td>
                                    <td class="px-6 py-4 text-slate-500">{{ $guru->created_at->format('d M Y, H:i') }}</td>
                                    <td class="px-6 py-4">
                                        @if($guru->certification_document)
                                            <a href="{{ Storage::url($guru->certification_document) }}" target="_blank"
                                                class="inline-flex items-center px-3 py-1.5 border border-slate-200 shadow-sm text-xs font-medium rounded-lg text-slate-700 bg-white hover:bg-slate-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-emerald-500 transition-colors">
                                                <svg class="mr-2 h-4 w-4 text-slate-400" fill="none" viewBox="0 0 24 24"
                                                    stroke="currentColor">
                                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                                        d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
                                                </svg>
                                                View Document
                                            </a>
                                        @else
                                            <span class="text-slate-400 italic text-xs">No Document</span>
                                        @endif
                                    </td>
                                    <td class="px-6 py-4 text-right">
                                        <div class="flex items-center justify-end space-x-2">
                                            <form action="{{ route('admin.verifications.approve', $guru->id) }}" method="POST"
                                                class="inline">
                                                @csrf
                                                <button type="submit"
                                                    class="inline-flex items-center px-3 py-1.5 border border-transparent text-xs font-medium rounded-lg shadow-sm text-white bg-emerald-600 hover:bg-emerald-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-emerald-500 transition-all">
                                                    Approve
                                                </button>
                                            </form>
                                            <form action="{{ route('admin.verifications.reject', $guru->id) }}" method="POST"
                                                class="inline"
                                                onsubmit="return confirm('Are you sure you want to reject this account?');">
                                                @csrf
                                                <button type="submit"
                                                    class="inline-flex items-center px-3 py-1.5 border border-slate-200 text-xs font-medium rounded-lg text-rose-600 bg-white hover:bg-rose-50 hover:border-rose-200 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-rose-500 transition-all">
                                                    Reject
                                                </button>
                                            </form>
                                        </div>
                                    </td>
                                </tr>
                            @endforeach
                        </tbody>
                    </table>
                </div>
                <div class="bg-slate-50 px-6 py-3 border-t border-slate-200">
                    {{ $pending_gurus->appends(['santris_page' => request('santris_page')])->links() }}
                </div>
            @else
                <div class="p-10 text-center flex flex-col items-center justify-center">
                    <div class="bg-slate-50 rounded-full p-4 mb-3">
                        <svg class="h-8 w-8 text-slate-300" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
                        </svg>
                    </div>
                    <p class="text-slate-500 font-medium">No pending teacher verifications.</p>
                </div>
            @endif
        </div>
    </div>

    <!-- Santri Verification Section -->
    <div class="mb-8">
        <div class="flex items-center justify-between mb-4 px-1">
            <h2 class="text-xl font-bold text-slate-800 flex items-center">
                <span class="bg-sky-100 text-sky-600 p-2 rounded-lg mr-3">
                    <svg class="w-5 h-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z" />
                    </svg>
                </span>
                Pending Students (Santri)
            </h2>
            @if($pending_santris->count() > 0)
                <span class="px-3 py-1 bg-sky-50 text-sky-600 text-xs font-semibold rounded-full border border-sky-100">
                    {{ $pending_santris->total() }} Request(s)
                </span>
            @endif
        </div>

        <div class="bg-white rounded-2xl shadow-sm border border-slate-200 overflow-hidden">
            @if($pending_santris->count() > 0)
                <div class="overflow-x-auto">
                    <table class="w-full text-sm text-left">
                        <thead class="text-xs text-slate-500 uppercase bg-slate-50/50 border-b border-slate-200">
                            <tr>
                                <th scope="col" class="px-6 py-4 font-semibold">Student Name</th>
                                <th scope="col" class="px-6 py-4 font-semibold">Username</th>
                                <th scope="col" class="px-6 py-4 font-semibold">Registered</th>
                                <th scope="col" class="px-6 py-4 font-semibold">Payment</th>
                                <th scope="col" class="px-6 py-4 font-semibold text-right">Decisions</th>
                            </tr>
                        </thead>
                        <tbody class="divide-y divide-slate-100">
                            @foreach($pending_santris as $santri)
                                <tr class="hover:bg-slate-50/80 transition-colors duration-150">
                                    <td class="px-6 py-4 font-medium text-slate-800">{{ $santri->name }}</td>
                                    <td class="px-6 py-4 text-slate-600">{{ $santri->username }}</td>
                                    <td class="px-6 py-4 text-slate-500">{{ $santri->created_at->format('d M Y, H:i') }}</td>
                                    <td class="px-6 py-4">
                                        @if($santri->payment_proof)
                                            <a href="{{ Storage::url($santri->payment_proof) }}" target="_blank"
                                                class="inline-flex items-center px-3 py-1.5 border border-slate-200 shadow-sm text-xs font-medium rounded-lg text-slate-700 bg-white hover:bg-slate-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-emerald-500 transition-colors">
                                                <svg class="mr-2 h-4 w-4 text-slate-400" fill="none" viewBox="0 0 24 24"
                                                    stroke="currentColor">
                                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                                        d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                                                </svg>
                                                View Proof
                                            </a>
                                        @else
                                            <span class="text-slate-400 italic text-xs">No Proof</span>
                                        @endif
                                    </td>
                                    <td class="px-6 py-4 text-right">
                                        <div class="flex items-center justify-end space-x-2">
                                            <form action="{{ route('admin.verifications.approve', $santri->id) }}" method="POST"
                                                class="inline">
                                                @csrf
                                                <button type="submit"
                                                    class="inline-flex items-center px-3 py-1.5 border border-transparent text-xs font-medium rounded-lg shadow-sm text-white bg-emerald-600 hover:bg-emerald-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-emerald-500 transition-all">
                                                    Approve
                                                </button>
                                            </form>
                                            <form action="{{ route('admin.verifications.reject', $santri->id) }}" method="POST"
                                                class="inline"
                                                onsubmit="return confirm('Are you sure you want to reject this account?');">
                                                @csrf
                                                <button type="submit"
                                                    class="inline-flex items-center px-3 py-1.5 border border-slate-200 text-xs font-medium rounded-lg text-rose-600 bg-white hover:bg-rose-50 hover:border-rose-200 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-rose-500 transition-all">
                                                    Reject
                                                </button>
                                            </form>
                                        </div>
                                    </td>
                                </tr>
                            @endforeach
                        </tbody>
                    </table>
                </div>
                <div class="bg-slate-50 px-6 py-3 border-t border-slate-200">
                    {{ $pending_santris->appends(['gurus_page' => request('gurus_page')])->links() }}
                </div>
            @else
                <div class="p-10 text-center flex flex-col items-center justify-center">
                    <div class="bg-slate-50 rounded-full p-4 mb-3">
                        <svg class="h-8 w-8 text-slate-300" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
                        </svg>
                    </div>
                    <p class="text-slate-500 font-medium">No pending student verifications.</p>
                </div>
            @endif
        </div>
    </div>
@endsection