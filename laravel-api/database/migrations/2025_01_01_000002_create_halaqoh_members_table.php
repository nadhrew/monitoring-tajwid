<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration {
    public function up(): void
    {
        Schema::create('halaqoh_members', function (Blueprint $table) {
            $table->id();
            $table->foreignId('halaqoh_id')->constrained()->onDelete('cascade');
            $table->foreignId('student_id')->constrained('users')->onDelete('cascade');
            $table->enum('status', ['active', 'inactive', 'banned'])->default('active');
            $table->timestamps();

            $table->unique(['halaqoh_id', 'student_id']);
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('halaqoh_members');
    }
};
