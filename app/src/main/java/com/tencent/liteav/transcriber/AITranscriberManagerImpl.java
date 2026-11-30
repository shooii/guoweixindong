package com.tencent.liteav.transcriber;

import com.tencent.liteav.base.annotations.JNINamespace;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::manager")
public class AITranscriberManagerImpl implements AITranscriberManager {
    private static final String TAG = "AITranscriberManagerImpl";
    private AITranscriberManagerImpl$TranscriberListenerWrapper mListenerDispatcher = new AITranscriberManagerImpl$TranscriberListenerWrapper();
    private long mNativeAITranscriberManagerJni;

    public AITranscriberManagerImpl(long j) {
        this.mNativeAITranscriberManagerJni = 0L;
        this.mNativeAITranscriberManagerJni = j;
    }

    private static native void nativeDestroy(long j);

    private static native void nativePauseReceivingMessage(long j);

    private static native void nativeResumeReceivingMessage(long j);

    private static native void nativeSetListener(long j, AITranscriberManagerImpl$TranscriberListenerWrapper aITranscriberManagerImpl$TranscriberListenerWrapper);

    private static native void nativeStartRealtimeTranscriber(long j, AITranscriberManagerImpl$TranscriberParamsWrapper aITranscriberManagerImpl$TranscriberParamsWrapper);

    private static native void nativeStopRealtimeTranscriber(long j, String str);

    @Override // com.tencent.liteav.transcriber.AITranscriberManager
    public void addListener(AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener) {
        if (aITranscriberManager$AITranscriberListener != null && this.mListenerDispatcher.a(aITranscriberManager$AITranscriberListener)) {
            long j = this.mNativeAITranscriberManagerJni;
            if (j != 0) {
                nativeSetListener(j, this.mListenerDispatcher);
            }
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j = this.mNativeAITranscriberManagerJni;
        if (j != 0) {
            nativeDestroy(j);
            this.mNativeAITranscriberManagerJni = 0L;
        }
    }

    @Override // com.tencent.liteav.transcriber.AITranscriberManager
    public void pauseReceivingMessage() {
        long j = this.mNativeAITranscriberManagerJni;
        if (j != 0) {
            nativePauseReceivingMessage(j);
        }
    }

    @Override // com.tencent.liteav.transcriber.AITranscriberManager
    public void removeListener(AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener) {
        if (aITranscriberManager$AITranscriberListener != null && this.mListenerDispatcher.b(aITranscriberManager$AITranscriberListener)) {
            long j = this.mNativeAITranscriberManagerJni;
            if (j != 0) {
                nativeSetListener(j, null);
            }
        }
    }

    @Override // com.tencent.liteav.transcriber.AITranscriberManager
    public void resumeReceivingMessage() {
        long j = this.mNativeAITranscriberManagerJni;
        if (j != 0) {
            nativeResumeReceivingMessage(j);
        }
    }

    @Override // com.tencent.liteav.transcriber.AITranscriberManager
    public void startRealtimeTranscriber(AITranscriberManager$TranscriberParams aITranscriberManager$TranscriberParams) {
        long j = this.mNativeAITranscriberManagerJni;
        if (j == 0 || aITranscriberManager$TranscriberParams == null) {
            return;
        }
        nativeStartRealtimeTranscriber(j, new AITranscriberManagerImpl$TranscriberParamsWrapper(aITranscriberManager$TranscriberParams));
    }

    @Override // com.tencent.liteav.transcriber.AITranscriberManager
    public void stopRealtimeTranscriber(String str) {
        long j = this.mNativeAITranscriberManagerJni;
        if (j == 0 || str == null) {
            return;
        }
        nativeStopRealtimeTranscriber(j, str);
    }
}
