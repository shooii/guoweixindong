package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class VadModelConfig {
    private boolean debug;
    private int numThreads;
    private String provider;
    private int sampleRate;
    private SileroVadModelConfig sileroVadModelConfig;
    private TenVadModelConfig tenVadModelConfig;

    public /* synthetic */ VadModelConfig(SileroVadModelConfig sileroVadModelConfig, TenVadModelConfig tenVadModelConfig, int i, int i2, String str, boolean z, int i3, ts0 ts0Var) {
        this((i3 & 1) != 0 ? new SileroVadModelConfig(null, 0.0f, 0.0f, 0.0f, 0, 0.0f, 63, null) : sileroVadModelConfig, (i3 & 2) != 0 ? new TenVadModelConfig(null, 0.0f, 0.0f, 0.0f, 0, 0.0f, 63, null) : tenVadModelConfig, (i3 & 4) != 0 ? 16000 : i, (i3 & 8) != 0 ? 1 : i2, (i3 & 16) != 0 ? bv.w : str, (i3 & 32) != 0 ? false : z);
    }

    public static /* synthetic */ VadModelConfig copy$default(VadModelConfig vadModelConfig, SileroVadModelConfig sileroVadModelConfig, TenVadModelConfig tenVadModelConfig, int i, int i2, String str, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            sileroVadModelConfig = vadModelConfig.sileroVadModelConfig;
        }
        if ((i3 & 2) != 0) {
            tenVadModelConfig = vadModelConfig.tenVadModelConfig;
        }
        if ((i3 & 4) != 0) {
            i = vadModelConfig.sampleRate;
        }
        if ((i3 & 8) != 0) {
            i2 = vadModelConfig.numThreads;
        }
        if ((i3 & 16) != 0) {
            str = vadModelConfig.provider;
        }
        if ((i3 & 32) != 0) {
            z = vadModelConfig.debug;
        }
        String str2 = str;
        boolean z2 = z;
        return vadModelConfig.copy(sileroVadModelConfig, tenVadModelConfig, i, i2, str2, z2);
    }

    public final SileroVadModelConfig component1() {
        return this.sileroVadModelConfig;
    }

    public final TenVadModelConfig component2() {
        return this.tenVadModelConfig;
    }

    public final int component3() {
        return this.sampleRate;
    }

    public final int component4() {
        return this.numThreads;
    }

    public final String component5() {
        return this.provider;
    }

    public final boolean component6() {
        return this.debug;
    }

    public final VadModelConfig copy(SileroVadModelConfig sileroVadModelConfig, TenVadModelConfig tenVadModelConfig, int i, int i2, String str, boolean z) {
        sileroVadModelConfig.getClass();
        tenVadModelConfig.getClass();
        str.getClass();
        return new VadModelConfig(sileroVadModelConfig, tenVadModelConfig, i, i2, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VadModelConfig)) {
            return false;
        }
        VadModelConfig vadModelConfig = (VadModelConfig) obj;
        return nc2.a(this.sileroVadModelConfig, vadModelConfig.sileroVadModelConfig) && nc2.a(this.tenVadModelConfig, vadModelConfig.tenVadModelConfig) && this.sampleRate == vadModelConfig.sampleRate && this.numThreads == vadModelConfig.numThreads && nc2.a(this.provider, vadModelConfig.provider) && this.debug == vadModelConfig.debug;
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

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final SileroVadModelConfig getSileroVadModelConfig() {
        return this.sileroVadModelConfig;
    }

    public final TenVadModelConfig getTenVadModelConfig() {
        return this.tenVadModelConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((((((((this.sileroVadModelConfig.hashCode() * 31) + this.tenVadModelConfig.hashCode()) * 31) + Integer.hashCode(this.sampleRate)) * 31) + Integer.hashCode(this.numThreads)) * 31) + this.provider.hashCode()) * 31;
        boolean z = this.debug;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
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

    public final void setSampleRate(int i) {
        this.sampleRate = i;
    }

    public final void setSileroVadModelConfig(SileroVadModelConfig sileroVadModelConfig) {
        sileroVadModelConfig.getClass();
        this.sileroVadModelConfig = sileroVadModelConfig;
    }

    public final void setTenVadModelConfig(TenVadModelConfig tenVadModelConfig) {
        tenVadModelConfig.getClass();
        this.tenVadModelConfig = tenVadModelConfig;
    }

    public String toString() {
        return "VadModelConfig(sileroVadModelConfig=" + this.sileroVadModelConfig + ", tenVadModelConfig=" + this.tenVadModelConfig + ", sampleRate=" + this.sampleRate + ", numThreads=" + this.numThreads + ", provider=" + this.provider + ", debug=" + this.debug + ')';
    }

    public VadModelConfig(SileroVadModelConfig sileroVadModelConfig, TenVadModelConfig tenVadModelConfig, int i, int i2, String str, boolean z) {
        sileroVadModelConfig.getClass();
        tenVadModelConfig.getClass();
        str.getClass();
        this.sileroVadModelConfig = sileroVadModelConfig;
        this.tenVadModelConfig = tenVadModelConfig;
        this.sampleRate = i;
        this.numThreads = i2;
        this.provider = str;
        this.debug = z;
    }

    public VadModelConfig() {
        this(null, null, 0, 0, null, false, 63, null);
    }
}
