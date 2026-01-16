-if class com.tajwidmonitor.data.model.LoginRequest
-keepnames class com.tajwidmonitor.data.model.LoginRequest
-if class com.tajwidmonitor.data.model.LoginRequest
-keep class com.tajwidmonitor.data.model.LoginRequestJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
