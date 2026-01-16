<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\Api\AuthController;
use App\Http\Controllers\Api\HalaqohController;
use App\Http\Controllers\Api\TaskController;
use App\Http\Controllers\Api\SubmissionController;
use App\Http\Controllers\Api\MaterialController;

/*
|--------------------------------------------------------------------------
| API Routes
|--------------------------------------------------------------------------
*/

// Public routes
Route::post('/register', [AuthController::class, 'register']);
Route::post('/login', [AuthController::class, 'login']);

// Protected routes
Route::middleware('auth:sanctum')->group(function () {
    Route::post('/logout', [AuthController::class, 'logout']);
    Route::get('/user', [AuthController::class, 'user']);
    Route::post('/upload-certification', [AuthController::class, 'uploadCertification']);

    // Shared
    Route::get('/materials', [MaterialController::class, 'index']);
    Route::get('/materials/{id}', [MaterialController::class, 'show']);

    // Guru Routes
    Route::middleware('can:isGuru')->group(function () {
        Route::get('/teacher/halaqohs', [HalaqohController::class, 'indexTeacher']);
        Route::post('/halaqohs', [HalaqohController::class, 'store']);
        Route::get('/halaqohs/{id}', [HalaqohController::class, 'show']);

        Route::post('/halaqohs/{id}/tasks', [TaskController::class, 'store']);
        Route::get('/tasks/{id}/submissions', [SubmissionController::class, 'indexByTask']);

        Route::post('/submissions/{id}/grade', [SubmissionController::class, 'grade']);
    });

    // Santri Routes
    Route::middleware('can:isSantri')->group(function () {
        Route::get('/student/halaqohs', [HalaqohController::class, 'indexStudent']);
        Route::post('/halaqohs/join', [HalaqohController::class, 'join']);

        Route::get('/student/tasks', [TaskController::class, 'indexStudent']);
        Route::post('/tasks/{id}/submit', [SubmissionController::class, 'store']);
        Route::get('/submissions/{id}', [SubmissionController::class, 'show']);
    });
});
