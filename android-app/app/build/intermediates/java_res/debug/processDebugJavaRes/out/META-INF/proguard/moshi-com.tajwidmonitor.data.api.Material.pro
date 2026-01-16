-if class com.tajwidmonitor.data.api.Material
-keepnames class com.tajwidmonitor.data.api.Material
-if class com.tajwidmonitor.data.api.Material
-keep class com.tajwidmonitor.data.api.MaterialJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.api.Material
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.api.Material
-keepclassmembers class com.tajwidmonitor.data.api.Material {
    public synthetic <init>(long,java.lang.String,java.lang.String,java.lang.String,java.lang.String,java.lang.String,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
