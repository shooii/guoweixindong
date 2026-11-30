package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineCohereTranscribeModelConfig {
    private String decoder;
    private String encoder;
    private String language;
    private boolean useItn;
    private boolean usePunct;

    public /* synthetic */ OfflineCohereTranscribeModelConfig(String str, String str2, String str3, boolean z, boolean z2, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? true : z, (i & 16) != 0 ? true : z2);
    }

    public static /* synthetic */ OfflineCohereTranscribeModelConfig copy$default(OfflineCohereTranscribeModelConfig offlineCohereTranscribeModelConfig, String str, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineCohereTranscribeModelConfig.encoder;
        }
        if ((i & 2) != 0) {
            str2 = offlineCohereTranscribeModelConfig.decoder;
        }
        if ((i & 4) != 0) {
            str3 = offlineCohereTranscribeModelConfig.language;
        }
        if ((i & 8) != 0) {
            z = offlineCohereTranscribeModelConfig.usePunct;
        }
        if ((i & 16) != 0) {
            z2 = offlineCohereTranscribeModelConfig.useItn;
        }
        boolean z3 = z2;
        String str4 = str3;
        return offlineCohereTranscribeModelConfig.copy(str, str2, str4, z, z3);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final String component3() {
        return this.language;
    }

    public final boolean component4() {
        return this.usePunct;
    }

    public final boolean component5() {
        return this.useItn;
    }

    public final OfflineCohereTranscribeModelConfig copy(String str, String str2, String str3, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new OfflineCohereTranscribeModelConfig(str, str2, str3, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineCohereTranscribeModelConfig)) {
            return false;
        }
        OfflineCohereTranscribeModelConfig offlineCohereTranscribeModelConfig = (OfflineCohereTranscribeModelConfig) obj;
        return nc2.a(this.encoder, offlineCohereTranscribeModelConfig.encoder) && nc2.a(this.decoder, offlineCohereTranscribeModelConfig.decoder) && nc2.a(this.language, offlineCohereTranscribeModelConfig.language) && this.usePunct == offlineCohereTranscribeModelConfig.usePunct && this.useItn == offlineCohereTranscribeModelConfig.useItn;
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final boolean getUseItn() {
        return this.useItn;
    }

    public final boolean getUsePunct() {
        return this.usePunct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + this.language.hashCode()) * 31;
        boolean z = this.usePunct;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.useItn;
        return i + (z2 ? 1 : z2);
    }

    public final void setDecoder(String str) {
        str.getClass();
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        str.getClass();
        this.encoder = str;
    }

    public final void setLanguage(String str) {
        str.getClass();
        this.language = str;
    }

    public final void setUseItn(boolean z) {
        this.useItn = z;
    }

    public final void setUsePunct(boolean z) {
        this.usePunct = z;
    }

    public String toString() {
        return "OfflineCohereTranscribeModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", language=" + this.language + ", usePunct=" + this.usePunct + ", useItn=" + this.useItn + ')';
    }

    public OfflineCohereTranscribeModelConfig(String str, String str2, String str3, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.encoder = str;
        this.decoder = str2;
        this.language = str3;
        this.usePunct = z;
        this.useItn = z2;
    }

    public OfflineCohereTranscribeModelConfig() {
        this(null, null, null, false, false, 31, null);
    }
}
