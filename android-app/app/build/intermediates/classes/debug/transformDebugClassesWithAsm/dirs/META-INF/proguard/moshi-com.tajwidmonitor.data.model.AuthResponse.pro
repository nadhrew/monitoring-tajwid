-if class com.tajwidmonitor.data.model.AuthResponse
-keepnames class com.tajwidmonitor.data.model.AuthResponse
-if class com.tajwidmonitor.data.model.AuthResponse
-keep class com.tajwidmonitor.data.model.AuthResponseJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.model.AuthResponse
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.model.AuthResponse
-keepclassmembers class com.tajwidmonitor.data.model.AuthResponse {
    public synthetic <init>(com.tajwidmonitor.data.model.User,java.lang.String,java.lang.String,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
