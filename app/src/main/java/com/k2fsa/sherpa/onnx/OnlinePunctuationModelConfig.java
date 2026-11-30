package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlinePunctuationModelConfig {
    private String bpeVocab;
    private String cnnBilstm;
    private boolean debug;
    private int numThreads;
    private String provider;

    public /* synthetic */ OnlinePunctuationModelConfig(String str, String str2, int i, boolean z, String str3, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 1 : i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? bv.w : str3);
    }

    public static /* synthetic */ OnlinePunctuationModelConfig copy$default(OnlinePunctuationModelConfig onlinePunctuationModelConfig, String str, String str2, int i, boolean z, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onlinePunctuationModelConfig.cnnBilstm;
        }
        if ((i2 & 2) != 0) {
            str2 = onlinePunctuationModelConfig.bpeVocab;
        }
        if ((i2 & 4) != 0) {
            i = onlinePunctuationModelConfig.numThreads;
        }
        if ((i2 & 8) != 0) {
            z = onlinePunctuationModelConfig.debug;
        }
        if ((i2 & 16) != 0) {
            str3 = onlinePunctuationModelConfig.provider;
        }
        String str4 = str3;
        int i3 = i;
        return onlinePunctuationModelConfig.copy(str, str2, i3, z, str4);
    }

    public final String component1() {
        return this.cnnBilstm;
    }

    public final String component2() {
        return this.bpeVocab;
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

    public final OnlinePunctuationModelConfig copy(String str, String str2, int i, boolean z, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new OnlinePunctuationModelConfig(str, str2, i, z, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlinePunctuationModelConfig)) {
            return false;
        }
        OnlinePunctuationModelConfig onlinePunctuationModelConfig = (OnlinePunctuationModelConfig) obj;
        return nc2.a(this.cnnBilstm, onlinePunctuationModelConfig.cnnBilstm) && nc2.a(this.bpeVocab, onlinePunctuationModelConfig.bpeVocab) && this.numThreads == onlinePunctuationModelConfig.numThreads && this.debug == onlinePunctuationModelConfig.debug && nc2.a(this.provider, onlinePunctuationModelConfig.provider);
    }

    public final String getBpeVocab() {
        return this.bpeVocab;
    }

    public final String getCnnBilstm() {
        return this.cnnBilstm;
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
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.cnnBilstm.hashCode() * 31) + this.bpeVocab.hashCode()) * 31) + Integer.hashCode(this.numThreads)) * 31;
        boolean z = this.debug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.provider.hashCode();
    }

    public final void setBpeVocab(String str) {
        str.getClass();
        this.bpeVocab = str;
    }

    public final void setCnnBilstm(String str) {
        str.getClass();
        this.cnnBilstm = str;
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
        return "OnlinePunctuationModelConfig(cnnBilstm=" + this.cnnBilstm + ", bpeVocab=" + this.bpeVocab + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public OnlinePunctuationModelConfig(String str, String str2, int i, boolean z, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.cnnBilstm = str;
        this.bpeVocab = str2;
        this.numThreads = i;
        this.debug = z;
        this.provider = str3;
    }

    public OnlinePunctuationModelConfig() {
        this(null, null, 0, false, null, 31, null);
    }
}
