<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration {
    public function up(): void
    {
        Schema::create('grades', function (Blueprint $table) {
            $table->id();
            $table->foreignId('submission_id')->constrained()->onDelete('cascade');
            $table->foreignId('teacher_id')->constrained('users');

            // Scores categorization
            $table->integer('score_makhraj')->default(0);
            $table->integer('score_sifat')->default(0);
            $table->integer('score_mad')->default(0);
            $table->integer('score_gunnah')->default(0);
            $table->integer('score_kelancaran')->default(0);
            $table->integer('total_score'); // Cached average/sum
            $table->string('grade_letter'); // A, B, C, D

            $table->text('feedback_notes')->nullable();
            $table->string('feedback_audio_path')->nullable(); // Voice correction

            $table->timestamps();
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('grades');
    }
};
