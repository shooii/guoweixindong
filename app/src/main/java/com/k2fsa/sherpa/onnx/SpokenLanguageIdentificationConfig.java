package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpokenLanguageIdentificationConfig {
    private boolean debug;
    private int numThreads;
    private String provider;
    private SpokenLanguageIdentificationWhisperConfig whisper;

    public /* synthetic */ SpokenLanguageIdentificationConfig(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, int i, boolean z, String str, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new SpokenLanguageIdentificationWhisperConfig(null, null, 0, 7, null) : spokenLanguageIdentificationWhisperConfig, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? bv.w : str);
    }

    public static /* synthetic */ SpokenLanguageIdentificationConfig copy$default(SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig, SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            spokenLanguageIdentificationWhisperConfig = spokenLanguageIdentificationConfig.whisper;
        }
        if ((i2 & 2) != 0) {
            i = spokenLanguageIdentificationConfig.numThreads;
        }
        if ((i2 & 4) != 0) {
            z = spokenLanguageIdentificationConfig.debug;
        }
        if ((i2 & 8) != 0) {
            str = spokenLanguageIdentificationConfig.provider;
        }
        return spokenLanguageIdentificationConfig.copy(spokenLanguageIdentificationWhisperConfig, i, z, str);
    }

    public final SpokenLanguageIdentificationWhisperConfig component1() {
        return this.whisper;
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

    public final SpokenLanguageIdentificationConfig copy(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, int i, boolean z, String str) {
        spokenLanguageIdentificationWhisperConfig.getClass();
        str.getClass();
        return new SpokenLanguageIdentificationConfig(spokenLanguageIdentificationWhisperConfig, i, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpokenLanguageIdentificationConfig)) {
            return false;
        }
        SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig = (SpokenLanguageIdentificationConfig) obj;
        return nc2.a(this.whisper, spokenLanguageIdentificationConfig.whisper) && this.numThreads == spokenLanguageIdentificationConfig.numThreads && this.debug == spokenLanguageIdentificationConfig.debug && nc2.a(this.provider, spokenLanguageIdentificationConfig.provider);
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

    public final SpokenLanguageIdentificationWhisperConfig getWhisper() {
        return this.whisper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((this.whisper.hashCode() * 31) + Integer.hashCode(this.numThreads)) * 31;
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

    public final void setWhisper(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig) {
        spokenLanguageIdentificationWhisperConfig.getClass();
        this.whisper = spokenLanguageIdentificationWhisperConfig;
    }

    public String toString() {
        return "SpokenLanguageIdentificationConfig(whisper=" + this.whisper + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public SpokenLanguageIdentificationConfig(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, int i, boolean z, String str) {
        spokenLanguageIdentificationWhisperConfig.getClass();
        str.getClass();
        this.whisper = spokenLanguageIdentificationWhisperConfig;
        this.numThreads = i;
        this.debug = z;
        this.provider = str;
    }

    public SpokenLanguageIdentificationConfig() {
        this(null, 0, false, null, 15, null);
    }
}
