-if class com.tajwidmonitor.data.model.ApiResponse
-keepnames class com.tajwidmonitor.data.model.ApiResponse
-if class com.tajwidmonitor.data.model.ApiResponse
-keep class com.tajwidmonitor.data.model.ApiResponseJsonAdapter {
    public <init>(com.squareup.moshi.Moshi,java.lang.reflect.Type[]);
}
-if class com.tajwidmonitor.data.model.ApiResponse
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.model.ApiResponse
-keepclassmembers class com.tajwidmonitor.data.model.ApiResponse {
    public synthetic <init>(boolean,java.lang.Object,java.lang.String,java.util.Map,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
