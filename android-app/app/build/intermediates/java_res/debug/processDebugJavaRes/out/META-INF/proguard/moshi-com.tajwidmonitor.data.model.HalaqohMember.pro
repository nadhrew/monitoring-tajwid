-if class com.tajwidmonitor.data.model.HalaqohMember
-keepnames class com.tajwidmonitor.data.model.HalaqohMember
-if class com.tajwidmonitor.data.model.HalaqohMember
-keep class com.tajwidmonitor.data.model.HalaqohMemberJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.model.HalaqohMember
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.model.HalaqohMember
-keepclassmembers class com.tajwidmonitor.data.model.HalaqohMember {
    public synthetic <init>(long,long,long,java.lang.String,com.tajwidmonitor.data.model.User,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
