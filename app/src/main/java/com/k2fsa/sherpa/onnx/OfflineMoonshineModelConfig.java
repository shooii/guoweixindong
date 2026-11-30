package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineMoonshineModelConfig {
    private String cachedDecoder;
    private String encoder;
    private String mergedDecoder;
    private String preprocessor;
    private String uncachedDecoder;

    public /* synthetic */ OfflineMoonshineModelConfig(String str, String str2, String str3, String str4, String str5, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
    }

    public static /* synthetic */ OfflineMoonshineModelConfig copy$default(OfflineMoonshineModelConfig offlineMoonshineModelConfig, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineMoonshineModelConfig.preprocessor;
        }
        if ((i & 2) != 0) {
            str2 = offlineMoonshineModelConfig.encoder;
        }
        if ((i & 4) != 0) {
            str3 = offlineMoonshineModelConfig.uncachedDecoder;
        }
        if ((i & 8) != 0) {
            str4 = offlineMoonshineModelConfig.cachedDecoder;
        }
        if ((i & 16) != 0) {
            str5 = offlineMoonshineModelConfig.mergedDecoder;
        }
        String str6 = str5;
        String str7 = str3;
        return offlineMoonshineModelConfig.copy(str, str2, str7, str4, str6);
    }

    public final String component1() {
        return this.preprocessor;
    }

    public final String component2() {
        return this.encoder;
    }

    public final String component3() {
        return this.uncachedDecoder;
    }

    public final String component4() {
        return this.cachedDecoder;
    }

    public final String component5() {
        return this.mergedDecoder;
    }

    public final OfflineMoonshineModelConfig copy(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new OfflineMoonshineModelConfig(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineMoonshineModelConfig)) {
            return false;
        }
        OfflineMoonshineModelConfig offlineMoonshineModelConfig = (OfflineMoonshineModelConfig) obj;
        return nc2.a(this.preprocessor, offlineMoonshineModelConfig.preprocessor) && nc2.a(this.encoder, offlineMoonshineModelConfig.encoder) && nc2.a(this.uncachedDecoder, offlineMoonshineModelConfig.uncachedDecoder) && nc2.a(this.cachedDecoder, offlineMoonshineModelConfig.cachedDecoder) && nc2.a(this.mergedDecoder, offlineMoonshineModelConfig.mergedDecoder);
    }

    public final String getCachedDecoder() {
        return this.cachedDecoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getMergedDecoder() {
        return this.mergedDecoder;
    }

    public final String getPreprocessor() {
        return this.preprocessor;
    }

    public final String getUncachedDecoder() {
        return this.uncachedDecoder;
    }

    public int hashCode() {
        return (((((((this.preprocessor.hashCode() * 31) + this.encoder.hashCode()) * 31) + this.uncachedDecoder.hashCode()) * 31) + this.cachedDecoder.hashCode()) * 31) + this.mergedDecoder.hashCode();
    }

    public final void setCachedDecoder(String str) {
        str.getClass();
        this.cachedDecoder = str;
    }

    public final void setEncoder(String str) {
        str.getClass();
        this.encoder = str;
    }

    public final void setMergedDecoder(String str) {
        str.getClass();
        this.mergedDecoder = str;
    }

    public final void setPreprocessor(String str) {
        str.getClass();
        this.preprocessor = str;
    }

    public final void setUncachedDecoder(String str) {
        str.getClass();
        this.uncachedDecoder = str;
    }

    public String toString() {
        return "OfflineMoonshineModelConfig(preprocessor=" + this.preprocessor + ", encoder=" + this.encoder + ", uncachedDecoder=" + this.uncachedDecoder + ", cachedDecoder=" + this.cachedDecoder + ", mergedDecoder=" + this.mergedDecoder + ')';
    }

    public OfflineMoonshineModelConfig(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.preprocessor = str;
        this.encoder = str2;
        this.uncachedDecoder = str3;
        this.cachedDecoder = str4;
        this.mergedDecoder = str5;
    }

    public OfflineMoonshineModelConfig() {
        this(null, null, null, null, null, 31, null);
    }
}
