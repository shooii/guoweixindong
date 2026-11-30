package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface ChatListener {
    void onChatError(AIChatHandle aIChatHandle, int i, String str);

    void onChatOutput(AIChatHandle aIChatHandle, String str, String str2, String str3, int i);

    void onChatToken(AIChatHandle aIChatHandle, int i, int i2, int i3);
}
