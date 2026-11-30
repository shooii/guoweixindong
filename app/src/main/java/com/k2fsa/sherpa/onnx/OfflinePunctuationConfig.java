package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflinePunctuationConfig {
    private OfflinePunctuationModelConfig model;

    public OfflinePunctuationConfig(OfflinePunctuationModelConfig offlinePunctuationModelConfig) {
        offlinePunctuationModelConfig.getClass();
        this.model = offlinePunctuationModelConfig;
    }

    public static /* synthetic */ OfflinePunctuationConfig copy$default(OfflinePunctuationConfig offlinePunctuationConfig, OfflinePunctuationModelConfig offlinePunctuationModelConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            offlinePunctuationModelConfig = offlinePunctuationConfig.model;
        }
        return offlinePunctuationConfig.copy(offlinePunctuationModelConfig);
    }

    public final OfflinePunctuationModelConfig component1() {
        return this.model;
    }

    public final OfflinePunctuationConfig copy(OfflinePunctuationModelConfig offlinePunctuationModelConfig) {
        offlinePunctuationModelConfig.getClass();
        return new OfflinePunctuationConfig(offlinePunctuationModelConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflinePunctuationConfig) && nc2.a(this.model, ((OfflinePunctuationConfig) obj).model);
    }

    public final OfflinePunctuationModelConfig getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public final void setModel(OfflinePunctuationModelConfig offlinePunctuationModelConfig) {
        offlinePunctuationModelConfig.getClass();
        this.model = offlinePunctuationModelConfig;
    }

    public String toString() {
        return "OfflinePunctuationConfig(model=" + this.model + ')';
    }
}
