<!DOCTYPE html>
<html lang="en" class="scroll-smooth">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mumtaz Admin</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <script defer src="https://unpkg.com/alpinejs@3.x.x/dist/cdn.min.js"></script>
    <style>
        body {
            font-family: 'Inter', sans-serif;
            -webkit-font-smoothing: antialiased;
            -moz-osx-font-smoothing: grayscale;
        }

        /* Custom scrollbar */
        ::-webkit-scrollbar {
            width: 6px;
            height: 6px;
        }

        ::-webkit-scrollbar-track {
            background: #f1f5f9;
        }

        ::-webkit-scrollbar-thumb {
            background: #cbd5e1;
            border-radius: 3px;
        }

        ::-webkit-scrollbar-thumb:hover {
            background: #94a3b8;
        }
    </style>
</head>

<body class="bg-slate-50 text-slate-900 antialiased">
    <div x-data="{ sidebarOpen: false }" class="flex h-screen overflow-hidden">

        <!-- Mobile sidebar overlay -->
        <div x-show="sidebarOpen" @click="sidebarOpen = false"
            x-transition:enter="transition-opacity ease-linear duration-300" x-transition:enter-start="opacity-0"
            x-transition:enter-end="opacity-100" x-transition:leave="transition-opacity ease-linear duration-300"
            x-transition:leave-start="opacity-100" x-transition:leave-end="opacity-0"
            class="fixed inset-0 bg-slate-900/80 z-20 lg:hidden"></div>

        <!-- Sidebar -->
        <aside :class="sidebarOpen ? 'translate-x-0' : '-translate-x-full'"
            class="fixed inset-y-0 left-0 z-30 w-64 bg-slate-900 text-white transition-transform duration-300 ease-in-out lg:static lg:translate-x-0 flex flex-col shadow-xl">
            <!-- Logo Section -->
            <div class="flex items-center justify-center h-20 bg-slate-950/50 border-b border-slate-800">
                <div class="flex flex-col items-center">
                    <img src="{{ asset('img/logo.png') }}" alt="Mumtaz Logo"
                        class="h-10 mb-1.5 opacity-90 hover:opacity-100 transition-opacity">
                    <span class="text-[10px] font-bold tracking-[0.2em] text-emerald-400 uppercase">Admin Panel</span>
                </div>
            </div>

            <!-- Navigation -->
            <nav class="flex-1 overflow-y-auto py-6 px-3 space-y-1">
                <a href="{{ route('admin.dashboard') }}"
                    class="group flex items-center px-4 py-3 text-sm font-medium rounded-xl transition-all duration-200 {{ request()->routeIs('admin.dashboard') ? 'bg-emerald-500/10 text-emerald-400 shadow-sm ring-1 ring-emerald-500/20' : 'text-slate-400 hover:bg-slate-800 hover:text-white' }}">
                    <svg class="mr-3 h-5 w-5 {{ request()->routeIs('admin.dashboard') ? 'text-emerald-400' : 'text-slate-500 group-hover:text-white' }}"
                        fill="none" viewBox="0 0 24 24" stroke="currentColor">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M3 12l2-2m0 0l7-7 7 7M5 10v10a1 1 0 001 1h3m10-11l2 2m-2-2v10a1 1 0 01-1 1h-3m-6 0a1 1 0 001-1v-4a1 1 0 011-1h2a1 1 0 011 1v4a1 1 0 001 1m-6 0h6" />
                    </svg>
                    Dashboard
                </a>

                <div class="pt-6 pb-2">
                    <p class="px-4 text-xs font-bold text-slate-500 uppercase tracking-wider">Management System</p>
                </div>

                <a href="{{ route('admin.users.index') }}"
                    class="group flex items-center px-4 py-3 text-sm font-medium rounded-xl transition-all duration-200 {{ request()->routeIs('admin.users.*') ? 'bg-emerald-500/10 text-emerald-400 shadow-sm ring-1 ring-emerald-500/20' : 'text-slate-400 hover:bg-slate-800 hover:text-white' }}">
                    <svg class="mr-3 h-5 w-5 {{ request()->routeIs('admin.users.*') ? 'text-emerald-400' : 'text-slate-500 group-hover:text-white' }}"
                        fill="none" viewBox="0 0 24 24" stroke="currentColor">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z" />
                    </svg>
                    Users
                </a>

                <a href="{{ route('admin.halaqohs.index') }}"
                    class="group flex items-center px-4 py-3 text-sm font-medium rounded-xl transition-all duration-200 {{ request()->routeIs('admin.halaqohs.*') ? 'bg-emerald-500/10 text-emerald-400 shadow-sm ring-1 ring-emerald-500/20' : 'text-slate-400 hover:bg-slate-800 hover:text-white' }}">
                    <svg class="mr-3 h-5 w-5 {{ request()->routeIs('admin.halaqohs.*') ? 'text-emerald-400' : 'text-slate-500 group-hover:text-white' }}"
                        fill="none" viewBox="0 0 24 24" stroke="currentColor">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10" />
                    </svg>
                    Halaqoh
                </a>

                <a href="{{ route('admin.verifications.index') }}"
                    class="group flex items-center justify-between px-4 py-3 text-sm font-medium rounded-xl transition-all duration-200 {{ request()->routeIs('admin.verifications.*') ? 'bg-emerald-500/10 text-emerald-400 shadow-sm ring-1 ring-emerald-500/20' : 'text-slate-400 hover:bg-slate-800 hover:text-white' }}">
                    <div class="flex items-center">
                        <svg class="mr-3 h-5 w-5 {{ request()->routeIs('admin.verifications.*') ? 'text-emerald-400' : 'text-slate-500 group-hover:text-white' }}"
                            fill="none" viewBox="0 0 24 24" stroke="currentColor">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
                        </svg>
                        <span>Verifikasi User</span>
                    </div>
                    @if(\App\Models\User::where('role', 'guru')->where('status', 'pending')->count() > 0)
                        <span
                            class="bg-rose-500 text-white text-[10px] font-bold px-2 py-0.5 rounded-full shadow-sm animate-pulse">
                            {{ \App\Models\User::where('role', 'guru')->where('status', 'pending')->count() }}
                        </span>
                    @endif
                </a>

                <div class="pt-6 pb-2">
                    <p class="px-4 text-xs font-bold text-slate-500 uppercase tracking-wider">Content & Reports</p>
                </div>

                <a href="{{ route('admin.materials.index') }}"
                    class="group flex items-center px-4 py-3 text-sm font-medium rounded-xl transition-all duration-200 {{ request()->routeIs('admin.materials.*') ? 'bg-emerald-500/10 text-emerald-400 shadow-sm ring-1 ring-emerald-500/20' : 'text-slate-400 hover:bg-slate-800 hover:text-white' }}">
                    <svg class="mr-3 h-5 w-5 {{ request()->routeIs('admin.materials.*') ? 'text-emerald-400' : 'text-slate-500 group-hover:text-white' }}"
                        fill="none" viewBox="0 0 24 24" stroke="currentColor">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253" />
                    </svg>
                    Learning Materials
                </a>

                <a href="{{ route('admin.reports.index') }}"
                    class="group flex items-center px-4 py-3 text-sm font-medium rounded-xl transition-all duration-200 {{ request()->routeIs('admin.reports.*') ? 'bg-emerald-500/10 text-emerald-400 shadow-sm ring-1 ring-emerald-500/20' : 'text-slate-400 hover:bg-slate-800 hover:text-white' }}">
                    <svg class="mr-3 h-5 w-5 {{ request()->routeIs('admin.reports.*') ? 'text-emerald-400' : 'text-slate-500 group-hover:text-white' }}"
                        fill="none" viewBox="0 0 24 24" stroke="currentColor">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M9 17v-2m3 2v-4m3 4v-6m2 10H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
                    </svg>
                    Reports
                </a>

                <a href="{{ route('admin.submissions.index') }}"
                    class="group flex items-center px-4 py-3 text-sm font-medium rounded-xl transition-all duration-200 {{ request()->routeIs('admin.submissions.*') ? 'bg-emerald-500/10 text-emerald-400 shadow-sm ring-1 ring-emerald-500/20' : 'text-slate-400 hover:bg-slate-800 hover:text-white' }}">
                    <svg class="mr-3 h-5 w-5 {{ request()->routeIs('admin.submissions.*') ? 'text-emerald-400' : 'text-slate-500 group-hover:text-white' }}"
                        fill="none" viewBox="0 0 24 24" stroke="currentColor">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M19 11a7 7 0 01-7 7m0 0a7 7 0 01-7-7m7 7v4m0 0H8m4 0h4m-4-8a3 3 0 01-3-3V5a3 3 0 116 0v6a3 3 0 01-3 3z" />
                    </svg>
                    Submissions (Audio)
                </a>
            </nav>

            <!-- User Footer -->
            <div class="p-4 border-t border-slate-800 bg-slate-950/30">
                <div class="flex items-center w-full">
                    <div
                        class="h-9 w-9 rounded-full bg-gradient-to-tr from-emerald-500 to-teal-400 flex items-center justify-center text-xs font-bold text-white shadow-lg ring-2 ring-slate-800">
                        {{ substr(Auth::user()->name ?? 'A', 0, 1) }}
                    </div>
                    <div class="ml-3 flex-1 min-w-0">
                        <p class="text-sm font-semibold text-white truncate">{{ Auth::user()->name ?? 'Admin' }}</p>
                        <form action="{{ route('admin.logout') }}" method="POST" class="inline">
                            @csrf
                            <button type="submit"
                                class="text-xs text-slate-400 hover:text-white transition-colors flex items-center mt-0.5">
                                <svg class="w-3 h-3 mr-1" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                        d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1" />
                                </svg>
                                Logout
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </aside>

        <!-- Main Content Wrapper -->
        <div class="flex-1 flex flex-col min-h-screen overflow-hidden bg-slate-50">
            <!-- Mobile Header -->
            <header
                class="lg:hidden bg-white border-b border-slate-200 px-6 py-4 flex justify-between items-center shadow-sm z-10">
                <div class="flex items-center">
                    <img src="{{ asset('img/logo.png') }}" alt="Mumtaz Logo" class="h-8 mr-3">
                    <span class="font-bold text-slate-800 text-lg">Mumtaz</span>
                </div>
                <button @click="sidebarOpen = true"
                    class="text-slate-500 hover:text-slate-700 transition-colors p-2 rounded-lg hover:bg-slate-100">
                    <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M4 6h16M4 12h16M4 18h16"></path>
                    </svg>
                </button>
            </header>

            <!-- Main Content Area -->
            <main class="flex-1 overflow-x-hidden overflow-y-auto p-6 lg:p-10">
                <div class="max-w-7xl mx-auto">
                    @if(session('success'))
                        <div x-data="{ show: true }" x-show="show" x-transition.opacity.duration.500ms
                            class="bg-emerald-50 border border-emerald-200 text-emerald-700 px-4 py-3 rounded-lg shadow-sm mb-6 flex items-center justify-between"
                            role="alert">
                            <div class="flex items-center">
                                <svg class="w-5 h-5 mr-2 text-emerald-500" fill="none" viewBox="0 0 24 24"
                                    stroke="currentColor">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                        d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
                                </svg>
                                <div>
                                    <strong class="font-bold">Success!</strong>
                                    <span class="block sm:inline ml-1">{{ session('success') }}</span>
                                </div>
                            </div>
                            <button @click="show = false" class="text-emerald-500 hover:text-emerald-700"><svg
                                    class="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                        d="M6 18L18 6M6 6l12 12" />
                                </svg></button>
                        </div>
                    @endif

                    @yield('content')
                </div>
            </main>
        </div>
    </div>
</body>

</html>