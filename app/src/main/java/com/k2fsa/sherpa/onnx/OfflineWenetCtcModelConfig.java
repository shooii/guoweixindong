package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineWenetCtcModelConfig {
    private String model;

    public /* synthetic */ OfflineWenetCtcModelConfig(String str, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ OfflineWenetCtcModelConfig copy$default(OfflineWenetCtcModelConfig offlineWenetCtcModelConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineWenetCtcModelConfig.model;
        }
        return offlineWenetCtcModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OfflineWenetCtcModelConfig copy(String str) {
        str.getClass();
        return new OfflineWenetCtcModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflineWenetCtcModelConfig) && nc2.a(this.model, ((OfflineWenetCtcModelConfig) obj).model);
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
        return "OfflineWenetCtcModelConfig(model=" + this.model + ')';
    }

    public OfflineWenetCtcModelConfig(String str) {
        str.getClass();
        this.model = str;
    }

    public OfflineWenetCtcModelConfig() {
        this(null, 1, null);
    }
}
