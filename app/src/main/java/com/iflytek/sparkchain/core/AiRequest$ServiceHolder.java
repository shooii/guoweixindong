package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiRequest$ServiceHolder extends AiRequest$ParamBuilder<AiRequest$ServiceHolder> {
    private final AiRequest$Builder builder;

    public AiRequest$ServiceHolder(AiRequest$Builder aiRequest$Builder) {
        this.builder = aiRequest$Builder;
        this.handle = aiRequest$Builder.handle;
    }

    public AiRequest$ServiceHolder ctrl(AiData aiData) {
        aiData.syncCtrl(this.handle);
        return this;
    }

    public AiRequest$Builder end() {
        return this.builder;
    }
}
