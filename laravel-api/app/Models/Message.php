<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Message extends Model
{
    protected $fillable = [
        'halaqoh_id',
        'user_id',
        'content',
        'deleted_for_users',
        'is_deleted_for_everyone',
    ];

    protected $casts = [
        'deleted_for_users' => 'array',
        'is_deleted_for_everyone' => 'boolean',
    ];

    protected $with = ['user'];

    public function user()
    {
        return $this->belongsTo(User::class);
    }

    public function halaqoh()
    {
        return $this->belongsTo(Halaqoh::class);
    }
}
