-if class com.tajwidmonitor.data.api.DashboardStats
-keepnames class com.tajwidmonitor.data.api.DashboardStats
-if class com.tajwidmonitor.data.api.DashboardStats
-keep class com.tajwidmonitor.data.api.DashboardStatsJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
