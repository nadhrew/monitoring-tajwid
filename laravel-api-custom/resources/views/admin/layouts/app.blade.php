<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TajwidMonitor Admin</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        body {
            font-family: 'Inter', sans-serif;
        }
    </style>
</head>

<body class="bg-gray-50 text-gray-900">
    <div class="flex min-h-screen">
        <!-- Sidebar -->
        <aside class="w-64 bg-green-900 text-white flex-shrink-0 hidden md:block">
            <div class="p-6">
                <h1 class="text-2xl font-bold">Tajwid<span class="text-green-400">Monitor</span></h1>
                <p class="text-xs text-green-300 mt-1">Admin Panel</p>
            </div>

            <nav class="mt-6 px-4 space-y-2">
                <a href="{{ route('admin.dashboard') }}"
                    class="block px-4 py-2.5 rounded hover:bg-green-800 {{ request()->routeIs('admin.dashboard') ? 'bg-green-800' : '' }}">
                    Dashboard
                </a>

                <div class="pt-4 pb-2">
                    <p class="px-4 text-xs font-semibold text-green-400 uppercase tracking-wider">Management</p>
                </div>

                <a href="{{ route('admin.users.index') }}"
                    class="block px-4 py-2.5 rounded hover:bg-green-800 {{ request()->routeIs('admin.users.*') ? 'bg-green-800' : '' }}">
                    Users
                </a>

                <a href="{{ route('admin.verifications.index') }}"
                    class="flex justify-between items-center px-4 py-2.5 rounded hover:bg-green-800 {{ request()->routeIs('admin.verifications.*') ? 'bg-green-800' : '' }}">
                    <span>Guru Verification</span>
                    @if(\App\Models\User::where('role', 'guru')->where('status', 'pending')->count() > 0)
                        <span class="bg-red-500 text-white text-xs px-2 py-0.5 rounded-full">
                            {{ \App\Models\User::where('role', 'guru')->where('status', 'pending')->count() }}
                        </span>
                    @endif
                </a>

                <a href="{{ route('admin.materials.index') }}"
                    class="block px-4 py-2.5 rounded hover:bg-green-800 {{ request()->routeIs('admin.materials.*') ? 'bg-green-800' : '' }}">
                    Learning Materials
                </a>

                <a href="{{ route('admin.reports.index') }}"
                    class="block px-4 py-2.5 rounded hover:bg-green-800 {{ request()->routeIs('admin.reports.*') ? 'bg-green-800' : '' }}">
                    Reports
                </a>
            </nav>

            <div class="absolute bottom-0 w-64 p-4 border-t border-green-800">
                <div class="flex items-center">
                    <div class="w-8 h-8 rounded-full bg-green-700 flex items-center justify-center text-sm font-bold">
                        {{ substr(Auth::user()->name ?? 'A', 0, 1) }}
                    </div>
                    <div class="ml-3">
                        <p class="text-sm font-medium">{{ Auth::user()->name ?? 'Admin' }}</p>
                        <form action="{{ route('admin.logout') }}" method="POST" class="inline">
                            @csrf
                            <button type="submit" class="text-xs text-green-300 hover:text-white">Logout</button>
                        </form>
                    </div>
                </div>
            </div>
        </aside>

        <!-- Main Content -->
        <div class="flex-1 flex flex-col">
            <!-- Mobile Header -->
            <header class="md:hidden bg-green-900 text-white p-4 flex justify-between items-center">
                <h1 class="font-bold">TajwidMonitor</h1>
                <button class="p-1">
                    <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                            d="M4 6h16M4 12h16M4 18h16"></path>
                    </svg>
                </button>
            </header>

            <main class="flex-1 p-8 overflow-y-auto">
                @if(session('success'))
                    <div class="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded relative mb-6"
                        role="alert">
                        <strong class="font-bold">Success!</strong>
                        <span class="block sm:inline">{{ session('success') }}</span>
                    </div>
                @endif

                @yield('content')
            </main>
        </div>
    </div>
</body>

</html>