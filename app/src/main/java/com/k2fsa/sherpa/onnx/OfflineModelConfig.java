package com.k2fsa.sherpa.onnx;

import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bv;
import io.netty.channel.internal.ChannelUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineModelConfig {
    private String bpeVocab;
    private OfflineCanaryModelConfig canary;
    private OfflineCohereTranscribeModelConfig cohereTranscribe;
    private boolean debug;
    private OfflineDolphinModelConfig dolphin;
    private OfflineFireRedAsrModelConfig fireRedAsr;
    private OfflineFireRedAsrCtcModelConfig fireRedAsrCtc;
    private OfflineFunAsrNanoModelConfig funasrNano;
    private OfflineMedAsrCtcModelConfig medasr;
    private String modelType;
    private String modelingUnit;
    private OfflineMoonshineModelConfig moonshine;
    private OfflineNemoEncDecCtcModelConfig nemo;
    private int numThreads;
    private OfflineOmnilingualAsrCtcModelConfig omnilingual;
    private OfflineParaformerModelConfig paraformer;
    private String provider;
    private OfflineQwen3AsrModelConfig qwen3Asr;
    private OfflineSenseVoiceModelConfig senseVoice;
    private String teleSpeech;
    private String tokens;
    private OfflineTransducerModelConfig transducer;
    private OfflineWenetCtcModelConfig wenetCtc;
    private OfflineWhisperModelConfig whisper;
    private OfflineZipformerCtcModelConfig zipformerCtc;

    public /* synthetic */ OfflineModelConfig(OfflineTransducerModelConfig offlineTransducerModelConfig, OfflineParaformerModelConfig offlineParaformerModelConfig, OfflineWhisperModelConfig offlineWhisperModelConfig, OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig, OfflineMoonshineModelConfig offlineMoonshineModelConfig, OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig, OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig, OfflineDolphinModelConfig offlineDolphinModelConfig, OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig, OfflineWenetCtcModelConfig offlineWenetCtcModelConfig, OfflineOmnilingualAsrCtcModelConfig offlineOmnilingualAsrCtcModelConfig, OfflineMedAsrCtcModelConfig offlineMedAsrCtcModelConfig, OfflineFunAsrNanoModelConfig offlineFunAsrNanoModelConfig, OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig, OfflineFireRedAsrCtcModelConfig offlineFireRedAsrCtcModelConfig, OfflineCanaryModelConfig offlineCanaryModelConfig, OfflineCohereTranscribeModelConfig offlineCohereTranscribeModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5, String str6, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new OfflineTransducerModelConfig(null, null, null, null, 15, null) : offlineTransducerModelConfig, (i2 & 2) != 0 ? new OfflineParaformerModelConfig(null, null, 3, null) : offlineParaformerModelConfig, (i2 & 4) != 0 ? new OfflineWhisperModelConfig(null, null, null, null, 0, false, false, 127, null) : offlineWhisperModelConfig, (i2 & 8) != 0 ? new OfflineFireRedAsrModelConfig(null, null, 3, null) : offlineFireRedAsrModelConfig, (i2 & 16) != 0 ? new OfflineMoonshineModelConfig(null, null, null, null, null, 31, null) : offlineMoonshineModelConfig, (i2 & 32) != 0 ? new OfflineNemoEncDecCtcModelConfig(null, 1, null) : offlineNemoEncDecCtcModelConfig, (i2 & 64) != 0 ? new OfflineSenseVoiceModelConfig(null, null, false, null, 15, null) : offlineSenseVoiceModelConfig, (i2 & bc.d) != 0 ? new OfflineDolphinModelConfig(null, 1, null) : offlineDolphinModelConfig, (i2 & bc.e) != 0 ? new OfflineZipformerCtcModelConfig(null, null, 3, null) : offlineZipformerCtcModelConfig, (i2 & 512) != 0 ? new OfflineWenetCtcModelConfig(null, 1, null) : offlineWenetCtcModelConfig, (i2 & Encrypter.BUFFER_SIZE) != 0 ? new OfflineOmnilingualAsrCtcModelConfig(null, 1, null) : offlineOmnilingualAsrCtcModelConfig, (i2 & 2048) != 0 ? new OfflineMedAsrCtcModelConfig(null, 1, null) : offlineMedAsrCtcModelConfig, (i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? new OfflineFunAsrNanoModelConfig(null, null, null, null, null, null, 0, 0.0f, 0.0f, 0, null, false, null, 8191, null) : offlineFunAsrNanoModelConfig, (i2 & 8192) != 0 ? new OfflineQwen3AsrModelConfig(null, null, null, null, 0, 0, 0.0f, 0.0f, 0, null, 1023, null) : offlineQwen3AsrModelConfig, (i2 & 16384) != 0 ? new OfflineFireRedAsrCtcModelConfig(null, 1, null) : offlineFireRedAsrCtcModelConfig, (i2 & 32768) != 0 ? new OfflineCanaryModelConfig(null, null, null, null, false, 31, null) : offlineCanaryModelConfig, (i2 & 65536) != 0 ? new OfflineCohereTranscribeModelConfig(null, null, null, false, false, 31, null) : offlineCohereTranscribeModelConfig, (i2 & 131072) != 0 ? "" : str, (i2 & 262144) == 0 ? i : 1, (i2 & 524288) != 0 ? false : z, (i2 & 1048576) != 0 ? bv.w : str2, (i2 & 2097152) != 0 ? "" : str3, (i2 & 4194304) != 0 ? "" : str4, (i2 & 8388608) != 0 ? "" : str5, (i2 & 16777216) != 0 ? "" : str6);
    }

    public static /* synthetic */ OfflineModelConfig copy$default(OfflineModelConfig offlineModelConfig, OfflineTransducerModelConfig offlineTransducerModelConfig, OfflineParaformerModelConfig offlineParaformerModelConfig, OfflineWhisperModelConfig offlineWhisperModelConfig, OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig, OfflineMoonshineModelConfig offlineMoonshineModelConfig, OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig, OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig, OfflineDolphinModelConfig offlineDolphinModelConfig, OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig, OfflineWenetCtcModelConfig offlineWenetCtcModelConfig, OfflineOmnilingualAsrCtcModelConfig offlineOmnilingualAsrCtcModelConfig, OfflineMedAsrCtcModelConfig offlineMedAsrCtcModelConfig, OfflineFunAsrNanoModelConfig offlineFunAsrNanoModelConfig, OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig, OfflineFireRedAsrCtcModelConfig offlineFireRedAsrCtcModelConfig, OfflineCanaryModelConfig offlineCanaryModelConfig, OfflineCohereTranscribeModelConfig offlineCohereTranscribeModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        String str7;
        String str8;
        OfflineTransducerModelConfig offlineTransducerModelConfig2 = (i2 & 1) != 0 ? offlineModelConfig.transducer : offlineTransducerModelConfig;
        OfflineParaformerModelConfig offlineParaformerModelConfig2 = (i2 & 2) != 0 ? offlineModelConfig.paraformer : offlineParaformerModelConfig;
        OfflineWhisperModelConfig offlineWhisperModelConfig2 = (i2 & 4) != 0 ? offlineModelConfig.whisper : offlineWhisperModelConfig;
        OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig2 = (i2 & 8) != 0 ? offlineModelConfig.fireRedAsr : offlineFireRedAsrModelConfig;
        OfflineMoonshineModelConfig offlineMoonshineModelConfig2 = (i2 & 16) != 0 ? offlineModelConfig.moonshine : offlineMoonshineModelConfig;
        OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig2 = (i2 & 32) != 0 ? offlineModelConfig.nemo : offlineNemoEncDecCtcModelConfig;
        OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig2 = (i2 & 64) != 0 ? offlineModelConfig.senseVoice : offlineSenseVoiceModelConfig;
        OfflineDolphinModelConfig offlineDolphinModelConfig2 = (i2 & bc.d) != 0 ? offlineModelConfig.dolphin : offlineDolphinModelConfig;
        OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig2 = (i2 & bc.e) != 0 ? offlineModelConfig.zipformerCtc : offlineZipformerCtcModelConfig;
        OfflineWenetCtcModelConfig offlineWenetCtcModelConfig2 = (i2 & 512) != 0 ? offlineModelConfig.wenetCtc : offlineWenetCtcModelConfig;
        OfflineOmnilingualAsrCtcModelConfig offlineOmnilingualAsrCtcModelConfig2 = (i2 & Encrypter.BUFFER_SIZE) != 0 ? offlineModelConfig.omnilingual : offlineOmnilingualAsrCtcModelConfig;
        OfflineMedAsrCtcModelConfig offlineMedAsrCtcModelConfig2 = (i2 & 2048) != 0 ? offlineModelConfig.medasr : offlineMedAsrCtcModelConfig;
        OfflineFunAsrNanoModelConfig offlineFunAsrNanoModelConfig2 = (i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? offlineModelConfig.funasrNano : offlineFunAsrNanoModelConfig;
        OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig2 = (i2 & 8192) != 0 ? offlineModelConfig.qwen3Asr : offlineQwen3AsrModelConfig;
        OfflineTransducerModelConfig offlineTransducerModelConfig3 = offlineTransducerModelConfig2;
        OfflineFireRedAsrCtcModelConfig offlineFireRedAsrCtcModelConfig2 = (i2 & 16384) != 0 ? offlineModelConfig.fireRedAsrCtc : offlineFireRedAsrCtcModelConfig;
        OfflineCanaryModelConfig offlineCanaryModelConfig2 = (i2 & 32768) != 0 ? offlineModelConfig.canary : offlineCanaryModelConfig;
        OfflineCohereTranscribeModelConfig offlineCohereTranscribeModelConfig2 = (i2 & 65536) != 0 ? offlineModelConfig.cohereTranscribe : offlineCohereTranscribeModelConfig;
        String str9 = (i2 & 131072) != 0 ? offlineModelConfig.teleSpeech : str;
        int i3 = (i2 & 262144) != 0 ? offlineModelConfig.numThreads : i;
        boolean z2 = (i2 & 524288) != 0 ? offlineModelConfig.debug : z;
        String str10 = (i2 & 1048576) != 0 ? offlineModelConfig.provider : str2;
        String str11 = (i2 & 2097152) != 0 ? offlineModelConfig.modelType : str3;
        String str12 = (i2 & 4194304) != 0 ? offlineModelConfig.tokens : str4;
        String str13 = (i2 & 8388608) != 0 ? offlineModelConfig.modelingUnit : str5;
        if ((i2 & 16777216) != 0) {
            str8 = str13;
            str7 = offlineModelConfig.bpeVocab;
        } else {
            str7 = str6;
            str8 = str13;
        }
        return offlineModelConfig.copy(offlineTransducerModelConfig3, offlineParaformerModelConfig2, offlineWhisperModelConfig2, offlineFireRedAsrModelConfig2, offlineMoonshineModelConfig2, offlineNemoEncDecCtcModelConfig2, offlineSenseVoiceModelConfig2, offlineDolphinModelConfig2, offlineZipformerCtcModelConfig2, offlineWenetCtcModelConfig2, offlineOmnilingualAsrCtcModelConfig2, offlineMedAsrCtcModelConfig2, offlineFunAsrNanoModelConfig2, offlineQwen3AsrModelConfig2, offlineFireRedAsrCtcModelConfig2, offlineCanaryModelConfig2, offlineCohereTranscribeModelConfig2, str9, i3, z2, str10, str11, str12, str8, str7);
    }

    public final OfflineTransducerModelConfig component1() {
        return this.transducer;
    }

    public final OfflineWenetCtcModelConfig component10() {
        return this.wenetCtc;
    }

    public final OfflineOmnilingualAsrCtcModelConfig component11() {
        return this.omnilingual;
    }

    public final OfflineMedAsrCtcModelConfig component12() {
        return this.medasr;
    }

    public final OfflineFunAsrNanoModelConfig component13() {
        return this.funasrNano;
    }

    public final OfflineQwen3AsrModelConfig component14() {
        return this.qwen3Asr;
    }

    public final OfflineFireRedAsrCtcModelConfig component15() {
        return this.fireRedAsrCtc;
    }

    public final OfflineCanaryModelConfig component16() {
        return this.canary;
    }

    public final OfflineCohereTranscribeModelConfig component17() {
        return this.cohereTranscribe;
    }

    public final String component18() {
        return this.teleSpeech;
    }

    public final int component19() {
        return this.numThreads;
    }

    public final OfflineParaformerModelConfig component2() {
        return this.paraformer;
    }

    public final boolean component20() {
        return this.debug;
    }

    public final String component21() {
        return this.provider;
    }

    public final String component22() {
        return this.modelType;
    }

    public final String component23() {
        return this.tokens;
    }

    public final String component24() {
        return this.modelingUnit;
    }

    public final String component25() {
        return this.bpeVocab;
    }

    public final OfflineWhisperModelConfig component3() {
        return this.whisper;
    }

    public final OfflineFireRedAsrModelConfig component4() {
        return this.fireRedAsr;
    }

    public final OfflineMoonshineModelConfig component5() {
        return this.moonshine;
    }

    public final OfflineNemoEncDecCtcModelConfig component6() {
        return this.nemo;
    }

    public final OfflineSenseVoiceModelConfig component7() {
        return this.senseVoice;
    }

    public final OfflineDolphinModelConfig component8() {
        return this.dolphin;
    }

    public final OfflineZipformerCtcModelConfig component9() {
        return this.zipformerCtc;
    }

    public final OfflineModelConfig copy(OfflineTransducerModelConfig offlineTransducerModelConfig, OfflineParaformerModelConfig offlineParaformerModelConfig, OfflineWhisperModelConfig offlineWhisperModelConfig, OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig, OfflineMoonshineModelConfig offlineMoonshineModelConfig, OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig, OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig, OfflineDolphinModelConfig offlineDolphinModelConfig, OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig, OfflineWenetCtcModelConfig offlineWenetCtcModelConfig, OfflineOmnilingualAsrCtcModelConfig offlineOmnilingualAsrCtcModelConfig, OfflineMedAsrCtcModelConfig offlineMedAsrCtcModelConfig, OfflineFunAsrNanoModelConfig offlineFunAsrNanoModelConfig, OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig, OfflineFireRedAsrCtcModelConfig offlineFireRedAsrCtcModelConfig, OfflineCanaryModelConfig offlineCanaryModelConfig, OfflineCohereTranscribeModelConfig offlineCohereTranscribeModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5, String str6) {
        offlineTransducerModelConfig.getClass();
        offlineParaformerModelConfig.getClass();
        offlineWhisperModelConfig.getClass();
        offlineFireRedAsrModelConfig.getClass();
        offlineMoonshineModelConfig.getClass();
        offlineNemoEncDecCtcModelConfig.getClass();
        offlineSenseVoiceModelConfig.getClass();
        offlineDolphinModelConfig.getClass();
        offlineZipformerCtcModelConfig.getClass();
        offlineWenetCtcModelConfig.getClass();
        offlineOmnilingualAsrCtcModelConfig.getClass();
        offlineMedAsrCtcModelConfig.getClass();
        offlineFunAsrNanoModelConfig.getClass();
        offlineQwen3AsrModelConfig.getClass();
        offlineFireRedAsrCtcModelConfig.getClass();
        offlineCanaryModelConfig.getClass();
        offlineCohereTranscribeModelConfig.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new OfflineModelConfig(offlineTransducerModelConfig, offlineParaformerModelConfig, offlineWhisperModelConfig, offlineFireRedAsrModelConfig, offlineMoonshineModelConfig, offlineNemoEncDecCtcModelConfig, offlineSenseVoiceModelConfig, offlineDolphinModelConfig, offlineZipformerCtcModelConfig, offlineWenetCtcModelConfig, offlineOmnilingualAsrCtcModelConfig, offlineMedAsrCtcModelConfig, offlineFunAsrNanoModelConfig, offlineQwen3AsrModelConfig, offlineFireRedAsrCtcModelConfig, offlineCanaryModelConfig, offlineCohereTranscribeModelConfig, str, i, z, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineModelConfig)) {
            return false;
        }
        OfflineModelConfig offlineModelConfig = (OfflineModelConfig) obj;
        return nc2.a(this.transducer, offlineModelConfig.transducer) && nc2.a(this.paraformer, offlineModelConfig.paraformer) && nc2.a(this.whisper, offlineModelConfig.whisper) && nc2.a(this.fireRedAsr, offlineModelConfig.fireRedAsr) && nc2.a(this.moonshine, offlineModelConfig.moonshine) && nc2.a(this.nemo, offlineModelConfig.nemo) && nc2.a(this.senseVoice, offlineModelConfig.senseVoice) && nc2.a(this.dolphin, offlineModelConfig.dolphin) && nc2.a(this.zipformerCtc, offlineModelConfig.zipformerCtc) && nc2.a(this.wenetCtc, offlineModelConfig.wenetCtc) && nc2.a(this.omnilingual, offlineModelConfig.omnilingual) && nc2.a(this.medasr, offlineModelConfig.medasr) && nc2.a(this.funasrNano, offlineModelConfig.funasrNano) && nc2.a(this.qwen3Asr, offlineModelConfig.qwen3Asr) && nc2.a(this.fireRedAsrCtc, offlineModelConfig.fireRedAsrCtc) && nc2.a(this.canary, offlineModelConfig.canary) && nc2.a(this.cohereTranscribe, offlineModelConfig.cohereTranscribe) && nc2.a(this.teleSpeech, offlineModelConfig.teleSpeech) && this.numThreads == offlineModelConfig.numThreads && this.debug == offlineModelConfig.debug && nc2.a(this.provider, offlineModelConfig.provider) && nc2.a(this.modelType, offlineModelConfig.modelType) && nc2.a(this.tokens, offlineModelConfig.tokens) && nc2.a(this.modelingUnit, offlineModelConfig.modelingUnit) && nc2.a(this.bpeVocab, offlineModelConfig.bpeVocab);
    }

    public final String getBpeVocab() {
        return this.bpeVocab;
    }

    public final OfflineCanaryModelConfig getCanary() {
        return this.canary;
    }

    public final OfflineCohereTranscribeModelConfig getCohereTranscribe() {
        return this.cohereTranscribe;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final OfflineDolphinModelConfig getDolphin() {
        return this.dolphin;
    }

    public final OfflineFireRedAsrModelConfig getFireRedAsr() {
        return this.fireRedAsr;
    }

    public final OfflineFireRedAsrCtcModelConfig getFireRedAsrCtc() {
        return this.fireRedAsrCtc;
    }

    public final OfflineFunAsrNanoModelConfig getFunasrNano() {
        return this.funasrNano;
    }

    public final OfflineMedAsrCtcModelConfig getMedasr() {
        return this.medasr;
    }

    public final String getModelType() {
        return this.modelType;
    }

    public final String getModelingUnit() {
        return this.modelingUnit;
    }

    public final OfflineMoonshineModelConfig getMoonshine() {
        return this.moonshine;
    }

    public final OfflineNemoEncDecCtcModelConfig getNemo() {
        return this.nemo;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final OfflineOmnilingualAsrCtcModelConfig getOmnilingual() {
        return this.omnilingual;
    }

    public final OfflineParaformerModelConfig getParaformer() {
        return this.paraformer;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final OfflineQwen3AsrModelConfig getQwen3Asr() {
        return this.qwen3Asr;
    }

    public final OfflineSenseVoiceModelConfig getSenseVoice() {
        return this.senseVoice;
    }

    public final String getTeleSpeech() {
        return this.teleSpeech;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public final OfflineTransducerModelConfig getTransducer() {
        return this.transducer;
    }

    public final OfflineWenetCtcModelConfig getWenetCtc() {
        return this.wenetCtc;
    }

    public final OfflineWhisperModelConfig getWhisper() {
        return this.whisper;
    }

    public final OfflineZipformerCtcModelConfig getZipformerCtc() {
        return this.zipformerCtc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [int] */
    /* JADX WARN: Type inference failed for: r1v37, types: [int] */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((this.transducer.hashCode() * 31) + this.paraformer.hashCode()) * 31) + this.whisper.hashCode()) * 31) + this.fireRedAsr.hashCode()) * 31) + this.moonshine.hashCode()) * 31) + this.nemo.hashCode()) * 31) + this.senseVoice.hashCode()) * 31) + this.dolphin.hashCode()) * 31) + this.zipformerCtc.hashCode()) * 31) + this.wenetCtc.hashCode()) * 31) + this.omnilingual.hashCode()) * 31) + this.medasr.hashCode()) * 31) + this.funasrNano.hashCode()) * 31) + this.qwen3Asr.hashCode()) * 31) + this.fireRedAsrCtc.hashCode()) * 31) + this.canary.hashCode()) * 31) + this.cohereTranscribe.hashCode()) * 31) + this.teleSpeech.hashCode()) * 31) + Integer.hashCode(this.numThreads)) * 31;
        boolean z = this.debug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((((((((((iHashCode + r1) * 31) + this.provider.hashCode()) * 31) + this.modelType.hashCode()) * 31) + this.tokens.hashCode()) * 31) + this.modelingUnit.hashCode()) * 31) + this.bpeVocab.hashCode();
    }

    public final void setBpeVocab(String str) {
        str.getClass();
        this.bpeVocab = str;
    }

    public final void setCanary(OfflineCanaryModelConfig offlineCanaryModelConfig) {
        offlineCanaryModelConfig.getClass();
        this.canary = offlineCanaryModelConfig;
    }

    public final void setCohereTranscribe(OfflineCohereTranscribeModelConfig offlineCohereTranscribeModelConfig) {
        offlineCohereTranscribeModelConfig.getClass();
        this.cohereTranscribe = offlineCohereTranscribeModelConfig;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setDolphin(OfflineDolphinModelConfig offlineDolphinModelConfig) {
        offlineDolphinModelConfig.getClass();
        this.dolphin = offlineDolphinModelConfig;
    }

    public final void setFireRedAsr(OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig) {
        offlineFireRedAsrModelConfig.getClass();
        this.fireRedAsr = offlineFireRedAsrModelConfig;
    }

    public final void setFireRedAsrCtc(OfflineFireRedAsrCtcModelConfig offlineFireRedAsrCtcModelConfig) {
        offlineFireRedAsrCtcModelConfig.getClass();
        this.fireRedAsrCtc = offlineFireRedAsrCtcModelConfig;
    }

    public final void setFunasrNano(OfflineFunAsrNanoModelConfig offlineFunAsrNanoModelConfig) {
        offlineFunAsrNanoModelConfig.getClass();
        this.funasrNano = offlineFunAsrNanoModelConfig;
    }

    public final void setMedasr(OfflineMedAsrCtcModelConfig offlineMedAsrCtcModelConfig) {
        offlineMedAsrCtcModelConfig.getClass();
        this.medasr = offlineMedAsrCtcModelConfig;
    }

    public final void setModelType(String str) {
        str.getClass();
        this.modelType = str;
    }

    public final void setModelingUnit(String str) {
        str.getClass();
        this.modelingUnit = str;
    }

    public final void setMoonshine(OfflineMoonshineModelConfig offlineMoonshineModelConfig) {
        offlineMoonshineModelConfig.getClass();
        this.moonshine = offlineMoonshineModelConfig;
    }

    public final void setNemo(OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig) {
        offlineNemoEncDecCtcModelConfig.getClass();
        this.nemo = offlineNemoEncDecCtcModelConfig;
    }

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setOmnilingual(OfflineOmnilingualAsrCtcModelConfig offlineOmnilingualAsrCtcModelConfig) {
        offlineOmnilingualAsrCtcModelConfig.getClass();
        this.omnilingual = offlineOmnilingualAsrCtcModelConfig;
    }

    public final void setParaformer(OfflineParaformerModelConfig offlineParaformerModelConfig) {
        offlineParaformerModelConfig.getClass();
        this.paraformer = offlineParaformerModelConfig;
    }

    public final void setProvider(String str) {
        str.getClass();
        this.provider = str;
    }

    public final void setQwen3Asr(OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig) {
        offlineQwen3AsrModelConfig.getClass();
        this.qwen3Asr = offlineQwen3AsrModelConfig;
    }

    public final void setSenseVoice(OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig) {
        offlineSenseVoiceModelConfig.getClass();
        this.senseVoice = offlineSenseVoiceModelConfig;
    }

    public final void setTeleSpeech(String str) {
        str.getClass();
        this.teleSpeech = str;
    }

    public final void setTokens(String str) {
        str.getClass();
        this.tokens = str;
    }

    public final void setTransducer(OfflineTransducerModelConfig offlineTransducerModelConfig) {
        offlineTransducerModelConfig.getClass();
        this.transducer = offlineTransducerModelConfig;
    }

    public final void setWenetCtc(OfflineWenetCtcModelConfig offlineWenetCtcModelConfig) {
        offlineWenetCtcModelConfig.getClass();
        this.wenetCtc = offlineWenetCtcModelConfig;
    }

    public final void setWhisper(OfflineWhisperModelConfig offlineWhisperModelConfig) {
        offlineWhisperModelConfig.getClass();
        this.whisper = offlineWhisperModelConfig;
    }

    public final void setZipformerCtc(OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig) {
        offlineZipformerCtcModelConfig.getClass();
        this.zipformerCtc = offlineZipformerCtcModelConfig;
    }

    public String toString() {
        return "OfflineModelConfig(transducer=" + this.transducer + ", paraformer=" + this.paraformer + ", whisper=" + this.whisper + ", fireRedAsr=" + this.fireRedAsr + ", moonshine=" + this.moonshine + ", nemo=" + this.nemo + ", senseVoice=" + this.senseVoice + ", dolphin=" + this.dolphin + ", zipformerCtc=" + this.zipformerCtc + ", wenetCtc=" + this.wenetCtc + ", omnilingual=" + this.omnilingual + ", medasr=" + this.medasr + ", funasrNano=" + this.funasrNano + ", qwen3Asr=" + this.qwen3Asr + ", fireRedAsrCtc=" + this.fireRedAsrCtc + ", canary=" + this.canary + ", cohereTranscribe=" + this.cohereTranscribe + ", teleSpeech=" + this.teleSpeech + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ", modelType=" + this.modelType + ", tokens=" + this.tokens + ", modelingUnit=" + this.modelingUnit + ", bpeVocab=" + this.bpeVocab + ')';
    }

    public OfflineModelConfig(OfflineTransducerModelConfig offlineTransducerModelConfig, OfflineParaformerModelConfig offlineParaformerModelConfig, OfflineWhisperModelConfig offlineWhisperModelConfig, OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig, OfflineMoonshineModelConfig offlineMoonshineModelConfig, OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig, OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig, OfflineDolphinModelConfig offlineDolphinModelConfig, OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig, OfflineWenetCtcModelConfig offlineWenetCtcModelConfig, OfflineOmnilingualAsrCtcModelConfig offlineOmnilingualAsrCtcModelConfig, OfflineMedAsrCtcModelConfig offlineMedAsrCtcModelConfig, OfflineFunAsrNanoModelConfig offlineFunAsrNanoModelConfig, OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig, OfflineFireRedAsrCtcModelConfig offlineFireRedAsrCtcModelConfig, OfflineCanaryModelConfig offlineCanaryModelConfig, OfflineCohereTranscribeModelConfig offlineCohereTranscribeModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5, String str6) {
        offlineTransducerModelConfig.getClass();
        offlineParaformerModelConfig.getClass();
        offlineWhisperModelConfig.getClass();
        offlineFireRedAsrModelConfig.getClass();
        offlineMoonshineModelConfig.getClass();
        offlineNemoEncDecCtcModelConfig.getClass();
        offlineSenseVoiceModelConfig.getClass();
        offlineDolphinModelConfig.getClass();
        offlineZipformerCtcModelConfig.getClass();
        offlineWenetCtcModelConfig.getClass();
        offlineOmnilingualAsrCtcModelConfig.getClass();
        offlineMedAsrCtcModelConfig.getClass();
        offlineFunAsrNanoModelConfig.getClass();
        offlineQwen3AsrModelConfig.getClass();
        offlineFireRedAsrCtcModelConfig.getClass();
        offlineCanaryModelConfig.getClass();
        offlineCohereTranscribeModelConfig.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.transducer = offlineTransducerModelConfig;
        this.paraformer = offlineParaformerModelConfig;
        this.whisper = offlineWhisperModelConfig;
        this.fireRedAsr = offlineFireRedAsrModelConfig;
        this.moonshine = offlineMoonshineModelConfig;
        this.nemo = offlineNemoEncDecCtcModelConfig;
        this.senseVoice = offlineSenseVoiceModelConfig;
        this.dolphin = offlineDolphinModelConfig;
        this.zipformerCtc = offlineZipformerCtcModelConfig;
        this.wenetCtc = offlineWenetCtcModelConfig;
        this.omnilingual = offlineOmnilingualAsrCtcModelConfig;
        this.medasr = offlineMedAsrCtcModelConfig;
        this.funasrNano = offlineFunAsrNanoModelConfig;
        this.qwen3Asr = offlineQwen3AsrModelConfig;
        this.fireRedAsrCtc = offlineFireRedAsrCtcModelConfig;
        this.canary = offlineCanaryModelConfig;
        this.cohereTranscribe = offlineCohereTranscribeModelConfig;
        this.teleSpeech = str;
        this.numThreads = i;
        this.debug = z;
        this.provider = str2;
        this.modelType = str3;
        this.tokens = str4;
        this.modelingUnit = str5;
        this.bpeVocab = str6;
    }

    public OfflineModelConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, null, 33554431, null);
    }
}
