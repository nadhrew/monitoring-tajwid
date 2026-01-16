-if class com.tajwidmonitor.data.model.ChatUser
-keepnames class com.tajwidmonitor.data.model.ChatUser
-if class com.tajwidmonitor.data.model.ChatUser
-keep class com.tajwidmonitor.data.model.ChatUserJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
