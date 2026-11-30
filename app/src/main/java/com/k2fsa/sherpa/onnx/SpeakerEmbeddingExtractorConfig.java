package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpeakerEmbeddingExtractorConfig {
    private boolean debug;
    private final String model;
    private int numThreads;
    private String provider;

    public /* synthetic */ SpeakerEmbeddingExtractorConfig(String str, int i, boolean z, String str2, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? bv.w : str2);
    }

    public static /* synthetic */ SpeakerEmbeddingExtractorConfig copy$default(SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, String str, int i, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = speakerEmbeddingExtractorConfig.model;
        }
        if ((i2 & 2) != 0) {
            i = speakerEmbeddingExtractorConfig.numThreads;
        }
        if ((i2 & 4) != 0) {
            z = speakerEmbeddingExtractorConfig.debug;
        }
        if ((i2 & 8) != 0) {
            str2 = speakerEmbeddingExtractorConfig.provider;
        }
        return speakerEmbeddingExtractorConfig.copy(str, i, z, str2);
    }

    public final String component1() {
        return this.model;
    }

    public final int component2() {
        return this.numThreads;
    }

    public final boolean component3() {
        return this.debug;
    }

    public final String component4() {
        return this.provider;
    }

    public final SpeakerEmbeddingExtractorConfig copy(String str, int i, boolean z, String str2) {
        str.getClass();
        str2.getClass();
        return new SpeakerEmbeddingExtractorConfig(str, i, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpeakerEmbeddingExtractorConfig)) {
            return false;
        }
        SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig = (SpeakerEmbeddingExtractorConfig) obj;
        return nc2.a(this.model, speakerEmbeddingExtractorConfig.model) && this.numThreads == speakerEmbeddingExtractorConfig.numThreads && this.debug == speakerEmbeddingExtractorConfig.debug && nc2.a(this.provider, speakerEmbeddingExtractorConfig.provider);
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final String getModel() {
        return this.model;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final String getProvider() {
        return this.provider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((this.model.hashCode() * 31) + Integer.hashCode(this.numThreads)) * 31;
        boolean z = this.debug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.provider.hashCode();
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setProvider(String str) {
        str.getClass();
        this.provider = str;
    }

    public String toString() {
        return "SpeakerEmbeddingExtractorConfig(model=" + this.model + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public SpeakerEmbeddingExtractorConfig(String str, int i, boolean z, String str2) {
        str.getClass();
        str2.getClass();
        this.model = str;
        this.numThreads = i;
        this.debug = z;
        this.provider = str2;
    }

    public SpeakerEmbeddingExtractorConfig() {
        this(null, 0, false, null, 15, null);
    }
}
