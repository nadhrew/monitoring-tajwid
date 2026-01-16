-if class com.tajwidmonitor.data.model.RegisterRequest
-keepnames class com.tajwidmonitor.data.model.RegisterRequest
-if class com.tajwidmonitor.data.model.RegisterRequest
-keep class com.tajwidmonitor.data.model.RegisterRequestJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.model.RegisterRequest
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.model.RegisterRequest
-keepclassmembers class com.tajwidmonitor.data.model.RegisterRequest {
    public synthetic <init>(java.lang.String,java.lang.String,java.lang.String,java.lang.String,java.lang.String,java.lang.String,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
