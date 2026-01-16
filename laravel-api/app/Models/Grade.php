<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Grade extends Model
{
    use HasFactory;

    protected $fillable = [
        'submission_id',
        'teacher_id',
        'score_makhraj',
        'score_sifat',
        'score_mad',
        'score_gunnah',
        'score_kelancaran',
        'total_score',
        'grade_letter',
        'feedback_notes',
        'feedback_audio_path'
    ];

    public function submission()
    {
        return $this->belongsTo(Submission::class);
    }

    public function teacher()
    {
        return $this->belongsTo(User::class, 'teacher_id');
    }
}
