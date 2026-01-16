-if class com.tajwidmonitor.data.api.MessageResponse
-keepnames class com.tajwidmonitor.data.api.MessageResponse
-if class com.tajwidmonitor.data.api.MessageResponse
-keep class com.tajwidmonitor.data.api.MessageResponseJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
