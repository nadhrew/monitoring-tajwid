<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Material extends Model
{
    use HasFactory;

    protected $fillable = [
        'title',
        'category',
        'description',
        'type',
        'url',
        'thumbnail_url',
        'is_featured'
    ];
}
