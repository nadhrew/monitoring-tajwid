<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\Api\AuthController;
use App\Http\Controllers\Api\HalaqohController;
use App\Http\Controllers\Api\TaskController;
use App\Http\Controllers\Api\SubmissionController;
use App\Http\Controllers\Api\MaterialController;
use App\Http\Controllers\Api\HalaqohMessageController;
use Illuminate\Support\Facades\DB;

/*
|--------------------------------------------------------------------------
| API Routes
|--------------------------------------------------------------------------
*/

// Public routes

Route::post('/register', [AuthController::class, 'register']);
Route::post('/login', [AuthController::class, 'login']);
Route::post('/auth/google', [AuthController::class, 'googleLogin']);

// Protected routes
Route::middleware('auth:sanctum')->group(function () {
    Route::post('/logout', [AuthController::class, 'logout']);
    Route::get('/user', [AuthController::class, 'user']);
    Route::post('/user/update', [AuthController::class, 'updateProfile']); // Added route
    Route::post('/user/avatar', [AuthController::class, 'uploadAvatar']);
    Route::post('/upload-certification', [AuthController::class, 'uploadCertification']);

    // Shared
    Route::get('/materials', [MaterialController::class, 'index']);
    Route::get('/materials/{id}', [MaterialController::class, 'show']);
    Route::get('/halaqohs/{id}', [HalaqohController::class, 'show']);

    // Guru Routes
    Route::middleware('can:isGuru')->group(function () {
        Route::get('/teacher/halaqohs', [HalaqohController::class, 'indexTeacher']);
        Route::post('/halaqohs', [HalaqohController::class, 'store']);
        // Route::get('/halaqohs/{id}', [HalaqohController::class, 'show']); // Moved to shared
        Route::post('/teacher/halaqohs/{id}/update', [HalaqohController::class, 'update']);
        Route::put('/teacher/halaqohs/{id}/code', [HalaqohController::class, 'refreshCode']);
        Route::delete('/teacher/halaqohs/{id}/students/{studentId}', [HalaqohController::class, 'removeStudent']);
        Route::delete('/teacher/halaqohs/{id}', [HalaqohController::class, 'destroy']);

        Route::post('/halaqohs/{id}/tasks', [TaskController::class, 'store']);
        Route::get('/teacher/submissions', [SubmissionController::class, 'index']); // Added route
        Route::get('/tasks/{id}/submissions', [SubmissionController::class, 'indexByTask']);


        Route::get('/teacher/dashboard', [App\Http\Controllers\Api\DashboardController::class, 'teacherIndex']);
        Route::post('/submissions/{id}/grade', [SubmissionController::class, 'grade']);
    });

    // Halaqoh Messages
    Route::get('/halaqohs/{halaqohId}/messages', [HalaqohMessageController::class, 'index']);
    Route::post('/halaqohs/{halaqohId}/messages', [HalaqohMessageController::class, 'store']);
    Route::delete('/messages/{id}', [HalaqohMessageController::class, 'destroy']);

    // Santri Routes
    Route::middleware('can:isSantri')->group(function () {
        Route::get('/student/halaqohs', [HalaqohController::class, 'indexStudent']);
        Route::post('/halaqohs/join', [HalaqohController::class, 'join']);

        Route::get('/student/tasks', [TaskController::class, 'indexStudent']);
        Route::post('/tasks/{id}/submit', [SubmissionController::class, 'store']);
        Route::get('/submissions/{id}', [SubmissionController::class, 'show']);
        Route::post('/halaqohs/{id}/leave', [HalaqohController::class, 'leave']);
    });
});
