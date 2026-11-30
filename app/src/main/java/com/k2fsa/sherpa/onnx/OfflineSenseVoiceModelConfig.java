package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineSenseVoiceModelConfig {
    private String language;
    private String model;
    private QnnConfig qnnConfig;
    private boolean useInverseTextNormalization;

    public /* synthetic */ OfflineSenseVoiceModelConfig(String str, String str2, boolean z, QnnConfig qnnConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? new QnnConfig(null, null, null, 7, null) : qnnConfig);
    }

    public static /* synthetic */ OfflineSenseVoiceModelConfig copy$default(OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig, String str, String str2, boolean z, QnnConfig qnnConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineSenseVoiceModelConfig.model;
        }
        if ((i & 2) != 0) {
            str2 = offlineSenseVoiceModelConfig.language;
        }
        if ((i & 4) != 0) {
            z = offlineSenseVoiceModelConfig.useInverseTextNormalization;
        }
        if ((i & 8) != 0) {
            qnnConfig = offlineSenseVoiceModelConfig.qnnConfig;
        }
        return offlineSenseVoiceModelConfig.copy(str, str2, z, qnnConfig);
    }

    public final String component1() {
        return this.model;
    }

    public final String component2() {
        return this.language;
    }

    public final boolean component3() {
        return this.useInverseTextNormalization;
    }

    public final QnnConfig component4() {
        return this.qnnConfig;
    }

    public final OfflineSenseVoiceModelConfig copy(String str, String str2, boolean z, QnnConfig qnnConfig) {
        str.getClass();
        str2.getClass();
        qnnConfig.getClass();
        return new OfflineSenseVoiceModelConfig(str, str2, z, qnnConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSenseVoiceModelConfig)) {
            return false;
        }
        OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig = (OfflineSenseVoiceModelConfig) obj;
        return nc2.a(this.model, offlineSenseVoiceModelConfig.model) && nc2.a(this.language, offlineSenseVoiceModelConfig.language) && this.useInverseTextNormalization == offlineSenseVoiceModelConfig.useInverseTextNormalization && nc2.a(this.qnnConfig, offlineSenseVoiceModelConfig.qnnConfig);
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getModel() {
        return this.model;
    }

    public final QnnConfig getQnnConfig() {
        return this.qnnConfig;
    }

    public final boolean getUseInverseTextNormalization() {
        return this.useInverseTextNormalization;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((this.model.hashCode() * 31) + this.language.hashCode()) * 31;
        boolean z = this.useInverseTextNormalization;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.qnnConfig.hashCode();
    }

    public final void setLanguage(String str) {
        str.getClass();
        this.language = str;
    }

    public final void setModel(String str) {
        str.getClass();
        this.model = str;
    }

    public final void setQnnConfig(QnnConfig qnnConfig) {
        qnnConfig.getClass();
        this.qnnConfig = qnnConfig;
    }

    public final void setUseInverseTextNormalization(boolean z) {
        this.useInverseTextNormalization = z;
    }

    public String toString() {
        return "OfflineSenseVoiceModelConfig(model=" + this.model + ", language=" + this.language + ", useInverseTextNormalization=" + this.useInverseTextNormalization + ", qnnConfig=" + this.qnnConfig + ')';
    }

    public OfflineSenseVoiceModelConfig(String str, String str2, boolean z, QnnConfig qnnConfig) {
        str.getClass();
        str2.getClass();
        qnnConfig.getClass();
        this.model = str;
        this.language = str2;
        this.useInverseTextNormalization = z;
        this.qnnConfig = qnnConfig;
    }

    public OfflineSenseVoiceModelConfig() {
        this(null, null, false, null, 15, null);
    }
}
