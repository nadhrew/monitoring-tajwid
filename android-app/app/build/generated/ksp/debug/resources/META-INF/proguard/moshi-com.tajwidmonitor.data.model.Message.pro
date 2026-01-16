-if class com.tajwidmonitor.data.model.Message
-keepnames class com.tajwidmonitor.data.model.Message
-if class com.tajwidmonitor.data.model.Message
-keep class com.tajwidmonitor.data.model.MessageJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
