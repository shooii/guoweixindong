package com.k2fsa.sherpa.onnx;

import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import io.netty.channel.internal.ChannelUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineFunAsrNanoModelConfig {
    private String embedding;
    private String encoderAdaptor;
    private String hotwords;
    private boolean itn;
    private String language;
    private String llm;
    private int maxNewTokens;
    private int seed;
    private String systemPrompt;
    private float temperature;
    private String tokenizer;
    private float topP;
    private String userPrompt;

    public /* synthetic */ OfflineFunAsrNanoModelConfig(String str, String str2, String str3, String str4, String str5, String str6, int i, float f, float f2, int i2, String str7, boolean z, String str8, int i3, ts0 ts0Var) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "You are a helpful assistant." : str5, (i3 & 32) != 0 ? "语音转写：" : str6, (i3 & 64) != 0 ? 512 : i, (i3 & bc.d) != 0 ? 1.0E-6f : f, (i3 & bc.e) != 0 ? 0.8f : f2, (i3 & 512) != 0 ? 42 : i2, (i3 & Encrypter.BUFFER_SIZE) != 0 ? "" : str7, (i3 & 2048) != 0 ? true : z, (i3 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? "" : str8);
    }

    public static /* synthetic */ OfflineFunAsrNanoModelConfig copy$default(OfflineFunAsrNanoModelConfig offlineFunAsrNanoModelConfig, String str, String str2, String str3, String str4, String str5, String str6, int i, float f, float f2, int i2, String str7, boolean z, String str8, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = offlineFunAsrNanoModelConfig.encoderAdaptor;
        }
        return offlineFunAsrNanoModelConfig.copy(str, (i3 & 2) != 0 ? offlineFunAsrNanoModelConfig.llm : str2, (i3 & 4) != 0 ? offlineFunAsrNanoModelConfig.embedding : str3, (i3 & 8) != 0 ? offlineFunAsrNanoModelConfig.tokenizer : str4, (i3 & 16) != 0 ? offlineFunAsrNanoModelConfig.systemPrompt : str5, (i3 & 32) != 0 ? offlineFunAsrNanoModelConfig.userPrompt : str6, (i3 & 64) != 0 ? offlineFunAsrNanoModelConfig.maxNewTokens : i, (i3 & bc.d) != 0 ? offlineFunAsrNanoModelConfig.temperature : f, (i3 & bc.e) != 0 ? offlineFunAsrNanoModelConfig.topP : f2, (i3 & 512) != 0 ? offlineFunAsrNanoModelConfig.seed : i2, (i3 & Encrypter.BUFFER_SIZE) != 0 ? offlineFunAsrNanoModelConfig.language : str7, (i3 & 2048) != 0 ? offlineFunAsrNanoModelConfig.itn : z, (i3 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? offlineFunAsrNanoModelConfig.hotwords : str8);
    }

    public final String component1() {
        return this.encoderAdaptor;
    }

    public final int component10() {
        return this.seed;
    }

    public final String component11() {
        return this.language;
    }

    public final boolean component12() {
        return this.itn;
    }

    public final String component13() {
        return this.hotwords;
    }

    public final String component2() {
        return this.llm;
    }

    public final String component3() {
        return this.embedding;
    }

    public final String component4() {
        return this.tokenizer;
    }

    public final String component5() {
        return this.systemPrompt;
    }

    public final String component6() {
        return this.userPrompt;
    }

    public final int component7() {
        return this.maxNewTokens;
    }

    public final float component8() {
        return this.temperature;
    }

    public final float component9() {
        return this.topP;
    }

    public final OfflineFunAsrNanoModelConfig copy(String str, String str2, String str3, String str4, String str5, String str6, int i, float f, float f2, int i2, String str7, boolean z, String str8) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        return new OfflineFunAsrNanoModelConfig(str, str2, str3, str4, str5, str6, i, f, f2, i2, str7, z, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineFunAsrNanoModelConfig)) {
            return false;
        }
        OfflineFunAsrNanoModelConfig offlineFunAsrNanoModelConfig = (OfflineFunAsrNanoModelConfig) obj;
        return nc2.a(this.encoderAdaptor, offlineFunAsrNanoModelConfig.encoderAdaptor) && nc2.a(this.llm, offlineFunAsrNanoModelConfig.llm) && nc2.a(this.embedding, offlineFunAsrNanoModelConfig.embedding) && nc2.a(this.tokenizer, offlineFunAsrNanoModelConfig.tokenizer) && nc2.a(this.systemPrompt, offlineFunAsrNanoModelConfig.systemPrompt) && nc2.a(this.userPrompt, offlineFunAsrNanoModelConfig.userPrompt) && this.maxNewTokens == offlineFunAsrNanoModelConfig.maxNewTokens && Float.compare(this.temperature, offlineFunAsrNanoModelConfig.temperature) == 0 && Float.compare(this.topP, offlineFunAsrNanoModelConfig.topP) == 0 && this.seed == offlineFunAsrNanoModelConfig.seed && nc2.a(this.language, offlineFunAsrNanoModelConfig.language) && this.itn == offlineFunAsrNanoModelConfig.itn && nc2.a(this.hotwords, offlineFunAsrNanoModelConfig.hotwords);
    }

    public final String getEmbedding() {
        return this.embedding;
    }

    public final String getEncoderAdaptor() {
        return this.encoderAdaptor;
    }

    public final String getHotwords() {
        return this.hotwords;
    }

    public final boolean getItn() {
        return this.itn;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getLlm() {
        return this.llm;
    }

    public final int getMaxNewTokens() {
        return this.maxNewTokens;
    }

    public final int getSeed() {
        return this.seed;
    }

    public final String getSystemPrompt() {
        return this.systemPrompt;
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

    public final String getUserPrompt() {
        return this.userPrompt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21, types: [int] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.encoderAdaptor.hashCode() * 31) + this.llm.hashCode()) * 31) + this.embedding.hashCode()) * 31) + this.tokenizer.hashCode()) * 31) + this.systemPrompt.hashCode()) * 31) + this.userPrompt.hashCode()) * 31) + Integer.hashCode(this.maxNewTokens)) * 31) + Float.hashCode(this.temperature)) * 31) + Float.hashCode(this.topP)) * 31) + Integer.hashCode(this.seed)) * 31) + this.language.hashCode()) * 31;
        boolean z = this.itn;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.hotwords.hashCode();
    }

    public final void setEmbedding(String str) {
        str.getClass();
        this.embedding = str;
    }

    public final void setEncoderAdaptor(String str) {
        str.getClass();
        this.encoderAdaptor = str;
    }

    public final void setHotwords(String str) {
        str.getClass();
        this.hotwords = str;
    }

    public final void setItn(boolean z) {
        this.itn = z;
    }

    public final void setLanguage(String str) {
        str.getClass();
        this.language = str;
    }

    public final void setLlm(String str) {
        str.getClass();
        this.llm = str;
    }

    public final void setMaxNewTokens(int i) {
        this.maxNewTokens = i;
    }

    public final void setSeed(int i) {
        this.seed = i;
    }

    public final void setSystemPrompt(String str) {
        str.getClass();
        this.systemPrompt = str;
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

    public final void setUserPrompt(String str) {
        str.getClass();
        this.userPrompt = str;
    }

    public String toString() {
        return "OfflineFunAsrNanoModelConfig(encoderAdaptor=" + this.encoderAdaptor + ", llm=" + this.llm + ", embedding=" + this.embedding + ", tokenizer=" + this.tokenizer + ", systemPrompt=" + this.systemPrompt + ", userPrompt=" + this.userPrompt + ", maxNewTokens=" + this.maxNewTokens + ", temperature=" + this.temperature + ", topP=" + this.topP + ", seed=" + this.seed + ", language=" + this.language + ", itn=" + this.itn + ", hotwords=" + this.hotwords + ')';
    }

    public OfflineFunAsrNanoModelConfig(String str, String str2, String str3, String str4, String str5, String str6, int i, float f, float f2, int i2, String str7, boolean z, String str8) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        this.encoderAdaptor = str;
        this.llm = str2;
        this.embedding = str3;
        this.tokenizer = str4;
        this.systemPrompt = str5;
        this.userPrompt = str6;
        this.maxNewTokens = i;
        this.temperature = f;
        this.topP = f2;
        this.seed = i2;
        this.language = str7;
        this.itn = z;
        this.hotwords = str8;
    }

    public OfflineFunAsrNanoModelConfig() {
        this(null, null, null, null, null, null, 0, 0.0f, 0.0f, 0, null, false, null, 8191, null);
    }
}
