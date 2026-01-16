-if class com.tajwidmonitor.data.model.SendMessageRequest
-keepnames class com.tajwidmonitor.data.model.SendMessageRequest
-if class com.tajwidmonitor.data.model.SendMessageRequest
-keep class com.tajwidmonitor.data.model.SendMessageRequestJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
