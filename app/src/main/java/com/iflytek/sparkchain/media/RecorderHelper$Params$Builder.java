package com.iflytek.sparkchain.media;

import com.iflytek.sparkchain.media.listener.DecibelListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RecorderHelper$Params$Builder extends RecorderHelper$BaseParams {
    public RecorderHelper$Params build() {
        return new RecorderHelper$Params(this, null);
    }

    public RecorderHelper$Params$Builder channel(short s) {
        this.channel = s;
        return this;
    }

    public RecorderHelper$Params$Builder format(int i) {
        this.format = i;
        return this;
    }

    public RecorderHelper$Params$Builder listener(DecibelListener decibelListener) {
        this.listener = decibelListener;
        return this;
    }

    public RecorderHelper$Params$Builder rate(int i) {
        this.rate = i;
        return this;
    }

    public RecorderHelper$Params$Builder size(int i) {
        this.size = i;
        return this;
    }

    public RecorderHelper$Params$Builder source(int i) {
        this.source = i;
        return this;
    }
}
