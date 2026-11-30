package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineSpeechDenoiserConfig {
    private OfflineSpeechDenoiserModelConfig model;

    public /* synthetic */ OfflineSpeechDenoiserConfig(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? new OfflineSpeechDenoiserModelConfig(null, null, 0, false, null, 31, null) : offlineSpeechDenoiserModelConfig);
    }

    public static /* synthetic */ OfflineSpeechDenoiserConfig copy$default(OfflineSpeechDenoiserConfig offlineSpeechDenoiserConfig, OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            offlineSpeechDenoiserModelConfig = offlineSpeechDenoiserConfig.model;
        }
        return offlineSpeechDenoiserConfig.copy(offlineSpeechDenoiserModelConfig);
    }

    public final OfflineSpeechDenoiserModelConfig component1() {
        return this.model;
    }

    public final OfflineSpeechDenoiserConfig copy(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig) {
        offlineSpeechDenoiserModelConfig.getClass();
        return new OfflineSpeechDenoiserConfig(offlineSpeechDenoiserModelConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflineSpeechDenoiserConfig) && nc2.a(this.model, ((OfflineSpeechDenoiserConfig) obj).model);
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
        return "OfflineSpeechDenoiserConfig(model=" + this.model + ')';
    }

    public OfflineSpeechDenoiserConfig(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig) {
        offlineSpeechDenoiserModelConfig.getClass();
        this.model = offlineSpeechDenoiserModelConfig;
    }

    public OfflineSpeechDenoiserConfig() {
        this(null, 1, null);
    }
}
