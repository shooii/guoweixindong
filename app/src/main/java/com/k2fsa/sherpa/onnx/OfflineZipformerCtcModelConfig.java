package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineZipformerCtcModelConfig {
    private String model;
    private QnnConfig qnnConfig;

    public /* synthetic */ OfflineZipformerCtcModelConfig(String str, QnnConfig qnnConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new QnnConfig(null, null, null, 7, null) : qnnConfig);
    }

    public static /* synthetic */ OfflineZipformerCtcModelConfig copy$default(OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig, String str, QnnConfig qnnConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineZipformerCtcModelConfig.model;
        }
        if ((i & 2) != 0) {
            qnnConfig = offlineZipformerCtcModelConfig.qnnConfig;
        }
        return offlineZipformerCtcModelConfig.copy(str, qnnConfig);
    }

    public final String component1() {
        return this.model;
    }

    public final QnnConfig component2() {
        return this.qnnConfig;
    }

    public final OfflineZipformerCtcModelConfig copy(String str, QnnConfig qnnConfig) {
        str.getClass();
        qnnConfig.getClass();
        return new OfflineZipformerCtcModelConfig(str, qnnConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineZipformerCtcModelConfig)) {
            return false;
        }
        OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig = (OfflineZipformerCtcModelConfig) obj;
        return nc2.a(this.model, offlineZipformerCtcModelConfig.model) && nc2.a(this.qnnConfig, offlineZipformerCtcModelConfig.qnnConfig);
    }

    public final String getModel() {
        return this.model;
    }

    public final QnnConfig getQnnConfig() {
        return this.qnnConfig;
    }

    public int hashCode() {
        return (this.model.hashCode() * 31) + this.qnnConfig.hashCode();
    }

    public final void setModel(String str) {
        str.getClass();
        this.model = str;
    }

    public final void setQnnConfig(QnnConfig qnnConfig) {
        qnnConfig.getClass();
        this.qnnConfig = qnnConfig;
    }

    public String toString() {
        return "OfflineZipformerCtcModelConfig(model=" + this.model + ", qnnConfig=" + this.qnnConfig + ')';
    }

    public OfflineZipformerCtcModelConfig(String str, QnnConfig qnnConfig) {
        str.getClass();
        qnnConfig.getClass();
        this.model = str;
        this.qnnConfig = qnnConfig;
    }

    public OfflineZipformerCtcModelConfig() {
        this(null, null, 3, null);
    }
}
