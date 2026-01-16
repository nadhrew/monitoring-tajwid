-if class com.tajwidmonitor.data.model.Halaqoh
-keepnames class com.tajwidmonitor.data.model.Halaqoh
-if class com.tajwidmonitor.data.model.Halaqoh
-keep class com.tajwidmonitor.data.model.HalaqohJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.model.Halaqoh
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.model.Halaqoh
-keepclassmembers class com.tajwidmonitor.data.model.Halaqoh {
    public synthetic <init>(long,long,java.lang.String,java.lang.String,java.lang.String,java.lang.String,java.lang.String,boolean,java.lang.String,com.tajwidmonitor.data.model.User,java.util.List,java.lang.Integer,com.tajwidmonitor.data.model.HalaqohStats,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
