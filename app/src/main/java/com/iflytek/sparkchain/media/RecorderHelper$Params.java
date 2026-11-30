package com.iflytek.sparkchain.media;

import com.iflytek.sparkchain.media.listener.DecibelListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RecorderHelper$Params extends RecorderHelper$BaseParams {
    private RecorderHelper$Params(RecorderHelper$Params$Builder recorderHelper$Params$Builder) {
        this.source = recorderHelper$Params$Builder.source;
        this.rate = recorderHelper$Params$Builder.rate;
        this.channel = recorderHelper$Params$Builder.channel;
        this.format = recorderHelper$Params$Builder.format;
        this.size = recorderHelper$Params$Builder.size;
        this.listener = recorderHelper$Params$Builder.listener;
    }

    public static RecorderHelper$Params$Builder builder() {
        return new RecorderHelper$Params$Builder();
    }

    public short getChannel() {
        return this.channel;
    }

    public int getFormat() {
        return this.format;
    }

    public DecibelListener getListener() {
        return this.listener;
    }

    public int getRate() {
        return this.rate;
    }

    public int getSize() {
        return this.size;
    }

    public int getSource() {
        return this.source;
    }

    public /* synthetic */ RecorderHelper$Params(RecorderHelper$Params$Builder recorderHelper$Params$Builder, RecorderHelper$1 recorderHelper$1) {
        this(recorderHelper$Params$Builder);
    }
}
