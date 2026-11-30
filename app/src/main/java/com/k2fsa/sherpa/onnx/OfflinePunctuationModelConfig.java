package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflinePunctuationModelConfig {
    private String ctTransformer;
    private boolean debug;
    private int numThreads;
    private String provider;

    public /* synthetic */ OfflinePunctuationModelConfig(String str, int i, boolean z, String str2, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? bv.w : str2);
    }

    public static /* synthetic */ OfflinePunctuationModelConfig copy$default(OfflinePunctuationModelConfig offlinePunctuationModelConfig, String str, int i, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offlinePunctuationModelConfig.ctTransformer;
        }
        if ((i2 & 2) != 0) {
            i = offlinePunctuationModelConfig.numThreads;
        }
        if ((i2 & 4) != 0) {
            z = offlinePunctuationModelConfig.debug;
        }
        if ((i2 & 8) != 0) {
            str2 = offlinePunctuationModelConfig.provider;
        }
        return offlinePunctuationModelConfig.copy(str, i, z, str2);
    }

    public final String component1() {
        return this.ctTransformer;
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

    public final OfflinePunctuationModelConfig copy(String str, int i, boolean z, String str2) {
        str.getClass();
        str2.getClass();
        return new OfflinePunctuationModelConfig(str, i, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflinePunctuationModelConfig)) {
            return false;
        }
        OfflinePunctuationModelConfig offlinePunctuationModelConfig = (OfflinePunctuationModelConfig) obj;
        return nc2.a(this.ctTransformer, offlinePunctuationModelConfig.ctTransformer) && this.numThreads == offlinePunctuationModelConfig.numThreads && this.debug == offlinePunctuationModelConfig.debug && nc2.a(this.provider, offlinePunctuationModelConfig.provider);
    }

    public final String getCtTransformer() {
        return this.ctTransformer;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((this.ctTransformer.hashCode() * 31) + Integer.hashCode(this.numThreads)) * 31;
        boolean z = this.debug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.provider.hashCode();
    }

    public final void setCtTransformer(String str) {
        str.getClass();
        this.ctTransformer = str;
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
        return "OfflinePunctuationModelConfig(ctTransformer=" + this.ctTransformer + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public OfflinePunctuationModelConfig(String str, int i, boolean z, String str2) {
        str.getClass();
        str2.getClass();
        this.ctTransformer = str;
        this.numThreads = i;
        this.debug = z;
        this.provider = str2;
    }

    public OfflinePunctuationModelConfig() {
        this(null, 0, false, null, 15, null);
    }
}
