package com.tajwidmonitor.navigation

/**
 * Navigation routes for the TajwidMonitor app.
 * Organized by feature/flow for better maintainability.
 */
sealed class Routes(val route: String) {
    
    // ==================== Authentication Flow ====================
    object Splash : Routes("splash")
    object Login : Routes("login")
    object Register : Routes("register")
    object UploadCertification : Routes("upload_certification")
    object PendingApproval : Routes("pending_approval?status={status}") {
        fun createRoute(status: String = "pending") = "pending_approval?status=$status"
    }
    
    // ==================== Guru (Teacher) Flow ====================
    object GuruHome : Routes("guru/home")
    object GuruHalaqohList : Routes("guru/halaqoh")
    object GuruHalaqohDetail : Routes("guru/halaqoh/{halaqohId}") {
        fun createRoute(halaqohId: Long) = "guru/halaqoh/$halaqohId"
    }
    object GuruCreateTask : Routes("guru/halaqoh/{halaqohId}/create_task") {
        fun createRoute(halaqohId: Long) = "guru/halaqoh/$halaqohId/create_task"
    }
    object GuruSubmissions : Routes("guru/submissions")
    object GuruGrading : Routes("guru/submissions/{submissionId}") {
        fun createRoute(submissionId: Long) = "guru/submissions/$submissionId"
    }
    object GuruProfile : Routes("guru/profile")
    
    // ==================== Santri (Student) Flow ====================
    object SantriHome : Routes("santri/home")
    object SantriJoinHalaqoh : Routes("santri/join_halaqoh")
    object SantriHalaqohDetail : Routes("santri/halaqoh/{halaqohId}") {
        fun createRoute(halaqohId: Long) = "santri/halaqoh/$halaqohId"
    }
    object SantriTasks : Routes("santri/tasks")
    object SantriDoTask : Routes("santri/tasks/{taskId}") {
        fun createRoute(taskId: Long) = "santri/tasks/$taskId"
    }
    object SantriFeedback : Routes("santri/feedback/{gradeId}") {
        fun createRoute(gradeId: Long) = "santri/feedback/$gradeId"
    }
    object SantriProfile : Routes("santri/profile")
    
    // ==================== Shared Screens ====================
    object TajwidMaterials : Routes("materials")
    object TajwidMaterialDetail : Routes("materials/{materialId}") {
        fun createRoute(materialId: Long) = "materials/$materialId"
    }
    object UploadDocument : Routes("upload_document/{type}") {
        fun createRoute(type: String) = "upload_document/$type"
    }

    object Chat : Routes("chat/{halaqohId}") {
        fun createRoute(halaqohId: Long) = "chat/$halaqohId"
    }
    
    // ==================== Settings & Profile ====================
    object EditProfile : Routes("profile/edit")
    object ChangePassword : Routes("profile/change_password")
}

/**
 * Navigation argument keys
 */
object NavArgs {
    const val HALAQOH_ID = "halaqohId"
    const val TASK_ID = "taskId"
    const val SUBMISSION_ID = "submissionId"
    const val GRADE_ID = "gradeId"
    const val MATERIAL_ID = "materialId"
    const val DOCUMENT_TYPE = "type"
    const val STATUS = "status"
}
