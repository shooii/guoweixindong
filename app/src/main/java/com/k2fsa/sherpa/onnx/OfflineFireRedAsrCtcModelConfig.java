package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineFireRedAsrCtcModelConfig {
    private String model;

    public /* synthetic */ OfflineFireRedAsrCtcModelConfig(String str, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ OfflineFireRedAsrCtcModelConfig copy$default(OfflineFireRedAsrCtcModelConfig offlineFireRedAsrCtcModelConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineFireRedAsrCtcModelConfig.model;
        }
        return offlineFireRedAsrCtcModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OfflineFireRedAsrCtcModelConfig copy(String str) {
        str.getClass();
        return new OfflineFireRedAsrCtcModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflineFireRedAsrCtcModelConfig) && nc2.a(this.model, ((OfflineFireRedAsrCtcModelConfig) obj).model);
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
        return "OfflineFireRedAsrCtcModelConfig(model=" + this.model + ')';
    }

    public OfflineFireRedAsrCtcModelConfig(String str) {
        str.getClass();
        this.model = str;
    }

    public OfflineFireRedAsrCtcModelConfig() {
        this(null, 1, null);
    }
}
