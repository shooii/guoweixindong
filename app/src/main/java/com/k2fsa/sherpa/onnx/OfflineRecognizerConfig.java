package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineRecognizerConfig {
    private float blankPenalty;
    private String decodingMethod;
    private FeatureConfig featConfig;
    private String hotwordsFile;
    private float hotwordsScore;
    private HomophoneReplacerConfig hr;
    private int maxActivePaths;
    private OfflineModelConfig modelConfig;
    private String ruleFars;
    private String ruleFsts;

    public /* synthetic */ OfflineRecognizerConfig(FeatureConfig featureConfig, OfflineModelConfig offlineModelConfig, HomophoneReplacerConfig homophoneReplacerConfig, String str, int i, String str2, float f, String str3, String str4, float f2, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new FeatureConfig(0, 0, 0.0f, 7, null) : featureConfig, (i2 & 2) != 0 ? new OfflineModelConfig(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, null, 33554431, null) : offlineModelConfig, (i2 & 4) != 0 ? new HomophoneReplacerConfig(null, null, null, 7, null) : homophoneReplacerConfig, (i2 & 8) != 0 ? "greedy_search" : str, (i2 & 16) != 0 ? 4 : i, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? 1.5f : f, (i2 & bc.d) != 0 ? "" : str3, (i2 & bc.e) == 0 ? str4 : "", (i2 & 512) != 0 ? 0.0f : f2);
    }

    public static /* synthetic */ OfflineRecognizerConfig copy$default(OfflineRecognizerConfig offlineRecognizerConfig, FeatureConfig featureConfig, OfflineModelConfig offlineModelConfig, HomophoneReplacerConfig homophoneReplacerConfig, String str, int i, String str2, float f, String str3, String str4, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            featureConfig = offlineRecognizerConfig.featConfig;
        }
        if ((i2 & 2) != 0) {
            offlineModelConfig = offlineRecognizerConfig.modelConfig;
        }
        if ((i2 & 4) != 0) {
            homophoneReplacerConfig = offlineRecognizerConfig.hr;
        }
        if ((i2 & 8) != 0) {
            str = offlineRecognizerConfig.decodingMethod;
        }
        if ((i2 & 16) != 0) {
            i = offlineRecognizerConfig.maxActivePaths;
        }
        if ((i2 & 32) != 0) {
            str2 = offlineRecognizerConfig.hotwordsFile;
        }
        if ((i2 & 64) != 0) {
            f = offlineRecognizerConfig.hotwordsScore;
        }
        if ((i2 & bc.d) != 0) {
            str3 = offlineRecognizerConfig.ruleFsts;
        }
        if ((i2 & bc.e) != 0) {
            str4 = offlineRecognizerConfig.ruleFars;
        }
        if ((i2 & 512) != 0) {
            f2 = offlineRecognizerConfig.blankPenalty;
        }
        String str5 = str4;
        float f3 = f2;
        float f4 = f;
        String str6 = str3;
        int i3 = i;
        String str7 = str2;
        return offlineRecognizerConfig.copy(featureConfig, offlineModelConfig, homophoneReplacerConfig, str, i3, str7, f4, str6, str5, f3);
    }

    public final FeatureConfig component1() {
        return this.featConfig;
    }

    public final float component10() {
        return this.blankPenalty;
    }

    public final OfflineModelConfig component2() {
        return this.modelConfig;
    }

    public final HomophoneReplacerConfig component3() {
        return this.hr;
    }

    public final String component4() {
        return this.decodingMethod;
    }

    public final int component5() {
        return this.maxActivePaths;
    }

    public final String component6() {
        return this.hotwordsFile;
    }

    public final float component7() {
        return this.hotwordsScore;
    }

    public final String component8() {
        return this.ruleFsts;
    }

    public final String component9() {
        return this.ruleFars;
    }

    public final OfflineRecognizerConfig copy(FeatureConfig featureConfig, OfflineModelConfig offlineModelConfig, HomophoneReplacerConfig homophoneReplacerConfig, String str, int i, String str2, float f, String str3, String str4, float f2) {
        featureConfig.getClass();
        offlineModelConfig.getClass();
        homophoneReplacerConfig.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new OfflineRecognizerConfig(featureConfig, offlineModelConfig, homophoneReplacerConfig, str, i, str2, f, str3, str4, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineRecognizerConfig)) {
            return false;
        }
        OfflineRecognizerConfig offlineRecognizerConfig = (OfflineRecognizerConfig) obj;
        return nc2.a(this.featConfig, offlineRecognizerConfig.featConfig) && nc2.a(this.modelConfig, offlineRecognizerConfig.modelConfig) && nc2.a(this.hr, offlineRecognizerConfig.hr) && nc2.a(this.decodingMethod, offlineRecognizerConfig.decodingMethod) && this.maxActivePaths == offlineRecognizerConfig.maxActivePaths && nc2.a(this.hotwordsFile, offlineRecognizerConfig.hotwordsFile) && Float.compare(this.hotwordsScore, offlineRecognizerConfig.hotwordsScore) == 0 && nc2.a(this.ruleFsts, offlineRecognizerConfig.ruleFsts) && nc2.a(this.ruleFars, offlineRecognizerConfig.ruleFars) && Float.compare(this.blankPenalty, offlineRecognizerConfig.blankPenalty) == 0;
    }

    public final float getBlankPenalty() {
        return this.blankPenalty;
    }

    public final String getDecodingMethod() {
        return this.decodingMethod;
    }

    public final FeatureConfig getFeatConfig() {
        return this.featConfig;
    }

    public final String getHotwordsFile() {
        return this.hotwordsFile;
    }

    public final float getHotwordsScore() {
        return this.hotwordsScore;
    }

    public final HomophoneReplacerConfig getHr() {
        return this.hr;
    }

    public final int getMaxActivePaths() {
        return this.maxActivePaths;
    }

    public final OfflineModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public final String getRuleFars() {
        return this.ruleFars;
    }

    public final String getRuleFsts() {
        return this.ruleFsts;
    }

    public int hashCode() {
        return (((((((((((((((((this.featConfig.hashCode() * 31) + this.modelConfig.hashCode()) * 31) + this.hr.hashCode()) * 31) + this.decodingMethod.hashCode()) * 31) + Integer.hashCode(this.maxActivePaths)) * 31) + this.hotwordsFile.hashCode()) * 31) + Float.hashCode(this.hotwordsScore)) * 31) + this.ruleFsts.hashCode()) * 31) + this.ruleFars.hashCode()) * 31) + Float.hashCode(this.blankPenalty);
    }

    public final void setBlankPenalty(float f) {
        this.blankPenalty = f;
    }

    public final void setDecodingMethod(String str) {
        str.getClass();
        this.decodingMethod = str;
    }

    public final void setFeatConfig(FeatureConfig featureConfig) {
        featureConfig.getClass();
        this.featConfig = featureConfig;
    }

    public final void setHotwordsFile(String str) {
        str.getClass();
        this.hotwordsFile = str;
    }

    public final void setHotwordsScore(float f) {
        this.hotwordsScore = f;
    }

    public final void setHr(HomophoneReplacerConfig homophoneReplacerConfig) {
        homophoneReplacerConfig.getClass();
        this.hr = homophoneReplacerConfig;
    }

    public final void setMaxActivePaths(int i) {
        this.maxActivePaths = i;
    }

    public final void setModelConfig(OfflineModelConfig offlineModelConfig) {
        offlineModelConfig.getClass();
        this.modelConfig = offlineModelConfig;
    }

    public final void setRuleFars(String str) {
        str.getClass();
        this.ruleFars = str;
    }

    public final void setRuleFsts(String str) {
        str.getClass();
        this.ruleFsts = str;
    }

    public String toString() {
        return "OfflineRecognizerConfig(featConfig=" + this.featConfig + ", modelConfig=" + this.modelConfig + ", hr=" + this.hr + ", decodingMethod=" + this.decodingMethod + ", maxActivePaths=" + this.maxActivePaths + ", hotwordsFile=" + this.hotwordsFile + ", hotwordsScore=" + this.hotwordsScore + ", ruleFsts=" + this.ruleFsts + ", ruleFars=" + this.ruleFars + ", blankPenalty=" + this.blankPenalty + ')';
    }

    public OfflineRecognizerConfig(FeatureConfig featureConfig, OfflineModelConfig offlineModelConfig, HomophoneReplacerConfig homophoneReplacerConfig, String str, int i, String str2, float f, String str3, String str4, float f2) {
        featureConfig.getClass();
        offlineModelConfig.getClass();
        homophoneReplacerConfig.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.featConfig = featureConfig;
        this.modelConfig = offlineModelConfig;
        this.hr = homophoneReplacerConfig;
        this.decodingMethod = str;
        this.maxActivePaths = i;
        this.hotwordsFile = str2;
        this.hotwordsScore = f;
        this.ruleFsts = str3;
        this.ruleFars = str4;
        this.blankPenalty = f2;
    }

    public OfflineRecognizerConfig() {
        this(null, null, null, null, 0, null, 0.0f, null, null, 0.0f, 1023, null);
    }
}
