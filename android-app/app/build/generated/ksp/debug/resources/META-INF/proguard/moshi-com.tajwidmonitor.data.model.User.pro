-if class com.tajwidmonitor.data.model.User
-keepnames class com.tajwidmonitor.data.model.User
-if class com.tajwidmonitor.data.model.User
-keep class com.tajwidmonitor.data.model.UserJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.model.User
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.model.User
-keepclassmembers class com.tajwidmonitor.data.model.User {
    public synthetic <init>(long,java.lang.String,java.lang.String,java.lang.String,com.tajwidmonitor.data.model.UserRole,com.tajwidmonitor.data.model.UserStatus,java.lang.String,java.lang.String,boolean,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
