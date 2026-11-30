package com.microsoft.cognitiveservices.speech.audio;

import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PullAudioOutputStream extends AudioOutputStream {
    static {
        try {
            Class.forName(SpeechConfig.class.getName());
        } catch (ClassNotFoundException e) {
            d43.a(e);
        }
    }

    public PullAudioOutputStream(IntRef intRef) {
        super(intRef);
    }

    public static PullAudioOutputStream create() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createPullAudioOutputStream(intRef));
        return new PullAudioOutputStream(intRef);
    }

    private static final native long createPullAudioOutputStream(IntRef intRef);

    private final native long pullAudioOutputStreamRead(SafeHandle safeHandle, byte[] bArr, IntRef intRef);

    public long read(byte[] bArr) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(pullAudioOutputStreamRead(getImpl(), bArr, intRef));
        return intRef.getValue();
    }
}
