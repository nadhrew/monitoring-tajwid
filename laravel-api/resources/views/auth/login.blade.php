<!DOCTYPE html>
<html class="light" lang="en">
<head>
    <meta charset="utf-8"/>
    <meta content="width=device-width, initial-scale=1.0" name="viewport"/>
    <title>Mumtaz Admin - Login</title>
    <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
    <link href="https://fonts.googleapis.com/css2?family=Manrope:wght@200;300;400;500;600;700;800&amp;display=swap" rel="stylesheet"/>
    <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght@100..700,0..1&amp;display=swap" rel="stylesheet"/>
    <script id="tailwind-config">
        tailwind.config = {
            darkMode: "class",
            theme: {
                extend: {
                    colors: {
                        "primary": "#1c5f20",
                        "background-light": "#f6f8f6",
                        "background-dark": "#131f14",
                        "emerald-deep": "#1b5e20",
                        "gold-accent": "#c5a059",
                    },
                    fontFamily: {
                        "display": ["Manrope", "sans-serif"]
                    },
                    borderRadius: {
                        "DEFAULT": "0.5rem",
                        "lg": "1rem",
                        "xl": "1.5rem",
                        "full": "9999px"
                    },
                },
            },
        }
    </script>
    <style>
        .geometric-bg {
            background-color: #f6f8f6;
            background-image: radial-gradient(#1c5f2015 1px, transparent 1px);
            background-size: 30px 30px;
        }
        .glass-card {
            background: rgba(255, 255, 255, 0.85);
            backdrop-filter: blur(12px);
            -webkit-backdrop-filter: blur(12px);
            border: 1px solid rgba(255, 255, 255, 0.3);
        }
        .dark .glass-card {
            background: rgba(19, 31, 20, 0.85);
            border: 1px solid rgba(255, 255, 255, 0.1);
        }
        body {
            min-height: max(884px, 100dvh);
        }
    </style>
</head>
<body class="bg-background-light dark:bg-background-dark font-display text-[#101911] dark:text-white transition-colors duration-300">
    <!-- Main Wrapper with Geometric Pattern -->
    <div class="relative flex min-h-screen w-full flex-col items-center justify-center p-4 geometric-bg overflow-x-hidden">
        
        <!-- Header Image / Logo Section -->
        <div class="z-10 w-full max-w-[420px] mb-8 text-center">
            <div class="mx-auto w-24 h-24 bg-primary rounded-full flex items-center justify-center mb-6 shadow-xl shadow-primary/20">
                <span class="material-symbols-outlined text-white text-5xl">mosque</span>
            </div>
            <h1 class="text-3xl font-extrabold text-primary dark:text-emerald-400 tracking-tight">Mumtaz Admin</h1>
        </div>

        <!-- Login Card -->
        <div class="z-10 w-full max-w-[420px] glass-card rounded-xl p-8 shadow-2xl border border-white/50 dark:border-white/10">
            <!-- Headline Text -->
            <div class="text-center mb-8">
                <h2 class="text-[#101911] dark:text-white tracking-tight text-[28px] font-bold leading-tight pb-2">Welcome Back</h2>
                <p class="text-[#5a8c5d] dark:text-emerald-100/70 text-base font-normal leading-normal">Enter your credentials to manage Tajwid progress.</p>
            </div>

            <!-- Login Form -->
            <form method="POST" action="{{ route('admin.login') }}" class="space-y-4">
                @csrf
                
                <!-- Username Field -->
                <div class="flex flex-col gap-1">
                    <label class="flex flex-col flex-1" for="username">
                        <p class="text-[#101911] dark:text-white text-sm font-semibold leading-normal pb-1 px-1">Username</p>
                        <div class="flex w-full items-stretch rounded-xl group">
                            <input 
                                id="username" 
                                name="username" 
                                type="text" 
                                value="{{ old('username') }}" 
                                required 
                                autofocus
                                class="form-input flex w-full min-w-0 flex-1 rounded-xl text-[#101911] dark:text-white focus:outline-0 focus:ring-2 focus:ring-primary/20 border @error('username') border-red-500 @else border-[#d3e3d4] dark:border-emerald-900 @enderror bg-white/50 dark:bg-black/20 focus:border-primary h-14 placeholder:text-[#5a8c5d]/50 p-[15px] rounded-r-none border-r-0 text-base font-normal leading-normal" 
                                placeholder="admin"
                            />
                            <div class="text-[#5a8c5d] flex border @error('username') border-red-500 border-l-0 @else border-[#d3e3d4] dark:border-emerald-900 border-l-0 @enderror bg-white/50 dark:bg-black/20 items-center justify-center pr-[15px] rounded-r-xl">
                                <span class="material-symbols-outlined">person</span>
                            </div>
                        </div>
                    </label>
                    @error('username')
                        <p class="text-red-500 text-xs italic px-1">{{ $message }}</p>
                    @enderror
                </div>

                <!-- Password Field -->
                <div class="flex flex-col gap-1">
                    <label class="flex flex-col flex-1" for="password">
                        <p class="text-[#101911] dark:text-white text-sm font-semibold leading-normal pb-1 px-1">Password</p>
                        <div class="flex w-full items-stretch rounded-xl group">
                            <input 
                                id="password" 
                                name="password" 
                                type="password" 
                                required 
                                class="form-input flex w-full min-w-0 flex-1 rounded-xl text-[#101911] dark:text-white focus:outline-0 focus:ring-2 focus:ring-primary/20 border border-[#d3e3d4] dark:border-emerald-900 bg-white/50 dark:bg-black/20 focus:border-primary h-14 placeholder:text-[#5a8c5d]/50 p-[15px] rounded-r-none border-r-0 text-base font-normal leading-normal" 
                                placeholder="••••••••"
                            />
                            <div class="text-[#5a8c5d] flex border border-[#d3e3d4] dark:border-emerald-900 bg-white/50 dark:bg-black/20 items-center justify-center pr-[15px] rounded-r-xl border-l-0">
                                <span class="material-symbols-outlined">lock</span>
                            </div>
                        </div>
                    </label>
                    @error('password')
                        <p class="text-red-500 text-xs italic px-1">{{ $message }}</p>
                    @enderror
                </div>

                <!-- Remember & Forgot -->
                <div class="flex items-center justify-between px-1 py-2">
                    <label class="flex items-center gap-2 cursor-pointer">
                        <input class="w-4 h-4 text-primary rounded border-gray-300 focus:ring-primary" type="checkbox" name="remember" id="remember" {{ old('remember') ? 'checked' : '' }}/>
                        <span class="text-sm text-[#5a8c5d] dark:text-emerald-100/70">Remember me</span>
                    </label>
                    @if (Route::has('password.request'))
                        <a class="text-sm font-medium text-primary hover:text-emerald-700 dark:text-emerald-400" href="{{ route('password.request') }}">Forgot password?</a>
                    @endif
                </div>

                <!-- Submit Button -->
                <div class="pt-4">
                    <button class="w-full h-14 bg-primary hover:bg-emerald-800 text-white font-bold text-lg rounded-xl transition-all duration-200 shadow-lg shadow-primary/30 flex items-center justify-center gap-2 border border-primary/20" type="submit">
                        <span>Sign In</span>
                        <span class="material-symbols-outlined">login</span>
                    </button>
                </div>
            </form>

            <!-- Footer Links -->
            <div class="mt-8 text-center">
                <p class="text-sm text-[#5a8c5d] dark:text-emerald-100/70">
                    Need help? 
                    <a class="font-bold text-primary dark:text-emerald-400 hover:underline" href="#">Contact Support</a>
                </p>
            </div>
        </div>

        <!-- App Footer Image / Pattern -->
        <div class="mt-12 opacity-30 grayscale contrast-125">
            <div class="w-full h-24 bg-center bg-no-repeat bg-contain" style='background-image: url("https://lh3.googleusercontent.com/aida-public/AB6AXuBlJARhOorgZ10r-LXhzY0WiAPh2ntvEwHM_b_6fTQjc6tM3DjC-ng3mDbuqEGLLScORtrnnDI2H2JBdr_dTvAGxnbomN3DJsRENx1Ggpo5J-ReCn8e7fS63L-Fvw8A77qSxPQ_B2wPB6Drge5kLP-WAMlmj49IHajlXT69dOm1OPcKwXzSQoK7aK5iLXE2MG1iERskk3CLkj2NxaYTMOZwQ_ZOFHQ2KSXAxvQWnM8SyrPEQP-6VWzWEa6pYpDV_MrptxKXjB2QBvM");'></div>
        </div>
    </div>
</body>
</html>