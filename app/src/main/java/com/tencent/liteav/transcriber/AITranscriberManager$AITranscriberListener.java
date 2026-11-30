package com.tencent.liteav.transcriber;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface AITranscriberManager$AITranscriberListener {
    void onRealtimeTranscriberError(String str, String str2, int i, String str3);

    void onRealtimeTranscriberStarted(String str, String str2);

    void onRealtimeTranscriberStopped(String str, String str2, int i);

    void onReceiveTranscriberMessage(String str, AITranscriberManager$TranscriberMessage aITranscriberManager$TranscriberMessage);
}
