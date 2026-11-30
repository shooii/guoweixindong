package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlinePunctuationConfig {
    private OnlinePunctuationModelConfig model;

    public OnlinePunctuationConfig(OnlinePunctuationModelConfig onlinePunctuationModelConfig) {
        onlinePunctuationModelConfig.getClass();
        this.model = onlinePunctuationModelConfig;
    }

    public static /* synthetic */ OnlinePunctuationConfig copy$default(OnlinePunctuationConfig onlinePunctuationConfig, OnlinePunctuationModelConfig onlinePunctuationModelConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            onlinePunctuationModelConfig = onlinePunctuationConfig.model;
        }
        return onlinePunctuationConfig.copy(onlinePunctuationModelConfig);
    }

    public final OnlinePunctuationModelConfig component1() {
        return this.model;
    }

    public final OnlinePunctuationConfig copy(OnlinePunctuationModelConfig onlinePunctuationModelConfig) {
        onlinePunctuationModelConfig.getClass();
        return new OnlinePunctuationConfig(onlinePunctuationModelConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnlinePunctuationConfig) && nc2.a(this.model, ((OnlinePunctuationConfig) obj).model);
    }

    public final OnlinePunctuationModelConfig getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public final void setModel(OnlinePunctuationModelConfig onlinePunctuationModelConfig) {
        onlinePunctuationModelConfig.getClass();
        this.model = onlinePunctuationModelConfig;
    }

    public String toString() {
        return "OnlinePunctuationConfig(model=" + this.model + ')';
    }
}
