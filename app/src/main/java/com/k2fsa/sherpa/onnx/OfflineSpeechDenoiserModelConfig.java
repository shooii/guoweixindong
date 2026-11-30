package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineSpeechDenoiserModelConfig {
    private boolean debug;
    private OfflineSpeechDenoiserDpdfNetModelConfig dpdfnet;
    private OfflineSpeechDenoiserGtcrnModelConfig gtcrn;
    private int numThreads;
    private String provider;

    public /* synthetic */ OfflineSpeechDenoiserModelConfig(OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig, OfflineSpeechDenoiserDpdfNetModelConfig offlineSpeechDenoiserDpdfNetModelConfig, int i, boolean z, String str, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new OfflineSpeechDenoiserGtcrnModelConfig(null, 1, null) : offlineSpeechDenoiserGtcrnModelConfig, (i2 & 2) != 0 ? new OfflineSpeechDenoiserDpdfNetModelConfig(null, 1, null) : offlineSpeechDenoiserDpdfNetModelConfig, (i2 & 4) != 0 ? 1 : i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? bv.w : str);
    }

    public static /* synthetic */ OfflineSpeechDenoiserModelConfig copy$default(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig, OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig, OfflineSpeechDenoiserDpdfNetModelConfig offlineSpeechDenoiserDpdfNetModelConfig, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineSpeechDenoiserGtcrnModelConfig = offlineSpeechDenoiserModelConfig.gtcrn;
        }
        if ((i2 & 2) != 0) {
            offlineSpeechDenoiserDpdfNetModelConfig = offlineSpeechDenoiserModelConfig.dpdfnet;
        }
        if ((i2 & 4) != 0) {
            i = offlineSpeechDenoiserModelConfig.numThreads;
        }
        if ((i2 & 8) != 0) {
            z = offlineSpeechDenoiserModelConfig.debug;
        }
        if ((i2 & 16) != 0) {
            str = offlineSpeechDenoiserModelConfig.provider;
        }
        String str2 = str;
        int i3 = i;
        return offlineSpeechDenoiserModelConfig.copy(offlineSpeechDenoiserGtcrnModelConfig, offlineSpeechDenoiserDpdfNetModelConfig, i3, z, str2);
    }

    public final OfflineSpeechDenoiserGtcrnModelConfig component1() {
        return this.gtcrn;
    }

    public final OfflineSpeechDenoiserDpdfNetModelConfig component2() {
        return this.dpdfnet;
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

    public final OfflineSpeechDenoiserModelConfig copy(OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig, OfflineSpeechDenoiserDpdfNetModelConfig offlineSpeechDenoiserDpdfNetModelConfig, int i, boolean z, String str) {
        offlineSpeechDenoiserGtcrnModelConfig.getClass();
        offlineSpeechDenoiserDpdfNetModelConfig.getClass();
        str.getClass();
        return new OfflineSpeechDenoiserModelConfig(offlineSpeechDenoiserGtcrnModelConfig, offlineSpeechDenoiserDpdfNetModelConfig, i, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSpeechDenoiserModelConfig)) {
            return false;
        }
        OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig = (OfflineSpeechDenoiserModelConfig) obj;
        return nc2.a(this.gtcrn, offlineSpeechDenoiserModelConfig.gtcrn) && nc2.a(this.dpdfnet, offlineSpeechDenoiserModelConfig.dpdfnet) && this.numThreads == offlineSpeechDenoiserModelConfig.numThreads && this.debug == offlineSpeechDenoiserModelConfig.debug && nc2.a(this.provider, offlineSpeechDenoiserModelConfig.provider);
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final OfflineSpeechDenoiserDpdfNetModelConfig getDpdfnet() {
        return this.dpdfnet;
    }

    public final OfflineSpeechDenoiserGtcrnModelConfig getGtcrn() {
        return this.gtcrn;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final String getProvider() {
        return this.provider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.gtcrn.hashCode() * 31) + this.dpdfnet.hashCode()) * 31) + Integer.hashCode(this.numThreads)) * 31;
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

    public final void setDpdfnet(OfflineSpeechDenoiserDpdfNetModelConfig offlineSpeechDenoiserDpdfNetModelConfig) {
        offlineSpeechDenoiserDpdfNetModelConfig.getClass();
        this.dpdfnet = offlineSpeechDenoiserDpdfNetModelConfig;
    }

    public final void setGtcrn(OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig) {
        offlineSpeechDenoiserGtcrnModelConfig.getClass();
        this.gtcrn = offlineSpeechDenoiserGtcrnModelConfig;
    }

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setProvider(String str) {
        str.getClass();
        this.provider = str;
    }

    public String toString() {
        return "OfflineSpeechDenoiserModelConfig(gtcrn=" + this.gtcrn + ", dpdfnet=" + this.dpdfnet + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public OfflineSpeechDenoiserModelConfig(OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig, OfflineSpeechDenoiserDpdfNetModelConfig offlineSpeechDenoiserDpdfNetModelConfig, int i, boolean z, String str) {
        offlineSpeechDenoiserGtcrnModelConfig.getClass();
        offlineSpeechDenoiserDpdfNetModelConfig.getClass();
        str.getClass();
        this.gtcrn = offlineSpeechDenoiserGtcrnModelConfig;
        this.dpdfnet = offlineSpeechDenoiserDpdfNetModelConfig;
        this.numThreads = i;
        this.debug = z;
        this.provider = str;
    }

    public OfflineSpeechDenoiserModelConfig() {
        this(null, null, 0, false, null, 31, null);
    }
}
