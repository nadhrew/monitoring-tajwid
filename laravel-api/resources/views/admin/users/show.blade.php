@extends('admin.layouts.app')

@section('content')
    <div class="mb-6 flex justify-between items-center">
        <div>
            <h1 class="text-3xl font-bold text-gray-800">Detail Pengguna</h1>
            <p class="text-gray-600">Melihat profil {{ $user->role }}</p>
        </div>
        <a href="{{ route('admin.users.index') }}"
            class="bg-gray-500 text-white px-4 py-2 rounded hover:bg-gray-600">Kembali</a>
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
                    <p class="text-gray-500 font-medium">@ {{ $user->username }}</p>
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
                        <span class="font-semibold text-gray-600">Terdaftar pada</span>
                        <span>{{ $user->created_at->format('M d, Y') }}</span>
                    </div>
                    <!-- Add more details if needed -->
                </div>
            </div>
        </div>

        <!-- Stats / Details -->
        <div class="md:col-span-2">
            <div class="bg-white shadow rounded-lg p-6 mb-6">
                <h3 class="text-lg font-bold text-gray-800 mb-4">Gambaran Umum Aktivitas</h3>

                @if($user->role === 'guru')
                    <div class="grid grid-cols-3 gap-4">
                        <div class="bg-gray-50 p-4 rounded text-center">
                            <span class="block text-2xl font-bold">{{ $user->halaqohsAsTeacher()->count() }}</span>
                            <span class="text-sm text-gray-500">Halaqoh yang diampu</span>
                        </div>
                        <!-- Add more stats -->
                    </div>
                @elseif($user->role === 'santri')
                    <div class="grid grid-cols-3 gap-4">
                        <div class="bg-gray-50 p-4 rounded text-center">
                            <span class="block text-2xl font-bold">{{ $user->halaqohsAsStudent()->count() }}</span>
                            <span class="text-sm text-gray-500">Halaqoh yang terdaftar</span>
                        </div>
                        <div class="bg-gray-50 p-4 rounded text-center">
                            <span class="block text-2xl font-bold">{{ $user->submissions()->count() }}</span>
                            <span class="text-sm text-gray-500">Pengumpulan</span>
                        </div>
                    </div>
                @endif
            </div>

            <div class="bg-white shadow rounded-lg p-6">
                <h3 class="text-lg font-bold text-gray-800 mb-4">Dokumen</h3>

                @if($user->role === 'guru')
                    <div class="mb-4">
                        <p class="text-sm font-semibold text-gray-600">Dokumen Sertifikasi</p>
                        @if($user->certification_document)
                            <div class="mt-2">
                                <a href="{{ Storage::url($user->certification_document) }}" target="_blank" class="block">
                                    <img src="{{ Storage::url($user->certification_document) }}" alt="Certification"
                                        class="max-w-xs rounded border border-gray-200 hover:opacity-90 transition-opacity">
                                </a>
                                <a href="{{ Storage::url($user->certification_document) }}" target="_blank"
                                    class="text-blue-600 hover:underline text-sm mt-1 inline-block">
                                    Lihat dokumen
                                </a>
                            </div>
                            @if($user->certification_details)
                                <div class="mt-2 text-sm text-gray-700 bg-gray-50 p-3 rounded">
                                    <strong>Details:</strong> {{ $user->certification_details }}
                                </div>
                            @endif
                        @else
                            <p class="text-sm text-gray-500 italic">Tidak ada dokumen yang diunggah.</p>
                        @endif
                    </div>
                @endif

                @if($user->role === 'santri')
                    <div class="mb-4">
                        <p class="text-sm font-semibold text-gray-600">Bukti Pembayaran</p>
                        @if($user->payment_proof)
                            <div class="mt-2">
                                <a href="{{ Storage::url($user->payment_proof) }}" target="_blank" class="block">
                                    <img src="{{ Storage::url($user->payment_proof) }}" alt="Payment Proof"
                                        class="max-w-xs rounded border border-gray-200 hover:opacity-90 transition-opacity">
                                </a>
                                <a href="{{ Storage::url($user->payment_proof) }}" target="_blank"
                                    class="text-blue-600 hover:underline text-sm mt-1 inline-block">
                                    Lihat bukti pembayaran
                                </a>
                            </div>
                        @else
                            <p class="text-sm text-gray-500 italic">Tidak ada bukti pembayaran yang diunggah.</p>
                        @endif
                    </div>
                @endif
            </div>
        </div>
    </div>
@endsection