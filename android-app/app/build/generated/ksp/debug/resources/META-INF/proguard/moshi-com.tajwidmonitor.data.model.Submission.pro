-if class com.tajwidmonitor.data.model.Submission
-keepnames class com.tajwidmonitor.data.model.Submission
-if class com.tajwidmonitor.data.model.Submission
-keep class com.tajwidmonitor.data.model.SubmissionJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.model.Submission
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.model.Submission
-keepclassmembers class com.tajwidmonitor.data.model.Submission {
    public synthetic <init>(long,long,long,java.lang.String,java.lang.Integer,com.tajwidmonitor.data.model.SubmissionStatus,java.lang.String,com.tajwidmonitor.data.model.Task,com.tajwidmonitor.data.model.User,com.tajwidmonitor.data.model.Grade,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
