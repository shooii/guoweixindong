package com.tencent.live2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class V2TXLiveDef$V2TXLiveAudioFrame {
    public int channel;
    public byte[] data;
    public int sampleRate;
    public long timestamp;

    public V2TXLiveDef$V2TXLiveAudioFrame(V2TXLiveDef$V2TXLiveAudioFrame v2TXLiveDef$V2TXLiveAudioFrame) {
        this.data = v2TXLiveDef$V2TXLiveAudioFrame.data;
        this.sampleRate = v2TXLiveDef$V2TXLiveAudioFrame.sampleRate;
        this.channel = v2TXLiveDef$V2TXLiveAudioFrame.channel;
        this.timestamp = v2TXLiveDef$V2TXLiveAudioFrame.timestamp;
    }

    public final String toString() {
        return "[data='" + this.data + "'][sampleRate='" + this.sampleRate + "'][channel=" + this.channel + "][timestamp=" + this.timestamp + "]";
    }

    public V2TXLiveDef$V2TXLiveAudioFrame() {
        this.data = null;
        this.sampleRate = 48000;
        this.channel = 1;
        this.timestamp = 0L;
    }
}
