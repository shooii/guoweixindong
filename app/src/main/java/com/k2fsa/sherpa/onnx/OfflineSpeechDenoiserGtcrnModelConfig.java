package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineSpeechDenoiserGtcrnModelConfig {
    private String model;

    public /* synthetic */ OfflineSpeechDenoiserGtcrnModelConfig(String str, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ OfflineSpeechDenoiserGtcrnModelConfig copy$default(OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineSpeechDenoiserGtcrnModelConfig.model;
        }
        return offlineSpeechDenoiserGtcrnModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OfflineSpeechDenoiserGtcrnModelConfig copy(String str) {
        str.getClass();
        return new OfflineSpeechDenoiserGtcrnModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflineSpeechDenoiserGtcrnModelConfig) && nc2.a(this.model, ((OfflineSpeechDenoiserGtcrnModelConfig) obj).model);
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
        return "OfflineSpeechDenoiserGtcrnModelConfig(model=" + this.model + ')';
    }

    public OfflineSpeechDenoiserGtcrnModelConfig(String str) {
        str.getClass();
        this.model = str;
    }

    public OfflineSpeechDenoiserGtcrnModelConfig() {
        this(null, 1, null);
    }
}
