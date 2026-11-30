package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineMedAsrCtcModelConfig {
    private String model;

    public /* synthetic */ OfflineMedAsrCtcModelConfig(String str, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ OfflineMedAsrCtcModelConfig copy$default(OfflineMedAsrCtcModelConfig offlineMedAsrCtcModelConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineMedAsrCtcModelConfig.model;
        }
        return offlineMedAsrCtcModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OfflineMedAsrCtcModelConfig copy(String str) {
        str.getClass();
        return new OfflineMedAsrCtcModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflineMedAsrCtcModelConfig) && nc2.a(this.model, ((OfflineMedAsrCtcModelConfig) obj).model);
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
        return "OfflineMedAsrCtcModelConfig(model=" + this.model + ')';
    }

    public OfflineMedAsrCtcModelConfig(String str) {
        str.getClass();
        this.model = str;
    }

    public OfflineMedAsrCtcModelConfig() {
        this(null, 1, null);
    }
}
