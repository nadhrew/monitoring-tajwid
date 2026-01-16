-if class com.tajwidmonitor.data.model.NotificationModel
-keepnames class com.tajwidmonitor.data.model.NotificationModel
-if class com.tajwidmonitor.data.model.NotificationModel
-keep class com.tajwidmonitor.data.model.NotificationModelJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
