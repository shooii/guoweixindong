package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineSpeakerSegmentationModelConfig {
    private boolean debug;
    private int numThreads;
    private String provider;
    private OfflineSpeakerSegmentationPyannoteModelConfig pyannote;

    public /* synthetic */ OfflineSpeakerSegmentationModelConfig(OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig, int i, boolean z, String str, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new OfflineSpeakerSegmentationPyannoteModelConfig(null, 1, null) : offlineSpeakerSegmentationPyannoteModelConfig, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? bv.w : str);
    }

    public static /* synthetic */ OfflineSpeakerSegmentationModelConfig copy$default(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineSpeakerSegmentationPyannoteModelConfig = offlineSpeakerSegmentationModelConfig.pyannote;
        }
        if ((i2 & 2) != 0) {
            i = offlineSpeakerSegmentationModelConfig.numThreads;
        }
        if ((i2 & 4) != 0) {
            z = offlineSpeakerSegmentationModelConfig.debug;
        }
        if ((i2 & 8) != 0) {
            str = offlineSpeakerSegmentationModelConfig.provider;
        }
        return offlineSpeakerSegmentationModelConfig.copy(offlineSpeakerSegmentationPyannoteModelConfig, i, z, str);
    }

    public final OfflineSpeakerSegmentationPyannoteModelConfig component1() {
        return this.pyannote;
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

    public final OfflineSpeakerSegmentationModelConfig copy(OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig, int i, boolean z, String str) {
        offlineSpeakerSegmentationPyannoteModelConfig.getClass();
        str.getClass();
        return new OfflineSpeakerSegmentationModelConfig(offlineSpeakerSegmentationPyannoteModelConfig, i, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSpeakerSegmentationModelConfig)) {
            return false;
        }
        OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig = (OfflineSpeakerSegmentationModelConfig) obj;
        return nc2.a(this.pyannote, offlineSpeakerSegmentationModelConfig.pyannote) && this.numThreads == offlineSpeakerSegmentationModelConfig.numThreads && this.debug == offlineSpeakerSegmentationModelConfig.debug && nc2.a(this.provider, offlineSpeakerSegmentationModelConfig.provider);
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final OfflineSpeakerSegmentationPyannoteModelConfig getPyannote() {
        return this.pyannote;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((this.pyannote.hashCode() * 31) + Integer.hashCode(this.numThreads)) * 31;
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

    public final void setPyannote(OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig) {
        offlineSpeakerSegmentationPyannoteModelConfig.getClass();
        this.pyannote = offlineSpeakerSegmentationPyannoteModelConfig;
    }

    public String toString() {
        return "OfflineSpeakerSegmentationModelConfig(pyannote=" + this.pyannote + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public OfflineSpeakerSegmentationModelConfig(OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig, int i, boolean z, String str) {
        offlineSpeakerSegmentationPyannoteModelConfig.getClass();
        str.getClass();
        this.pyannote = offlineSpeakerSegmentationPyannoteModelConfig;
        this.numThreads = i;
        this.debug = z;
        this.provider = str;
    }

    public OfflineSpeakerSegmentationModelConfig() {
        this(null, 0, false, null, 15, null);
    }
}
