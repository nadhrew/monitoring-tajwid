package com.tajwidmonitor.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Task/Tugas model
 */
@JsonClass(generateAdapter = true)
data class Task(
    @Json(name = "id") val id: Long,
    @Json(name = "halaqoh_id") val halaqohId: Long,
    @Json(name = "guru_id") val guruId: Long,
    @Json(name = "title") val title: String,
    @Json(name = "surah_name") val surahName: String? = null,
    @Json(name = "ayat_start") val ayatStart: Int? = null,
    @Json(name = "ayat_end") val ayatEnd: Int? = null,
    @Json(name = "task_type") val taskType: TaskType = TaskType.HAFALAN,
    @Json(name = "notes") val notes: String? = null,
    @Json(name = "deadline") val deadline: String,
    @Json(name = "created_at") val createdAt: String? = null,
    
    // Nested relations
    @Json(name = "halaqoh") val halaqoh: Halaqoh? = null,
    @Json(name = "guru") val guru: User? = null,
    
    // For santri: submission status
    @Json(name = "submission") val submission: Submission? = null,
    @Json(name = "is_submitted") val isSubmitted: Boolean? = null
)

enum class TaskType {
    @Json(name = "hafalan") HAFALAN,
    @Json(name = "teori") TEORI,
    @Json(name = "makhraj") MAKHRAJ
}

/**
 * Request to create a new Task
 */
@JsonClass(generateAdapter = true)
data class CreateTaskRequest(
    @Json(name = "surah_name") val surahName: String,
    @Json(name = "ayat_start") val ayatStart: Int,
    @Json(name = "ayat_end") val ayatEnd: Int,
    @Json(name = "deadline") val deadline: String,
    @Json(name = "description") val description: String? = null,
    @Json(name = "title") val title: String? = null,
    @Json(name = "task_type") val taskType: String = "hafalan",
    @Json(name = "notes") val notes: String? = null
)

/**
 * Submission/Setoran model
 */
@JsonClass(generateAdapter = true)
data class Submission(
    @Json(name = "id") val id: Long,
    @Json(name = "task_id") val taskId: Long,
    @Json(name = "student_id") val santriId: Long,
    @Json(name = "audio_file_path") val audioFile: String,
    @Json(name = "duration_seconds") val audioDuration: Int? = null, // in seconds
    @Json(name = "status") val status: SubmissionStatus = SubmissionStatus.PENDING,
    @Json(name = "submitted_at") val submittedAt: String,
    
    // Nested relations
    @Json(name = "task") val task: Task? = null,
    @Json(name = "student") val santri: User? = null,
    @Json(name = "grade") val grade: Grade? = null
)

enum class SubmissionStatus {
    @Json(name = "pending") PENDING,
    @Json(name = "graded") GRADED,
    @Json(name = "rejected") REJECTED
}

/**
 * Grade/Nilai model
 */
@JsonClass(generateAdapter = true)
data class Grade(
    @Json(name = "id") val id: Long,
    @Json(name = "submission_id") val submissionId: Long,
    @Json(name = "guru_id") val guruId: Long,
    @Json(name = "score_makhraj") val scoreMakhraj: Int,
    @Json(name = "score_sifat") val scoreSifat: Int,
    @Json(name = "score_mad") val scoreMad: Int,
    @Json(name = "score_gunnah") val scoreGunnah: Int,
    @Json(name = "score_nun_mim") val scoreNunMim: Int,
    @Json(name = "score_kelancaran") val scoreKelancaran: Int,
    @Json(name = "total_score") val totalScore: Double,
    @Json(name = "grade_letter") val gradeLetter: String,
    @Json(name = "audio_feedback") val audioFeedback: String? = null,
    @Json(name = "notes") val notes: String? = null,
    @Json(name = "graded_at") val gradedAt: String,
    
    // Nested relations
    @Json(name = "submission") val submission: Submission? = null,
    @Json(name = "guru") val guru: User? = null
)

/**
 * Request to grade a submission
 */
@JsonClass(generateAdapter = true)
data class GradeSubmissionRequest(
    @Json(name = "makhraj") val scoreMakhraj: Int,
    @Json(name = "sifat") val scoreSifat: Int,
    @Json(name = "mad") val scoreMad: Int,
    @Json(name = "gunnah") val scoreGunnah: Int,
    @Json(name = "kelancaran") val scoreKelancaran: Int,
    @Json(name = "total_score") val totalScore: Int,
    @Json(name = "grade_letter") val gradeLetter: String,
    @Json(name = "notes") val notes: String? = null
)

/**
 * Tajwid error detail
 */
@JsonClass(generateAdapter = true)
data class TajwidError(
    @Json(name = "type") val type: String,
    @Json(name = "timestamp") val timestamp: Int, // in seconds
    @Json(name = "description") val description: String
)

/**
 * Legacy: Request to submit detailed grade scores
 */
@JsonClass(generateAdapter = true)
data class SubmitGradeRequest(
    @Json(name = "submission_id") val submissionId: Long,
    @Json(name = "score_makhraj") val scoreMakhraj: Int,
    @Json(name = "score_sifat") val scoreSifat: Int,
    @Json(name = "score_mad") val scoreMad: Int,
    @Json(name = "score_nun_mim") val scoreNunMim: Int,
    @Json(name = "score_kelancaran") val scoreKelancaran: Int,
    @Json(name = "notes") val notes: String? = null
    // audio_feedback will be sent as multipart
)

/**
 * Grade letter helper
 */
fun calculateGradeLetter(totalScore: Double): String {
    return when {
        totalScore >= 90 -> "A"
        totalScore >= 85 -> "A-"
        totalScore >= 80 -> "B+"
        totalScore >= 75 -> "B"
        totalScore >= 70 -> "B-"
        totalScore >= 65 -> "C+"
        totalScore >= 60 -> "C"
        totalScore >= 55 -> "C-"
        totalScore >= 50 -> "D"
        else -> "E"
    }
}

/**
 * Grade title in Indonesian
 */
fun getGradeTitle(gradeLetter: String): String {
    return when (gradeLetter) {
        "A", "A-" -> "Mumtaz!"
        "B+", "B", "B-" -> "Jayyid Jiddan"
        "C+", "C", "C-" -> "Jayyid"
        "D" -> "Maqbul"
        else -> "Perlu Perbaikan"
    }
}
