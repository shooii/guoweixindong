package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineQwen3AsrModelConfig {
    private String convFrontend;
    private String decoder;
    private String encoder;
    private String hotwords;
    private int maxNewTokens;
    private int maxTotalLen;
    private int seed;
    private float temperature;
    private String tokenizer;
    private float topP;

    public /* synthetic */ OfflineQwen3AsrModelConfig(String str, String str2, String str3, String str4, int i, int i2, float f, float f2, int i3, String str5, int i4, ts0 ts0Var) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? "" : str4, (i4 & 16) != 0 ? 512 : i, (i4 & 32) != 0 ? bc.d : i2, (i4 & 64) != 0 ? 1.0E-6f : f, (i4 & bc.d) != 0 ? 0.8f : f2, (i4 & bc.e) != 0 ? 42 : i3, (i4 & 512) != 0 ? "" : str5);
    }

    public static /* synthetic */ OfflineQwen3AsrModelConfig copy$default(OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig, String str, String str2, String str3, String str4, int i, int i2, float f, float f2, int i3, String str5, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = offlineQwen3AsrModelConfig.convFrontend;
        }
        if ((i4 & 2) != 0) {
            str2 = offlineQwen3AsrModelConfig.encoder;
        }
        if ((i4 & 4) != 0) {
            str3 = offlineQwen3AsrModelConfig.decoder;
        }
        if ((i4 & 8) != 0) {
            str4 = offlineQwen3AsrModelConfig.tokenizer;
        }
        if ((i4 & 16) != 0) {
            i = offlineQwen3AsrModelConfig.maxTotalLen;
        }
        if ((i4 & 32) != 0) {
            i2 = offlineQwen3AsrModelConfig.maxNewTokens;
        }
        if ((i4 & 64) != 0) {
            f = offlineQwen3AsrModelConfig.temperature;
        }
        if ((i4 & bc.d) != 0) {
            f2 = offlineQwen3AsrModelConfig.topP;
        }
        if ((i4 & bc.e) != 0) {
            i3 = offlineQwen3AsrModelConfig.seed;
        }
        if ((i4 & 512) != 0) {
            str5 = offlineQwen3AsrModelConfig.hotwords;
        }
        int i5 = i3;
        String str6 = str5;
        float f3 = f;
        float f4 = f2;
        int i6 = i;
        int i7 = i2;
        return offlineQwen3AsrModelConfig.copy(str, str2, str3, str4, i6, i7, f3, f4, i5, str6);
    }

    public final String component1() {
        return this.convFrontend;
    }

    public final String component10() {
        return this.hotwords;
    }

    public final String component2() {
        return this.encoder;
    }

    public final String component3() {
        return this.decoder;
    }

    public final String component4() {
        return this.tokenizer;
    }

    public final int component5() {
        return this.maxTotalLen;
    }

    public final int component6() {
        return this.maxNewTokens;
    }

    public final float component7() {
        return this.temperature;
    }

    public final float component8() {
        return this.topP;
    }

    public final int component9() {
        return this.seed;
    }

    public final OfflineQwen3AsrModelConfig copy(String str, String str2, String str3, String str4, int i, int i2, float f, float f2, int i3, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new OfflineQwen3AsrModelConfig(str, str2, str3, str4, i, i2, f, f2, i3, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineQwen3AsrModelConfig)) {
            return false;
        }
        OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig = (OfflineQwen3AsrModelConfig) obj;
        return nc2.a(this.convFrontend, offlineQwen3AsrModelConfig.convFrontend) && nc2.a(this.encoder, offlineQwen3AsrModelConfig.encoder) && nc2.a(this.decoder, offlineQwen3AsrModelConfig.decoder) && nc2.a(this.tokenizer, offlineQwen3AsrModelConfig.tokenizer) && this.maxTotalLen == offlineQwen3AsrModelConfig.maxTotalLen && this.maxNewTokens == offlineQwen3AsrModelConfig.maxNewTokens && Float.compare(this.temperature, offlineQwen3AsrModelConfig.temperature) == 0 && Float.compare(this.topP, offlineQwen3AsrModelConfig.topP) == 0 && this.seed == offlineQwen3AsrModelConfig.seed && nc2.a(this.hotwords, offlineQwen3AsrModelConfig.hotwords);
    }

    public final String getConvFrontend() {
        return this.convFrontend;
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getHotwords() {
        return this.hotwords;
    }

    public final int getMaxNewTokens() {
        return this.maxNewTokens;
    }

    public final int getMaxTotalLen() {
        return this.maxTotalLen;
    }

    public final int getSeed() {
        return this.seed;
    }

    public final float getTemperature() {
        return this.temperature;
    }

    public final String getTokenizer() {
        return this.tokenizer;
    }

    public final float getTopP() {
        return this.topP;
    }

    public int hashCode() {
        return (((((((((((((((((this.convFrontend.hashCode() * 31) + this.encoder.hashCode()) * 31) + this.decoder.hashCode()) * 31) + this.tokenizer.hashCode()) * 31) + Integer.hashCode(this.maxTotalLen)) * 31) + Integer.hashCode(this.maxNewTokens)) * 31) + Float.hashCode(this.temperature)) * 31) + Float.hashCode(this.topP)) * 31) + Integer.hashCode(this.seed)) * 31) + this.hotwords.hashCode();
    }

    public final void setConvFrontend(String str) {
        str.getClass();
        this.convFrontend = str;
    }

    public final void setDecoder(String str) {
        str.getClass();
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        str.getClass();
        this.encoder = str;
    }

    public final void setHotwords(String str) {
        str.getClass();
        this.hotwords = str;
    }

    public final void setMaxNewTokens(int i) {
        this.maxNewTokens = i;
    }

    public final void setMaxTotalLen(int i) {
        this.maxTotalLen = i;
    }

    public final void setSeed(int i) {
        this.seed = i;
    }

    public final void setTemperature(float f) {
        this.temperature = f;
    }

    public final void setTokenizer(String str) {
        str.getClass();
        this.tokenizer = str;
    }

    public final void setTopP(float f) {
        this.topP = f;
    }

    public String toString() {
        return "OfflineQwen3AsrModelConfig(convFrontend=" + this.convFrontend + ", encoder=" + this.encoder + ", decoder=" + this.decoder + ", tokenizer=" + this.tokenizer + ", maxTotalLen=" + this.maxTotalLen + ", maxNewTokens=" + this.maxNewTokens + ", temperature=" + this.temperature + ", topP=" + this.topP + ", seed=" + this.seed + ", hotwords=" + this.hotwords + ')';
    }

    public OfflineQwen3AsrModelConfig(String str, String str2, String str3, String str4, int i, int i2, float f, float f2, int i3, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.convFrontend = str;
        this.encoder = str2;
        this.decoder = str3;
        this.tokenizer = str4;
        this.maxTotalLen = i;
        this.maxNewTokens = i2;
        this.temperature = f;
        this.topP = f2;
        this.seed = i3;
        this.hotwords = str5;
    }

    public OfflineQwen3AsrModelConfig() {
        this(null, null, null, null, 0, 0, 0.0f, 0.0f, 0, null, 1023, null);
    }
}
