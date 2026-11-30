package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineTtsConfig {
    private int maxNumSentences;
    private OfflineTtsModelConfig model;
    private String ruleFars;
    private String ruleFsts;
    private float silenceScale;

    public /* synthetic */ OfflineTtsConfig(OfflineTtsModelConfig offlineTtsModelConfig, String str, String str2, int i, float f, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new OfflineTtsModelConfig(null, null, null, null, null, null, null, 0, false, null, 1023, null) : offlineTtsModelConfig, (i2 & 2) != 0 ? "" : str, (i2 & 4) == 0 ? str2 : "", (i2 & 8) != 0 ? 1 : i, (i2 & 16) != 0 ? 0.2f : f);
    }

    public static /* synthetic */ OfflineTtsConfig copy$default(OfflineTtsConfig offlineTtsConfig, OfflineTtsModelConfig offlineTtsModelConfig, String str, String str2, int i, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineTtsModelConfig = offlineTtsConfig.model;
        }
        if ((i2 & 2) != 0) {
            str = offlineTtsConfig.ruleFsts;
        }
        if ((i2 & 4) != 0) {
            str2 = offlineTtsConfig.ruleFars;
        }
        if ((i2 & 8) != 0) {
            i = offlineTtsConfig.maxNumSentences;
        }
        if ((i2 & 16) != 0) {
            f = offlineTtsConfig.silenceScale;
        }
        float f2 = f;
        String str3 = str2;
        return offlineTtsConfig.copy(offlineTtsModelConfig, str, str3, i, f2);
    }

    public final OfflineTtsModelConfig component1() {
        return this.model;
    }

    public final String component2() {
        return this.ruleFsts;
    }

    public final String component3() {
        return this.ruleFars;
    }

    public final int component4() {
        return this.maxNumSentences;
    }

    public final float component5() {
        return this.silenceScale;
    }

    public final OfflineTtsConfig copy(OfflineTtsModelConfig offlineTtsModelConfig, String str, String str2, int i, float f) {
        offlineTtsModelConfig.getClass();
        str.getClass();
        str2.getClass();
        return new OfflineTtsConfig(offlineTtsModelConfig, str, str2, i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsConfig)) {
            return false;
        }
        OfflineTtsConfig offlineTtsConfig = (OfflineTtsConfig) obj;
        return nc2.a(this.model, offlineTtsConfig.model) && nc2.a(this.ruleFsts, offlineTtsConfig.ruleFsts) && nc2.a(this.ruleFars, offlineTtsConfig.ruleFars) && this.maxNumSentences == offlineTtsConfig.maxNumSentences && Float.compare(this.silenceScale, offlineTtsConfig.silenceScale) == 0;
    }

    public final int getMaxNumSentences() {
        return this.maxNumSentences;
    }

    public final OfflineTtsModelConfig getModel() {
        return this.model;
    }

    public final String getRuleFars() {
        return this.ruleFars;
    }

    public final String getRuleFsts() {
        return this.ruleFsts;
    }

    public final float getSilenceScale() {
        return this.silenceScale;
    }

    public int hashCode() {
        return (((((((this.model.hashCode() * 31) + this.ruleFsts.hashCode()) * 31) + this.ruleFars.hashCode()) * 31) + Integer.hashCode(this.maxNumSentences)) * 31) + Float.hashCode(this.silenceScale);
    }

    public final void setMaxNumSentences(int i) {
        this.maxNumSentences = i;
    }

    public final void setModel(OfflineTtsModelConfig offlineTtsModelConfig) {
        offlineTtsModelConfig.getClass();
        this.model = offlineTtsModelConfig;
    }

    public final void setRuleFars(String str) {
        str.getClass();
        this.ruleFars = str;
    }

    public final void setRuleFsts(String str) {
        str.getClass();
        this.ruleFsts = str;
    }

    public final void setSilenceScale(float f) {
        this.silenceScale = f;
    }

    public String toString() {
        return "OfflineTtsConfig(model=" + this.model + ", ruleFsts=" + this.ruleFsts + ", ruleFars=" + this.ruleFars + ", maxNumSentences=" + this.maxNumSentences + ", silenceScale=" + this.silenceScale + ')';
    }

    public OfflineTtsConfig(OfflineTtsModelConfig offlineTtsModelConfig, String str, String str2, int i, float f) {
        offlineTtsModelConfig.getClass();
        str.getClass();
        str2.getClass();
        this.model = offlineTtsModelConfig;
        this.ruleFsts = str;
        this.ruleFars = str2;
        this.maxNumSentences = i;
        this.silenceScale = f;
    }

    public OfflineTtsConfig() {
        this(null, null, null, 0, 0.0f, 31, null);
    }
}
