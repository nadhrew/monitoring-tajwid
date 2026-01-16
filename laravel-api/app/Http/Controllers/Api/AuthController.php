<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\User;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Hash;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Str;
use Illuminate\Validation\ValidationException;

class AuthController extends Controller
{
    public function register(Request $request)
    {
        $request->validate([
            'name' => 'required|string|max:255',
            'username' => 'required|string|max:255|unique:users|alpha_dash',
            'password' => 'required|string|min:6',
            'role' => 'required|in:guru,santri',
            'phone' => 'required|string|max:15',
            'payment_proof' => 'nullable|file|mimes:jpg,jpeg,png,pdf|max:2048',
            'certification_document' => 'nullable|file|mimes:jpg,jpeg,png,pdf|max:2048',
        ]);

        $paymentPath = null;
        if ($request->hasFile('payment_proof')) {
            $paymentPath = $request->file('payment_proof')->store('payments', 'public');
        }

        $certificationPath = null;
        if ($request->hasFile('certification_document')) {
            $certificationPath = $request->file('certification_document')->store('certifications', 'public');
        }

        // Status determination
        $status = 'active';
        if ($request->role === 'guru') {
            $status = 'pending';
        } elseif ($request->role === 'santri') {
            // Santri is pending if they haven't uploaded payment, or if we want to manually approve payments
            // Requirements say: "syarat ingin menjadi santri, apakah pembayaran... register sudah tambah"
            // So we set them to pending for admin to verify.
            $status = 'pending';
        }

        $user = User::create([
            'name' => $request->name,
            'username' => $request->username,
            'password' => Hash::make($request->password),
            'role' => $request->role,
            'status' => $status,
            'phone' => $request->phone,
            'payment_proof' => $paymentPath,
            'certification_document' => $certificationPath,
        ]);

        $token = $user->createToken('auth_token')->plainTextToken;

        return response()->json([
            'access_token' => $token,
            'token_type' => 'Bearer',
            'user' => $user
        ]);
    }

    public function login(Request $request)
    {
        if (!Auth::attempt($request->only('username', 'password'))) {
            return response()->json([
                'message' => 'Invalid login details'
            ], 401);
        }

        $user = User::where('username', $request['username'])->firstOrFail();
        $token = $user->createToken('auth_token')->plainTextToken;

        return response()->json([
            'access_token' => $token,
            'token_type' => 'Bearer',
            'user' => $user
        ]);
    }

    public function user(Request $request)
    {
        return $request->user();
    }

    public function logout(Request $request)
    {
        $request->user()->currentAccessToken()->delete();
        return response()->json(['message' => 'Logged out successfully']);
    }

    public function uploadCertification(Request $request)
    {
        $request->validate([
            'document' => 'required|file|mimes:pdf,jpg,png',
            'details' => 'required|string'
        ]);

        if ($request->hasFile('document')) {
            $path = $request->file('document')->store('certifications', 'public');

            $user = $request->user();
            $user->update([
                'certification_document' => $path,
                'certification_details' => $request->details
            ]);

            return response()->json(['message' => 'Certification uploaded successfully']);
        }

        return response()->json(['message' => 'Upload failed'], 400);
    }
    public function updateProfile(Request $request)
    {
        $user = $request->user();

        $request->validate([
            'name' => 'required|string|max:255',
            'username' => 'nullable|string|max:255|unique:users,username,' . $user->id . '|alpha_dash',
            'password' => 'nullable|string|min:6',
        ]);

        $updateData = [
            'name' => $request->name,
        ];

        if ($request->filled('username')) {
            $updateData['username'] = $request->username;
        }

        if ($request->filled('password')) {
            $updateData['password'] = Hash::make($request->password);
        }

        $user->update($updateData);

        return response()->json([
            'message' => 'Profile updated successfully',
            'user' => $user
        ]);
    }
    public function googleLogin(Request $request)
    {
        $request->validate([
            'google_id' => 'required|string',
            'name' => 'required|string',
            'photo_url' => 'nullable|string'
        ]);

        // In a production environment, you should verify the id_token from Google
        // $client = new Google_Client(['client_id' => 'YOUR_CLIENT_ID']);
        // $payload = $client->verifyIdToken($request->id_token);
        // if (!$payload) { return response()->json(['message' => 'Invalid token'], 401); }

        $user = User::where('google_id', $request->google_id)->first();

        if (!$user) {
            // Generate username from name
            $usernameBase = strtolower(str_replace(' ', '', $request->name));
            $username = $usernameBase;
            $counter = 1;
            while (User::where('username', $username)->exists()) {
                $username = $usernameBase . $counter;
                $counter++;
            }

            $user = User::create([
                'name' => $request->name,
                'username' => $username,
                'password' => Hash::make(Str::random(16)),
                'role' => 'santri', // Default role, user might prompt to choose role later if needed, or we default to Santri
                'status' => 'active', // Set to active for Google logins
                'google_id' => $request->google_id,
                'avatar' => $request->photo_url
            ]);
        }

        $token = $user->createToken('auth_token')->plainTextToken;

        return response()->json([
            'access_token' => $token,
            'token_type' => 'Bearer',
            'user' => $user
        ]);
    }
    public function uploadAvatar(Request $request)
    {
        $request->validate([
            'avatar' => 'required|image|mimes:jpeg,png,jpg,gif|max:2048',
        ]);

        $user = $request->user();

        if ($request->hasFile('avatar')) {
            // Delete old avatar if exists and not a google avatar (simple check if it contains http)
            if ($user->avatar && !str_contains($user->avatar, 'http')) {
                \Illuminate\Support\Facades\Storage::disk('public')->delete($user->avatar);
            }

            $path = $request->file('avatar')->store('avatars', 'public');
            $user->update(['avatar' => $path]);

            return response()->json([
                'message' => 'Avatar updated successfully',
                'user' => $user
            ]);
        }

        return response()->json(['message' => 'Upload failed'], 400);
    }
}
