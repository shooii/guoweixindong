package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiRequest$HeaderHolder extends AiRequest$ParamBuilder<AiRequest$HeaderHolder> {
    private final AiRequest$Builder builder;

    public AiRequest$HeaderHolder(AiRequest$Builder aiRequest$Builder) {
        this.builder = aiRequest$Builder;
        this.handle = aiRequest$Builder.handle;
    }

    public AiRequest$Builder end() {
        return this.builder;
    }
}
