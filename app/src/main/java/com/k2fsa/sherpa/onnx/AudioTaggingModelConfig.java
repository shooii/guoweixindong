package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AudioTaggingModelConfig {
    private String ced;
    private boolean debug;
    private int numThreads;
    private String provider;
    private OfflineZipformerAudioTaggingModelConfig zipformer;

    public /* synthetic */ AudioTaggingModelConfig(OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig, String str, int i, boolean z, String str2, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new OfflineZipformerAudioTaggingModelConfig(null, 1, null) : offlineZipformerAudioTaggingModelConfig, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 1 : i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? bv.w : str2);
    }

    public static /* synthetic */ AudioTaggingModelConfig copy$default(AudioTaggingModelConfig audioTaggingModelConfig, OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig, String str, int i, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineZipformerAudioTaggingModelConfig = audioTaggingModelConfig.zipformer;
        }
        if ((i2 & 2) != 0) {
            str = audioTaggingModelConfig.ced;
        }
        if ((i2 & 4) != 0) {
            i = audioTaggingModelConfig.numThreads;
        }
        if ((i2 & 8) != 0) {
            z = audioTaggingModelConfig.debug;
        }
        if ((i2 & 16) != 0) {
            str2 = audioTaggingModelConfig.provider;
        }
        String str3 = str2;
        int i3 = i;
        return audioTaggingModelConfig.copy(offlineZipformerAudioTaggingModelConfig, str, i3, z, str3);
    }

    public final OfflineZipformerAudioTaggingModelConfig component1() {
        return this.zipformer;
    }

    public final String component2() {
        return this.ced;
    }

    public final int component3() {
        return this.numThreads;
    }

    public final boolean component4() {
        return this.debug;
    }

    public final String component5() {
        return this.provider;
    }

    public final AudioTaggingModelConfig copy(OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig, String str, int i, boolean z, String str2) {
        offlineZipformerAudioTaggingModelConfig.getClass();
        str.getClass();
        str2.getClass();
        return new AudioTaggingModelConfig(offlineZipformerAudioTaggingModelConfig, str, i, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioTaggingModelConfig)) {
            return false;
        }
        AudioTaggingModelConfig audioTaggingModelConfig = (AudioTaggingModelConfig) obj;
        return nc2.a(this.zipformer, audioTaggingModelConfig.zipformer) && nc2.a(this.ced, audioTaggingModelConfig.ced) && this.numThreads == audioTaggingModelConfig.numThreads && this.debug == audioTaggingModelConfig.debug && nc2.a(this.provider, audioTaggingModelConfig.provider);
    }

    public final String getCed() {
        return this.ced;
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

    public final OfflineZipformerAudioTaggingModelConfig getZipformer() {
        return this.zipformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.zipformer.hashCode() * 31) + this.ced.hashCode()) * 31) + Integer.hashCode(this.numThreads)) * 31;
        boolean z = this.debug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.provider.hashCode();
    }

    public final void setCed(String str) {
        str.getClass();
        this.ced = str;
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

    public final void setZipformer(OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig) {
        offlineZipformerAudioTaggingModelConfig.getClass();
        this.zipformer = offlineZipformerAudioTaggingModelConfig;
    }

    public String toString() {
        return "AudioTaggingModelConfig(zipformer=" + this.zipformer + ", ced=" + this.ced + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public AudioTaggingModelConfig(OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig, String str, int i, boolean z, String str2) {
        offlineZipformerAudioTaggingModelConfig.getClass();
        str.getClass();
        str2.getClass();
        this.zipformer = offlineZipformerAudioTaggingModelConfig;
        this.ced = str;
        this.numThreads = i;
        this.debug = z;
        this.provider = str2;
    }

    public AudioTaggingModelConfig() {
        this(null, null, 0, false, null, 31, null);
    }
}
