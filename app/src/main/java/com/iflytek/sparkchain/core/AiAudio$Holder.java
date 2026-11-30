package com.iflytek.sparkchain.core;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiAudio$Holder extends AiDataHolder<AiAudio$Holder, AiAudio> {
    private int bitDepth;
    private int channels;
    private String encoding;
    private int sampleRate;

    public AiAudio$Holder(String str) {
        super(new AiAudio(), str);
        this.encoding = AiAudio.ENCODING_DEFAULT;
        this.sampleRate = 16000;
        this.channels = 1;
        this.bitDepth = 16;
    }

    public AiAudio$Holder bitDepth(int i) {
        this.bitDepth = ((Integer) update(Integer.valueOf(this.bitDepth), Integer.valueOf(i))).intValue();
        return this;
    }

    public AiAudio$Holder channels(int i) {
        this.channels = ((Integer) update(Integer.valueOf(this.channels), Integer.valueOf(i))).intValue();
        return this;
    }

    public AiAudio$Holder encoding(String str) {
        this.encoding = (String) update(this.encoding, str);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public void paramSync(int i) {
        sync(i, "encoding", this.encoding.getBytes());
        sync(i, "sample_rate", Integer.valueOf(this.sampleRate));
        sync(i, "channels", Integer.valueOf(this.channels));
        sync(i, "bit_depth", Integer.valueOf(this.bitDepth));
        ByteBuffer byteBuffer = this.buffer;
        sync(i, "frame_size", Integer.valueOf(byteBuffer != null ? byteBuffer.capacity() : 0));
    }

    public AiAudio$Holder sampleRate(int i) {
        this.sampleRate = ((Integer) update(Integer.valueOf(this.sampleRate), Integer.valueOf(i))).intValue();
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public c type() {
        return c.AUDIO;
    }
}
