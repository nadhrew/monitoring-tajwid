-if class com.tajwidmonitor.data.model.Task
-keepnames class com.tajwidmonitor.data.model.Task
-if class com.tajwidmonitor.data.model.Task
-keep class com.tajwidmonitor.data.model.TaskJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.model.Task
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.model.Task
-keepclassmembers class com.tajwidmonitor.data.model.Task {
    public synthetic <init>(long,long,long,java.lang.String,java.lang.String,java.lang.Integer,java.lang.Integer,com.tajwidmonitor.data.model.TaskType,java.lang.String,java.lang.String,java.lang.String,com.tajwidmonitor.data.model.Halaqoh,com.tajwidmonitor.data.model.User,com.tajwidmonitor.data.model.Submission,java.lang.Boolean,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
