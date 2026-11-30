package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class FeatureConfig {
    private float dither;
    private int featureDim;
    private int sampleRate;

    public /* synthetic */ FeatureConfig(int i, int i2, float f, int i3, ts0 ts0Var) {
        this((i3 & 1) != 0 ? 16000 : i, (i3 & 2) != 0 ? 80 : i2, (i3 & 4) != 0 ? 0.0f : f);
    }

    public static /* synthetic */ FeatureConfig copy$default(FeatureConfig featureConfig, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = featureConfig.sampleRate;
        }
        if ((i3 & 2) != 0) {
            i2 = featureConfig.featureDim;
        }
        if ((i3 & 4) != 0) {
            f = featureConfig.dither;
        }
        return featureConfig.copy(i, i2, f);
    }

    public final int component1() {
        return this.sampleRate;
    }

    public final int component2() {
        return this.featureDim;
    }

    public final float component3() {
        return this.dither;
    }

    public final FeatureConfig copy(int i, int i2, float f) {
        return new FeatureConfig(i, i2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureConfig)) {
            return false;
        }
        FeatureConfig featureConfig = (FeatureConfig) obj;
        return this.sampleRate == featureConfig.sampleRate && this.featureDim == featureConfig.featureDim && Float.compare(this.dither, featureConfig.dither) == 0;
    }

    public final float getDither() {
        return this.dither;
    }

    public final int getFeatureDim() {
        return this.featureDim;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.sampleRate) * 31) + Integer.hashCode(this.featureDim)) * 31) + Float.hashCode(this.dither);
    }

    public final void setDither(float f) {
        this.dither = f;
    }

    public final void setFeatureDim(int i) {
        this.featureDim = i;
    }

    public final void setSampleRate(int i) {
        this.sampleRate = i;
    }

    public String toString() {
        return "FeatureConfig(sampleRate=" + this.sampleRate + ", featureDim=" + this.featureDim + ", dither=" + this.dither + ')';
    }

    public FeatureConfig(int i, int i2, float f) {
        this.sampleRate = i;
        this.featureDim = i2;
        this.dither = f;
    }

    public FeatureConfig() {
        this(0, 0, 0.0f, 7, null);
    }
}
