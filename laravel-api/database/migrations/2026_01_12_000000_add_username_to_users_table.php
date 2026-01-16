<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;
use Illuminate\Support\Facades\DB;

return new class extends Migration {
    public function up(): void
    {
        Schema::table('users', function (Blueprint $table) {
            // Add username column
            $table->string('username')->nullable()->after('name');
        });

        // Generate usernames for existing users from their email addresses
        // Extract the part before @ from email
        DB::statement("UPDATE users SET username = SUBSTRING_INDEX(email, '@', 1) WHERE username IS NULL");

        // Make username required and unique after populating data
        Schema::table('users', function (Blueprint $table) {
            $table->string('username')->unique()->nullable(false)->change();
            // Make email nullable since we're using username for auth
            $table->string('email')->nullable()->change();
        });
    }

    public function down(): void
    {
        Schema::table('users', function (Blueprint $table) {
            // Make email required again
            $table->string('email')->nullable(false)->change();
            // Remove username column
            $table->dropUnique(['username']);
            $table->dropColumn('username');
        });
    }
};
