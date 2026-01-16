<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Foundation\Auth\User as Authenticatable;
use Illuminate\Notifications\Notifiable;
use Laravel\Sanctum\HasApiTokens;

use Illuminate\Database\Eloquent\SoftDeletes;

class User extends Authenticatable
{
    use HasApiTokens, HasFactory, Notifiable, SoftDeletes;

    protected $fillable = [
        'name',
        'username',
        'password',
        'role',
        'status',
        'avatar',
        'phone',
        'certification_document',
        'certification_details',
        'payment_proof',
        'google_id',
        'last_seen',
    ];

    protected $appends = ['avatar_url', 'is_online'];

    // ...

    public function getAvatarUrlAttribute()
    {
        if (!$this->avatar) {
            return null;
        }

        if (str_contains($this->avatar, 'http')) {
            return $this->avatar;
        }

        return asset('storage/' . $this->avatar);
    }

    public function getIsOnlineAttribute()
    {
        return $this->last_seen && \Carbon\Carbon::parse($this->last_seen)->diffInMinutes(now()) < 5;
    }

    protected $hidden = [
        'password',
        'remember_token',
    ];

    protected $casts = [
        'last_seen' => 'datetime',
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
