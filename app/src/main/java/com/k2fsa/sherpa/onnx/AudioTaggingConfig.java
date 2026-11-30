package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AudioTaggingConfig {
    private String labels;
    private AudioTaggingModelConfig model;
    private int topK;

    public /* synthetic */ AudioTaggingConfig(AudioTaggingModelConfig audioTaggingModelConfig, String str, int i, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new AudioTaggingModelConfig(null, null, 0, false, null, 31, null) : audioTaggingModelConfig, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 5 : i);
    }

    public static /* synthetic */ AudioTaggingConfig copy$default(AudioTaggingConfig audioTaggingConfig, AudioTaggingModelConfig audioTaggingModelConfig, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            audioTaggingModelConfig = audioTaggingConfig.model;
        }
        if ((i2 & 2) != 0) {
            str = audioTaggingConfig.labels;
        }
        if ((i2 & 4) != 0) {
            i = audioTaggingConfig.topK;
        }
        return audioTaggingConfig.copy(audioTaggingModelConfig, str, i);
    }

    public final AudioTaggingModelConfig component1() {
        return this.model;
    }

    public final String component2() {
        return this.labels;
    }

    public final int component3() {
        return this.topK;
    }

    public final AudioTaggingConfig copy(AudioTaggingModelConfig audioTaggingModelConfig, String str, int i) {
        audioTaggingModelConfig.getClass();
        str.getClass();
        return new AudioTaggingConfig(audioTaggingModelConfig, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioTaggingConfig)) {
            return false;
        }
        AudioTaggingConfig audioTaggingConfig = (AudioTaggingConfig) obj;
        return nc2.a(this.model, audioTaggingConfig.model) && nc2.a(this.labels, audioTaggingConfig.labels) && this.topK == audioTaggingConfig.topK;
    }

    public final String getLabels() {
        return this.labels;
    }

    public final AudioTaggingModelConfig getModel() {
        return this.model;
    }

    public final int getTopK() {
        return this.topK;
    }

    public int hashCode() {
        return (((this.model.hashCode() * 31) + this.labels.hashCode()) * 31) + Integer.hashCode(this.topK);
    }

    public final void setLabels(String str) {
        str.getClass();
        this.labels = str;
    }

    public final void setModel(AudioTaggingModelConfig audioTaggingModelConfig) {
        audioTaggingModelConfig.getClass();
        this.model = audioTaggingModelConfig;
    }

    public final void setTopK(int i) {
        this.topK = i;
    }

    public String toString() {
        return "AudioTaggingConfig(model=" + this.model + ", labels=" + this.labels + ", topK=" + this.topK + ')';
    }

    public AudioTaggingConfig(AudioTaggingModelConfig audioTaggingModelConfig, String str, int i) {
        audioTaggingModelConfig.getClass();
        str.getClass();
        this.model = audioTaggingModelConfig;
        this.labels = str;
        this.topK = i;
    }

    public AudioTaggingConfig() {
        this(null, null, 0, 7, null);
    }
}
