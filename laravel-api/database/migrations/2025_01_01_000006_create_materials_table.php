<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration {
    public function up(): void
    {
        Schema::create('materials', function (Blueprint $table) {
            $table->id();
            $table->string('title');
            $table->string('category'); // Tajwid, Fiqih, Tahsin
            $table->text('description')->nullable();
            $table->enum('type', ['video', 'article', 'pdf']);
            $table->string('url'); // Youtube link or file path
            $table->string('thumbnail_url')->nullable();
            $table->boolean('is_featured')->default(false);
            $table->timestamps();
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('materials');
    }
};
