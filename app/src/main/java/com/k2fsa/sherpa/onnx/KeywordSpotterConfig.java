package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class KeywordSpotterConfig {
    private FeatureConfig featConfig;
    private String keywordsFile;
    private float keywordsScore;
    private float keywordsThreshold;
    private int maxActivePaths;
    private OnlineModelConfig modelConfig;
    private int numTrailingBlanks;

    public /* synthetic */ KeywordSpotterConfig(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, int i, String str, float f, float f2, int i2, int i3, ts0 ts0Var) {
        this((i3 & 1) != 0 ? new FeatureConfig(0, 0, 0.0f, 7, null) : featureConfig, (i3 & 2) != 0 ? new OnlineModelConfig(null, null, null, null, null, null, 0, false, null, null, null, null, 4095, null) : onlineModelConfig, (i3 & 4) != 0 ? 4 : i, (i3 & 8) != 0 ? "keywords.txt" : str, (i3 & 16) != 0 ? 1.5f : f, (i3 & 32) != 0 ? 0.25f : f2, (i3 & 64) != 0 ? 2 : i2);
    }

    public static /* synthetic */ KeywordSpotterConfig copy$default(KeywordSpotterConfig keywordSpotterConfig, FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, int i, String str, float f, float f2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            featureConfig = keywordSpotterConfig.featConfig;
        }
        if ((i3 & 2) != 0) {
            onlineModelConfig = keywordSpotterConfig.modelConfig;
        }
        if ((i3 & 4) != 0) {
            i = keywordSpotterConfig.maxActivePaths;
        }
        if ((i3 & 8) != 0) {
            str = keywordSpotterConfig.keywordsFile;
        }
        if ((i3 & 16) != 0) {
            f = keywordSpotterConfig.keywordsScore;
        }
        if ((i3 & 32) != 0) {
            f2 = keywordSpotterConfig.keywordsThreshold;
        }
        if ((i3 & 64) != 0) {
            i2 = keywordSpotterConfig.numTrailingBlanks;
        }
        float f3 = f2;
        int i4 = i2;
        float f4 = f;
        int i5 = i;
        return keywordSpotterConfig.copy(featureConfig, onlineModelConfig, i5, str, f4, f3, i4);
    }

    public final FeatureConfig component1() {
        return this.featConfig;
    }

    public final OnlineModelConfig component2() {
        return this.modelConfig;
    }

    public final int component3() {
        return this.maxActivePaths;
    }

    public final String component4() {
        return this.keywordsFile;
    }

    public final float component5() {
        return this.keywordsScore;
    }

    public final float component6() {
        return this.keywordsThreshold;
    }

    public final int component7() {
        return this.numTrailingBlanks;
    }

    public final KeywordSpotterConfig copy(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, int i, String str, float f, float f2, int i2) {
        featureConfig.getClass();
        onlineModelConfig.getClass();
        str.getClass();
        return new KeywordSpotterConfig(featureConfig, onlineModelConfig, i, str, f, f2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeywordSpotterConfig)) {
            return false;
        }
        KeywordSpotterConfig keywordSpotterConfig = (KeywordSpotterConfig) obj;
        return nc2.a(this.featConfig, keywordSpotterConfig.featConfig) && nc2.a(this.modelConfig, keywordSpotterConfig.modelConfig) && this.maxActivePaths == keywordSpotterConfig.maxActivePaths && nc2.a(this.keywordsFile, keywordSpotterConfig.keywordsFile) && Float.compare(this.keywordsScore, keywordSpotterConfig.keywordsScore) == 0 && Float.compare(this.keywordsThreshold, keywordSpotterConfig.keywordsThreshold) == 0 && this.numTrailingBlanks == keywordSpotterConfig.numTrailingBlanks;
    }

    public final FeatureConfig getFeatConfig() {
        return this.featConfig;
    }

    public final String getKeywordsFile() {
        return this.keywordsFile;
    }

    public final float getKeywordsScore() {
        return this.keywordsScore;
    }

    public final float getKeywordsThreshold() {
        return this.keywordsThreshold;
    }

    public final int getMaxActivePaths() {
        return this.maxActivePaths;
    }

    public final OnlineModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public final int getNumTrailingBlanks() {
        return this.numTrailingBlanks;
    }

    public int hashCode() {
        return (((((((((((this.featConfig.hashCode() * 31) + this.modelConfig.hashCode()) * 31) + Integer.hashCode(this.maxActivePaths)) * 31) + this.keywordsFile.hashCode()) * 31) + Float.hashCode(this.keywordsScore)) * 31) + Float.hashCode(this.keywordsThreshold)) * 31) + Integer.hashCode(this.numTrailingBlanks);
    }

    public final void setFeatConfig(FeatureConfig featureConfig) {
        featureConfig.getClass();
        this.featConfig = featureConfig;
    }

    public final void setKeywordsFile(String str) {
        str.getClass();
        this.keywordsFile = str;
    }

    public final void setKeywordsScore(float f) {
        this.keywordsScore = f;
    }

    public final void setKeywordsThreshold(float f) {
        this.keywordsThreshold = f;
    }

    public final void setMaxActivePaths(int i) {
        this.maxActivePaths = i;
    }

    public final void setModelConfig(OnlineModelConfig onlineModelConfig) {
        onlineModelConfig.getClass();
        this.modelConfig = onlineModelConfig;
    }

    public final void setNumTrailingBlanks(int i) {
        this.numTrailingBlanks = i;
    }

    public String toString() {
        return "KeywordSpotterConfig(featConfig=" + this.featConfig + ", modelConfig=" + this.modelConfig + ", maxActivePaths=" + this.maxActivePaths + ", keywordsFile=" + this.keywordsFile + ", keywordsScore=" + this.keywordsScore + ", keywordsThreshold=" + this.keywordsThreshold + ", numTrailingBlanks=" + this.numTrailingBlanks + ')';
    }

    public KeywordSpotterConfig(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, int i, String str, float f, float f2, int i2) {
        featureConfig.getClass();
        onlineModelConfig.getClass();
        str.getClass();
        this.featConfig = featureConfig;
        this.modelConfig = onlineModelConfig;
        this.maxActivePaths = i;
        this.keywordsFile = str;
        this.keywordsScore = f;
        this.keywordsThreshold = f2;
        this.numTrailingBlanks = i2;
    }

    public KeywordSpotterConfig() {
        this(null, null, 0, null, 0.0f, 0.0f, 0, 127, null);
    }
}
