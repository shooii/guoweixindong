package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SileroVadModelConfig {
    private float maxSpeechDuration;
    private float minSilenceDuration;
    private float minSpeechDuration;
    private String model;
    private float threshold;
    private int windowSize;

    public /* synthetic */ SileroVadModelConfig(String str, float f, float f2, float f3, int i, float f4, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0.5f : f, (i2 & 4) != 0 ? 0.25f : f2, (i2 & 8) != 0 ? 0.25f : f3, (i2 & 16) != 0 ? 512 : i, (i2 & 32) != 0 ? 5.0f : f4);
    }

    public static /* synthetic */ SileroVadModelConfig copy$default(SileroVadModelConfig sileroVadModelConfig, String str, float f, float f2, float f3, int i, float f4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sileroVadModelConfig.model;
        }
        if ((i2 & 2) != 0) {
            f = sileroVadModelConfig.threshold;
        }
        if ((i2 & 4) != 0) {
            f2 = sileroVadModelConfig.minSilenceDuration;
        }
        if ((i2 & 8) != 0) {
            f3 = sileroVadModelConfig.minSpeechDuration;
        }
        if ((i2 & 16) != 0) {
            i = sileroVadModelConfig.windowSize;
        }
        if ((i2 & 32) != 0) {
            f4 = sileroVadModelConfig.maxSpeechDuration;
        }
        int i3 = i;
        float f5 = f4;
        return sileroVadModelConfig.copy(str, f, f2, f3, i3, f5);
    }

    public final String component1() {
        return this.model;
    }

    public final float component2() {
        return this.threshold;
    }

    public final float component3() {
        return this.minSilenceDuration;
    }

    public final float component4() {
        return this.minSpeechDuration;
    }

    public final int component5() {
        return this.windowSize;
    }

    public final float component6() {
        return this.maxSpeechDuration;
    }

    public final SileroVadModelConfig copy(String str, float f, float f2, float f3, int i, float f4) {
        str.getClass();
        return new SileroVadModelConfig(str, f, f2, f3, i, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SileroVadModelConfig)) {
            return false;
        }
        SileroVadModelConfig sileroVadModelConfig = (SileroVadModelConfig) obj;
        return nc2.a(this.model, sileroVadModelConfig.model) && Float.compare(this.threshold, sileroVadModelConfig.threshold) == 0 && Float.compare(this.minSilenceDuration, sileroVadModelConfig.minSilenceDuration) == 0 && Float.compare(this.minSpeechDuration, sileroVadModelConfig.minSpeechDuration) == 0 && this.windowSize == sileroVadModelConfig.windowSize && Float.compare(this.maxSpeechDuration, sileroVadModelConfig.maxSpeechDuration) == 0;
    }

    public final float getMaxSpeechDuration() {
        return this.maxSpeechDuration;
    }

    public final float getMinSilenceDuration() {
        return this.minSilenceDuration;
    }

    public final float getMinSpeechDuration() {
        return this.minSpeechDuration;
    }

    public final String getModel() {
        return this.model;
    }

    public final float getThreshold() {
        return this.threshold;
    }

    public final int getWindowSize() {
        return this.windowSize;
    }

    public int hashCode() {
        return (((((((((this.model.hashCode() * 31) + Float.hashCode(this.threshold)) * 31) + Float.hashCode(this.minSilenceDuration)) * 31) + Float.hashCode(this.minSpeechDuration)) * 31) + Integer.hashCode(this.windowSize)) * 31) + Float.hashCode(this.maxSpeechDuration);
    }

    public final void setMaxSpeechDuration(float f) {
        this.maxSpeechDuration = f;
    }

    public final void setMinSilenceDuration(float f) {
        this.minSilenceDuration = f;
    }

    public final void setMinSpeechDuration(float f) {
        this.minSpeechDuration = f;
    }

    public final void setModel(String str) {
        str.getClass();
        this.model = str;
    }

    public final void setThreshold(float f) {
        this.threshold = f;
    }

    public final void setWindowSize(int i) {
        this.windowSize = i;
    }

    public String toString() {
        return "SileroVadModelConfig(model=" + this.model + ", threshold=" + this.threshold + ", minSilenceDuration=" + this.minSilenceDuration + ", minSpeechDuration=" + this.minSpeechDuration + ", windowSize=" + this.windowSize + ", maxSpeechDuration=" + this.maxSpeechDuration + ')';
    }

    public SileroVadModelConfig(String str, float f, float f2, float f3, int i, float f4) {
        str.getClass();
        this.model = str;
        this.threshold = f;
        this.minSilenceDuration = f2;
        this.minSpeechDuration = f3;
        this.windowSize = i;
        this.maxSpeechDuration = f4;
    }

    public SileroVadModelConfig() {
        this(null, 0.0f, 0.0f, 0.0f, 0, 0.0f, 63, null);
    }
}
