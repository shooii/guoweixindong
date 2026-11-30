package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineSpeakerDiarizationConfig {
    private FastClusteringConfig clustering;
    private SpeakerEmbeddingExtractorConfig embedding;
    private float minDurationOff;
    private float minDurationOn;
    private OfflineSpeakerSegmentationModelConfig segmentation;

    public /* synthetic */ OfflineSpeakerDiarizationConfig(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, FastClusteringConfig fastClusteringConfig, float f, float f2, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? new OfflineSpeakerSegmentationModelConfig(null, 0, false, null, 15, null) : offlineSpeakerSegmentationModelConfig, (i & 2) != 0 ? new SpeakerEmbeddingExtractorConfig(null, 0, false, null, 15, null) : speakerEmbeddingExtractorConfig, (i & 4) != 0 ? new FastClusteringConfig(0, 0.0f, 3, null) : fastClusteringConfig, (i & 8) != 0 ? 0.2f : f, (i & 16) != 0 ? 0.5f : f2);
    }

    public static /* synthetic */ OfflineSpeakerDiarizationConfig copy$default(OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig, OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, FastClusteringConfig fastClusteringConfig, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            offlineSpeakerSegmentationModelConfig = offlineSpeakerDiarizationConfig.segmentation;
        }
        if ((i & 2) != 0) {
            speakerEmbeddingExtractorConfig = offlineSpeakerDiarizationConfig.embedding;
        }
        if ((i & 4) != 0) {
            fastClusteringConfig = offlineSpeakerDiarizationConfig.clustering;
        }
        if ((i & 8) != 0) {
            f = offlineSpeakerDiarizationConfig.minDurationOn;
        }
        if ((i & 16) != 0) {
            f2 = offlineSpeakerDiarizationConfig.minDurationOff;
        }
        float f3 = f2;
        FastClusteringConfig fastClusteringConfig2 = fastClusteringConfig;
        return offlineSpeakerDiarizationConfig.copy(offlineSpeakerSegmentationModelConfig, speakerEmbeddingExtractorConfig, fastClusteringConfig2, f, f3);
    }

    public final OfflineSpeakerSegmentationModelConfig component1() {
        return this.segmentation;
    }

    public final SpeakerEmbeddingExtractorConfig component2() {
        return this.embedding;
    }

    public final FastClusteringConfig component3() {
        return this.clustering;
    }

    public final float component4() {
        return this.minDurationOn;
    }

    public final float component5() {
        return this.minDurationOff;
    }

    public final OfflineSpeakerDiarizationConfig copy(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, FastClusteringConfig fastClusteringConfig, float f, float f2) {
        offlineSpeakerSegmentationModelConfig.getClass();
        speakerEmbeddingExtractorConfig.getClass();
        fastClusteringConfig.getClass();
        return new OfflineSpeakerDiarizationConfig(offlineSpeakerSegmentationModelConfig, speakerEmbeddingExtractorConfig, fastClusteringConfig, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSpeakerDiarizationConfig)) {
            return false;
        }
        OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig = (OfflineSpeakerDiarizationConfig) obj;
        return nc2.a(this.segmentation, offlineSpeakerDiarizationConfig.segmentation) && nc2.a(this.embedding, offlineSpeakerDiarizationConfig.embedding) && nc2.a(this.clustering, offlineSpeakerDiarizationConfig.clustering) && Float.compare(this.minDurationOn, offlineSpeakerDiarizationConfig.minDurationOn) == 0 && Float.compare(this.minDurationOff, offlineSpeakerDiarizationConfig.minDurationOff) == 0;
    }

    public final FastClusteringConfig getClustering() {
        return this.clustering;
    }

    public final SpeakerEmbeddingExtractorConfig getEmbedding() {
        return this.embedding;
    }

    public final float getMinDurationOff() {
        return this.minDurationOff;
    }

    public final float getMinDurationOn() {
        return this.minDurationOn;
    }

    public final OfflineSpeakerSegmentationModelConfig getSegmentation() {
        return this.segmentation;
    }

    public int hashCode() {
        return (((((((this.segmentation.hashCode() * 31) + this.embedding.hashCode()) * 31) + this.clustering.hashCode()) * 31) + Float.hashCode(this.minDurationOn)) * 31) + Float.hashCode(this.minDurationOff);
    }

    public final void setClustering(FastClusteringConfig fastClusteringConfig) {
        fastClusteringConfig.getClass();
        this.clustering = fastClusteringConfig;
    }

    public final void setEmbedding(SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig) {
        speakerEmbeddingExtractorConfig.getClass();
        this.embedding = speakerEmbeddingExtractorConfig;
    }

    public final void setMinDurationOff(float f) {
        this.minDurationOff = f;
    }

    public final void setMinDurationOn(float f) {
        this.minDurationOn = f;
    }

    public final void setSegmentation(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig) {
        offlineSpeakerSegmentationModelConfig.getClass();
        this.segmentation = offlineSpeakerSegmentationModelConfig;
    }

    public String toString() {
        return "OfflineSpeakerDiarizationConfig(segmentation=" + this.segmentation + ", embedding=" + this.embedding + ", clustering=" + this.clustering + ", minDurationOn=" + this.minDurationOn + ", minDurationOff=" + this.minDurationOff + ')';
    }

    public OfflineSpeakerDiarizationConfig(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, FastClusteringConfig fastClusteringConfig, float f, float f2) {
        offlineSpeakerSegmentationModelConfig.getClass();
        speakerEmbeddingExtractorConfig.getClass();
        fastClusteringConfig.getClass();
        this.segmentation = offlineSpeakerSegmentationModelConfig;
        this.embedding = speakerEmbeddingExtractorConfig;
        this.clustering = fastClusteringConfig;
        this.minDurationOn = f;
        this.minDurationOff = f2;
    }

    public OfflineSpeakerDiarizationConfig() {
        this(null, null, null, 0.0f, 0.0f, 31, null);
    }
}
