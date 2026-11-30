package com.iflytek.sparkchain.media.record;

import com.iflytek.sparkchain.media.listener.DecibelListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@Deprecated
public class PcmRecorder$Builder {
    private DecibelListener decibelListener;
    private int audioSource = 1;
    private int rate = 16000;
    private short channel = 1;
    private int audioFormat = 2;
    private int bufferSize = 0;

    public static /* synthetic */ int access$000(PcmRecorder$Builder pcmRecorder$Builder) {
        return pcmRecorder$Builder.audioSource;
    }

    public static /* synthetic */ int access$100(PcmRecorder$Builder pcmRecorder$Builder) {
        return pcmRecorder$Builder.rate;
    }

    public static /* synthetic */ short access$200(PcmRecorder$Builder pcmRecorder$Builder) {
        return pcmRecorder$Builder.channel;
    }

    public static /* synthetic */ int access$300(PcmRecorder$Builder pcmRecorder$Builder) {
        return pcmRecorder$Builder.audioFormat;
    }

    public static /* synthetic */ int access$400(PcmRecorder$Builder pcmRecorder$Builder) {
        return pcmRecorder$Builder.bufferSize;
    }

    public static PcmRecorder$Builder build() {
        return new PcmRecorder$Builder();
    }

    public int getAudioFormat() {
        return this.audioFormat;
    }

    public int getAudioSource() {
        return this.audioSource;
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public short getChannel() {
        return this.channel;
    }

    public DecibelListener getDecibelListener() {
        return this.decibelListener;
    }

    public int getRate() {
        return this.rate;
    }

    public PcmRecorder$Builder setAudioFormat(int i) {
        this.audioFormat = i;
        return this;
    }

    public PcmRecorder$Builder setAudioSource(int i) {
        this.audioSource = i;
        return this;
    }

    public PcmRecorder$Builder setBufferSize(int i) {
        this.bufferSize = i;
        return this;
    }

    public PcmRecorder$Builder setChannel(short s) {
        this.channel = s;
        return this;
    }

    public PcmRecorder$Builder setDecibelListener(DecibelListener decibelListener) {
        this.decibelListener = decibelListener;
        return this;
    }

    public PcmRecorder$Builder setRate(int i) {
        this.rate = i;
        return this;
    }
}
