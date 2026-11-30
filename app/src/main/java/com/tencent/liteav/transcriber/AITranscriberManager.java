package com.tencent.liteav.transcriber;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface AITranscriberManager {
    void addListener(AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener);

    void pauseReceivingMessage();

    void removeListener(AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener);

    void resumeReceivingMessage();

    void startRealtimeTranscriber(AITranscriberManager$TranscriberParams aITranscriberManager$TranscriberParams);

    void stopRealtimeTranscriber(String str);
}
