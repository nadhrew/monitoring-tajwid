-if class com.tajwidmonitor.data.model.Grade
-keepnames class com.tajwidmonitor.data.model.Grade
-if class com.tajwidmonitor.data.model.Grade
-keep class com.tajwidmonitor.data.model.GradeJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.model.Grade
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.model.Grade
-keepclassmembers class com.tajwidmonitor.data.model.Grade {
    public synthetic <init>(long,long,long,int,int,int,int,int,int,double,java.lang.String,java.lang.String,java.lang.String,java.lang.String,com.tajwidmonitor.data.model.Submission,com.tajwidmonitor.data.model.User,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
