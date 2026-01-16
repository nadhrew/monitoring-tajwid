<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration {
    public function up(): void
    {
        Schema::create('tasks', function (Blueprint $table) {
            $table->id();
            $table->foreignId('halaqoh_id')->constrained()->onDelete('cascade');
            $table->string('title'); // e.g. "Setoran Hafalan Al-Mulk"
            $table->string('surah_name');
            $table->integer('ayat_start');
            $table->integer('ayat_end');
            $table->text('notes')->nullable();
            $table->dateTime('deadline');
            $table->enum('type', ['hafalan', 'tilawah', 'murojaah'])->default('hafalan');
            $table->timestamps();
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('tasks');
    }
};
