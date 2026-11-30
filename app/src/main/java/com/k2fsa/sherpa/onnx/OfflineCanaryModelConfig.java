package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineCanaryModelConfig {
    private String decoder;
    private String encoder;
    private String srcLang;
    private String tgtLang;
    private boolean usePnc;

    public /* synthetic */ OfflineCanaryModelConfig(String str, String str2, String str3, String str4, boolean z, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "en" : str3, (i & 8) != 0 ? "en" : str4, (i & 16) != 0 ? true : z);
    }

    public static /* synthetic */ OfflineCanaryModelConfig copy$default(OfflineCanaryModelConfig offlineCanaryModelConfig, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineCanaryModelConfig.encoder;
        }
        if ((i & 2) != 0) {
            str2 = offlineCanaryModelConfig.decoder;
        }
        if ((i & 4) != 0) {
            str3 = offlineCanaryModelConfig.srcLang;
        }
        if ((i & 8) != 0) {
            str4 = offlineCanaryModelConfig.tgtLang;
        }
        if ((i & 16) != 0) {
            z = offlineCanaryModelConfig.usePnc;
        }
        boolean z2 = z;
        String str5 = str3;
        return offlineCanaryModelConfig.copy(str, str2, str5, str4, z2);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final String component3() {
        return this.srcLang;
    }

    public final String component4() {
        return this.tgtLang;
    }

    public final boolean component5() {
        return this.usePnc;
    }

    public final OfflineCanaryModelConfig copy(String str, String str2, String str3, String str4, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new OfflineCanaryModelConfig(str, str2, str3, str4, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineCanaryModelConfig)) {
            return false;
        }
        OfflineCanaryModelConfig offlineCanaryModelConfig = (OfflineCanaryModelConfig) obj;
        return nc2.a(this.encoder, offlineCanaryModelConfig.encoder) && nc2.a(this.decoder, offlineCanaryModelConfig.decoder) && nc2.a(this.srcLang, offlineCanaryModelConfig.srcLang) && nc2.a(this.tgtLang, offlineCanaryModelConfig.tgtLang) && this.usePnc == offlineCanaryModelConfig.usePnc;
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getSrcLang() {
        return this.srcLang;
    }

    public final String getTgtLang() {
        return this.tgtLang;
    }

    public final boolean getUsePnc() {
        return this.usePnc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((((((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + this.srcLang.hashCode()) * 31) + this.tgtLang.hashCode()) * 31;
        boolean z = this.usePnc;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public final void setDecoder(String str) {
        str.getClass();
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        str.getClass();
        this.encoder = str;
    }

    public final void setSrcLang(String str) {
        str.getClass();
        this.srcLang = str;
    }

    public final void setTgtLang(String str) {
        str.getClass();
        this.tgtLang = str;
    }

    public final void setUsePnc(boolean z) {
        this.usePnc = z;
    }

    public String toString() {
        return "OfflineCanaryModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", srcLang=" + this.srcLang + ", tgtLang=" + this.tgtLang + ", usePnc=" + this.usePnc + ')';
    }

    public OfflineCanaryModelConfig(String str, String str2, String str3, String str4, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.encoder = str;
        this.decoder = str2;
        this.srcLang = str3;
        this.tgtLang = str4;
        this.usePnc = z;
    }

    public OfflineCanaryModelConfig() {
        this(null, null, null, null, false, 31, null);
    }
}
