<?php

namespace App\Models;

use Illuminate\Contracts\Auth\MustVerifyEmail;
use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Foundation\Auth\User as Authenticatable;
use Illuminate\Notifications\Notifiable;
use Laravel\Sanctum\HasApiTokens;

class User extends Authenticatable
{
    use HasApiTokens, HasFactory, Notifiable;

    protected $fillable = [
        'name',
        'email',
        'password',
        'role',
        'status',
        'avatar',
        'phone',
        'certification_document',
        'certification_details',
    ];

    protected $hidden = [
        'password',
        'remember_token',
    ];

    protected $casts = [
        'email_verified_at' => 'datetime',
    ];

    // Guru Relations
    public function halaqohsAsTeacher()
    {
        return $this->hasMany(Halaqoh::class, 'teacher_id');
    }

    // Santri Relations
    public function halaqohsAsStudent()
    {
        return $this->belongsToMany(Halaqoh::class, 'halaqoh_members', 'student_id', 'halaqoh_id')
            ->withPivot('status')
            ->withTimestamps();
    }

    public function submissions()
    {
        return $this->hasMany(Submission::class, 'student_id');
    }

    // Checking roles
    public function isGuru()
    {
        return $this->role === 'guru';
    }
    public function isSantri()
    {
        return $this->role === 'santri';
    }
    public function isAdmin()
    {
        return $this->role === 'admin';
    }
}
