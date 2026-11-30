package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineSpeechDenoiserConfig {
    private OfflineSpeechDenoiserModelConfig model;

    public /* synthetic */ OnlineSpeechDenoiserConfig(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? new OfflineSpeechDenoiserModelConfig(null, null, 0, false, null, 31, null) : offlineSpeechDenoiserModelConfig);
    }

    public static /* synthetic */ OnlineSpeechDenoiserConfig copy$default(OnlineSpeechDenoiserConfig onlineSpeechDenoiserConfig, OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            offlineSpeechDenoiserModelConfig = onlineSpeechDenoiserConfig.model;
        }
        return onlineSpeechDenoiserConfig.copy(offlineSpeechDenoiserModelConfig);
    }

    public final OfflineSpeechDenoiserModelConfig component1() {
        return this.model;
    }

    public final OnlineSpeechDenoiserConfig copy(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig) {
        offlineSpeechDenoiserModelConfig.getClass();
        return new OnlineSpeechDenoiserConfig(offlineSpeechDenoiserModelConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnlineSpeechDenoiserConfig) && nc2.a(this.model, ((OnlineSpeechDenoiserConfig) obj).model);
    }

    public final OfflineSpeechDenoiserModelConfig getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public final void setModel(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig) {
        offlineSpeechDenoiserModelConfig.getClass();
        this.model = offlineSpeechDenoiserModelConfig;
    }

    public String toString() {
        return "OnlineSpeechDenoiserConfig(model=" + this.model + ')';
    }

    public OnlineSpeechDenoiserConfig(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig) {
        offlineSpeechDenoiserModelConfig.getClass();
        this.model = offlineSpeechDenoiserModelConfig;
    }

    public OnlineSpeechDenoiserConfig() {
        this(null, 1, null);
    }
}
