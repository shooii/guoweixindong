package com.k2fsa.sherpa.onnx;

import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import io.netty.channel.internal.ChannelUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineRecognizerConfig {
    private float blankPenalty;
    private OnlineCtcFstDecoderConfig ctcFstDecoderConfig;
    private String decodingMethod;
    private boolean enableEndpoint;
    private EndpointConfig endpointConfig;
    private FeatureConfig featConfig;
    private String hotwordsFile;
    private float hotwordsScore;
    private HomophoneReplacerConfig hr;
    private OnlineLMConfig lmConfig;
    private int maxActivePaths;
    private OnlineModelConfig modelConfig;
    private String ruleFars;
    private String ruleFsts;

    public /* synthetic */ OnlineRecognizerConfig(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, OnlineLMConfig onlineLMConfig, OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig, HomophoneReplacerConfig homophoneReplacerConfig, EndpointConfig endpointConfig, boolean z, String str, int i, String str2, float f, String str3, String str4, float f2, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new FeatureConfig(0, 0, 0.0f, 7, null) : featureConfig, (i2 & 2) != 0 ? new OnlineModelConfig(null, null, null, null, null, null, 0, false, null, null, null, null, 4095, null) : onlineModelConfig, (i2 & 4) != 0 ? new OnlineLMConfig(null, 0.0f, 3, null) : onlineLMConfig, (i2 & 8) != 0 ? new OnlineCtcFstDecoderConfig(null, 0, 3, null) : onlineCtcFstDecoderConfig, (i2 & 16) != 0 ? new HomophoneReplacerConfig(null, null, null, 7, null) : homophoneReplacerConfig, (i2 & 32) != 0 ? new EndpointConfig(null, null, null, 7, null) : endpointConfig, (i2 & 64) != 0 ? true : z, (i2 & bc.d) != 0 ? "greedy_search" : str, (i2 & bc.e) != 0 ? 4 : i, (i2 & 512) != 0 ? "" : str2, (i2 & Encrypter.BUFFER_SIZE) != 0 ? 1.5f : f, (i2 & 2048) != 0 ? "" : str3, (i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) == 0 ? str4 : "", (i2 & 8192) != 0 ? 0.0f : f2);
    }

    public static /* synthetic */ OnlineRecognizerConfig copy$default(OnlineRecognizerConfig onlineRecognizerConfig, FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, OnlineLMConfig onlineLMConfig, OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig, HomophoneReplacerConfig homophoneReplacerConfig, EndpointConfig endpointConfig, boolean z, String str, int i, String str2, float f, String str3, String str4, float f2, int i2, Object obj) {
        return onlineRecognizerConfig.copy((i2 & 1) != 0 ? onlineRecognizerConfig.featConfig : featureConfig, (i2 & 2) != 0 ? onlineRecognizerConfig.modelConfig : onlineModelConfig, (i2 & 4) != 0 ? onlineRecognizerConfig.lmConfig : onlineLMConfig, (i2 & 8) != 0 ? onlineRecognizerConfig.ctcFstDecoderConfig : onlineCtcFstDecoderConfig, (i2 & 16) != 0 ? onlineRecognizerConfig.hr : homophoneReplacerConfig, (i2 & 32) != 0 ? onlineRecognizerConfig.endpointConfig : endpointConfig, (i2 & 64) != 0 ? onlineRecognizerConfig.enableEndpoint : z, (i2 & bc.d) != 0 ? onlineRecognizerConfig.decodingMethod : str, (i2 & bc.e) != 0 ? onlineRecognizerConfig.maxActivePaths : i, (i2 & 512) != 0 ? onlineRecognizerConfig.hotwordsFile : str2, (i2 & Encrypter.BUFFER_SIZE) != 0 ? onlineRecognizerConfig.hotwordsScore : f, (i2 & 2048) != 0 ? onlineRecognizerConfig.ruleFsts : str3, (i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? onlineRecognizerConfig.ruleFars : str4, (i2 & 8192) != 0 ? onlineRecognizerConfig.blankPenalty : f2);
    }

    public final FeatureConfig component1() {
        return this.featConfig;
    }

    public final String component10() {
        return this.hotwordsFile;
    }

    public final float component11() {
        return this.hotwordsScore;
    }

    public final String component12() {
        return this.ruleFsts;
    }

    public final String component13() {
        return this.ruleFars;
    }

    public final float component14() {
        return this.blankPenalty;
    }

    public final OnlineModelConfig component2() {
        return this.modelConfig;
    }

    public final OnlineLMConfig component3() {
        return this.lmConfig;
    }

    public final OnlineCtcFstDecoderConfig component4() {
        return this.ctcFstDecoderConfig;
    }

    public final HomophoneReplacerConfig component5() {
        return this.hr;
    }

    public final EndpointConfig component6() {
        return this.endpointConfig;
    }

    public final boolean component7() {
        return this.enableEndpoint;
    }

    public final String component8() {
        return this.decodingMethod;
    }

    public final int component9() {
        return this.maxActivePaths;
    }

    public final OnlineRecognizerConfig copy(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, OnlineLMConfig onlineLMConfig, OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig, HomophoneReplacerConfig homophoneReplacerConfig, EndpointConfig endpointConfig, boolean z, String str, int i, String str2, float f, String str3, String str4, float f2) {
        featureConfig.getClass();
        onlineModelConfig.getClass();
        onlineLMConfig.getClass();
        onlineCtcFstDecoderConfig.getClass();
        homophoneReplacerConfig.getClass();
        endpointConfig.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new OnlineRecognizerConfig(featureConfig, onlineModelConfig, onlineLMConfig, onlineCtcFstDecoderConfig, homophoneReplacerConfig, endpointConfig, z, str, i, str2, f, str3, str4, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineRecognizerConfig)) {
            return false;
        }
        OnlineRecognizerConfig onlineRecognizerConfig = (OnlineRecognizerConfig) obj;
        return nc2.a(this.featConfig, onlineRecognizerConfig.featConfig) && nc2.a(this.modelConfig, onlineRecognizerConfig.modelConfig) && nc2.a(this.lmConfig, onlineRecognizerConfig.lmConfig) && nc2.a(this.ctcFstDecoderConfig, onlineRecognizerConfig.ctcFstDecoderConfig) && nc2.a(this.hr, onlineRecognizerConfig.hr) && nc2.a(this.endpointConfig, onlineRecognizerConfig.endpointConfig) && this.enableEndpoint == onlineRecognizerConfig.enableEndpoint && nc2.a(this.decodingMethod, onlineRecognizerConfig.decodingMethod) && this.maxActivePaths == onlineRecognizerConfig.maxActivePaths && nc2.a(this.hotwordsFile, onlineRecognizerConfig.hotwordsFile) && Float.compare(this.hotwordsScore, onlineRecognizerConfig.hotwordsScore) == 0 && nc2.a(this.ruleFsts, onlineRecognizerConfig.ruleFsts) && nc2.a(this.ruleFars, onlineRecognizerConfig.ruleFars) && Float.compare(this.blankPenalty, onlineRecognizerConfig.blankPenalty) == 0;
    }

    public final float getBlankPenalty() {
        return this.blankPenalty;
    }

    public final OnlineCtcFstDecoderConfig getCtcFstDecoderConfig() {
        return this.ctcFstDecoderConfig;
    }

    public final String getDecodingMethod() {
        return this.decodingMethod;
    }

    public final boolean getEnableEndpoint() {
        return this.enableEndpoint;
    }

    public final EndpointConfig getEndpointConfig() {
        return this.endpointConfig;
    }

    public final FeatureConfig getFeatConfig() {
        return this.featConfig;
    }

    public final String getHotwordsFile() {
        return this.hotwordsFile;
    }

    public final float getHotwordsScore() {
        return this.hotwordsScore;
    }

    public final HomophoneReplacerConfig getHr() {
        return this.hr;
    }

    public final OnlineLMConfig getLmConfig() {
        return this.lmConfig;
    }

    public final int getMaxActivePaths() {
        return this.maxActivePaths;
    }

    public final OnlineModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public final String getRuleFars() {
        return this.ruleFars;
    }

    public final String getRuleFsts() {
        return this.ruleFsts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    public int hashCode() {
        int iHashCode = ((((((((((this.featConfig.hashCode() * 31) + this.modelConfig.hashCode()) * 31) + this.lmConfig.hashCode()) * 31) + this.ctcFstDecoderConfig.hashCode()) * 31) + this.hr.hashCode()) * 31) + this.endpointConfig.hashCode()) * 31;
        boolean z = this.enableEndpoint;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((((((((((((((iHashCode + r1) * 31) + this.decodingMethod.hashCode()) * 31) + Integer.hashCode(this.maxActivePaths)) * 31) + this.hotwordsFile.hashCode()) * 31) + Float.hashCode(this.hotwordsScore)) * 31) + this.ruleFsts.hashCode()) * 31) + this.ruleFars.hashCode()) * 31) + Float.hashCode(this.blankPenalty);
    }

    public final void setBlankPenalty(float f) {
        this.blankPenalty = f;
    }

    public final void setCtcFstDecoderConfig(OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig) {
        onlineCtcFstDecoderConfig.getClass();
        this.ctcFstDecoderConfig = onlineCtcFstDecoderConfig;
    }

    public final void setDecodingMethod(String str) {
        str.getClass();
        this.decodingMethod = str;
    }

    public final void setEnableEndpoint(boolean z) {
        this.enableEndpoint = z;
    }

    public final void setEndpointConfig(EndpointConfig endpointConfig) {
        endpointConfig.getClass();
        this.endpointConfig = endpointConfig;
    }

    public final void setFeatConfig(FeatureConfig featureConfig) {
        featureConfig.getClass();
        this.featConfig = featureConfig;
    }

    public final void setHotwordsFile(String str) {
        str.getClass();
        this.hotwordsFile = str;
    }

    public final void setHotwordsScore(float f) {
        this.hotwordsScore = f;
    }

    public final void setHr(HomophoneReplacerConfig homophoneReplacerConfig) {
        homophoneReplacerConfig.getClass();
        this.hr = homophoneReplacerConfig;
    }

    public final void setLmConfig(OnlineLMConfig onlineLMConfig) {
        onlineLMConfig.getClass();
        this.lmConfig = onlineLMConfig;
    }

    public final void setMaxActivePaths(int i) {
        this.maxActivePaths = i;
    }

    public final void setModelConfig(OnlineModelConfig onlineModelConfig) {
        onlineModelConfig.getClass();
        this.modelConfig = onlineModelConfig;
    }

    public final void setRuleFars(String str) {
        str.getClass();
        this.ruleFars = str;
    }

    public final void setRuleFsts(String str) {
        str.getClass();
        this.ruleFsts = str;
    }

    public String toString() {
        return "OnlineRecognizerConfig(featConfig=" + this.featConfig + ", modelConfig=" + this.modelConfig + ", lmConfig=" + this.lmConfig + ", ctcFstDecoderConfig=" + this.ctcFstDecoderConfig + ", hr=" + this.hr + ", endpointConfig=" + this.endpointConfig + ", enableEndpoint=" + this.enableEndpoint + ", decodingMethod=" + this.decodingMethod + ", maxActivePaths=" + this.maxActivePaths + ", hotwordsFile=" + this.hotwordsFile + ", hotwordsScore=" + this.hotwordsScore + ", ruleFsts=" + this.ruleFsts + ", ruleFars=" + this.ruleFars + ", blankPenalty=" + this.blankPenalty + ')';
    }

    public OnlineRecognizerConfig(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, OnlineLMConfig onlineLMConfig, OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig, HomophoneReplacerConfig homophoneReplacerConfig, EndpointConfig endpointConfig, boolean z, String str, int i, String str2, float f, String str3, String str4, float f2) {
        featureConfig.getClass();
        onlineModelConfig.getClass();
        onlineLMConfig.getClass();
        onlineCtcFstDecoderConfig.getClass();
        homophoneReplacerConfig.getClass();
        endpointConfig.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.featConfig = featureConfig;
        this.modelConfig = onlineModelConfig;
        this.lmConfig = onlineLMConfig;
        this.ctcFstDecoderConfig = onlineCtcFstDecoderConfig;
        this.hr = homophoneReplacerConfig;
        this.endpointConfig = endpointConfig;
        this.enableEndpoint = z;
        this.decodingMethod = str;
        this.maxActivePaths = i;
        this.hotwordsFile = str2;
        this.hotwordsScore = f;
        this.ruleFsts = str3;
        this.ruleFars = str4;
        this.blankPenalty = f2;
    }

    public OnlineRecognizerConfig() {
        this(null, null, null, null, null, null, false, null, 0, null, 0.0f, null, null, 0.0f, 16383, null);
    }
}
