<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Task extends Model
{
    use HasFactory;

    protected $fillable = [
        'halaqoh_id',
        'title',
        'surah_name',
        'ayat_start',
        'ayat_end',
        'notes',
        'deadline',
        'type'
    ];

    protected $casts = [
        'deadline' => 'datetime',
    ];

    protected $appends = ['guru_id'];

    public function getGuruIdAttribute()
    {
        return $this->halaqoh->teacher_id ?? 0;
    }

    public function halaqoh()
    {
        return $this->belongsTo(Halaqoh::class);
    }

    public function submissions()
    {
        return $this->hasMany(Submission::class);
    }
}
