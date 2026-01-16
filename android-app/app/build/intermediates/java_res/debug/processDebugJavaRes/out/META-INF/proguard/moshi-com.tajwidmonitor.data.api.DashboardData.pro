-if class com.tajwidmonitor.data.api.DashboardData
-keepnames class com.tajwidmonitor.data.api.DashboardData
-if class com.tajwidmonitor.data.api.DashboardData
-keep class com.tajwidmonitor.data.api.DashboardDataJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.tajwidmonitor.data.api.DashboardData
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.tajwidmonitor.data.api.DashboardData
-keepclassmembers class com.tajwidmonitor.data.api.DashboardData {
    public synthetic <init>(com.tajwidmonitor.data.api.DashboardStats,java.util.List,java.util.List,int,kotlin.jvm.internal.DefaultConstructorMarker);
}
