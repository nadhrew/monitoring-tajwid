<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration {
    public function up(): void
    {
        Schema::create('users', function (Blueprint $table) {
            $table->id();
            $table->string('name');
            $table->string('email')->unique();
            $table->timestamp('email_verified_at')->nullable();
            $table->string('password');
            $table->enum('role', ['admin', 'guru', 'santri']);
            $table->enum('status', ['pending', 'active', 'suspended'])->default('active'); // For Guru approval
            $table->string('avatar')->nullable();
            $table->string('phone')->nullable();

            // Guru specific
            $table->string('certification_document')->nullable();
            $table->text('certification_details')->nullable();

            $table->rememberToken();
            $table->timestamps();
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('users');
    }
};
