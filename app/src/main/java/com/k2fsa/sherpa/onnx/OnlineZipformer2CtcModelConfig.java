package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineZipformer2CtcModelConfig {
    private String model;

    public /* synthetic */ OnlineZipformer2CtcModelConfig(String str, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ OnlineZipformer2CtcModelConfig copy$default(OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onlineZipformer2CtcModelConfig.model;
        }
        return onlineZipformer2CtcModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OnlineZipformer2CtcModelConfig copy(String str) {
        str.getClass();
        return new OnlineZipformer2CtcModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnlineZipformer2CtcModelConfig) && nc2.a(this.model, ((OnlineZipformer2CtcModelConfig) obj).model);
    }

    public final String getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public final void setModel(String str) {
        str.getClass();
        this.model = str;
    }

    public String toString() {
        return "OnlineZipformer2CtcModelConfig(model=" + this.model + ')';
    }

    public OnlineZipformer2CtcModelConfig(String str) {
        str.getClass();
        this.model = str;
    }

    public OnlineZipformer2CtcModelConfig() {
        this(null, 1, null);
    }
}
