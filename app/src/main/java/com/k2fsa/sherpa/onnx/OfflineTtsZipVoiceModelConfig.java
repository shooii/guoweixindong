package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineTtsZipVoiceModelConfig {
    private String dataDir;
    private String decoder;
    private String encoder;
    private float featScale;
    private float guidanceScale;
    private String lexicon;
    private float tShift;
    private float targetRms;
    private String tokens;
    private String vocoder;

    public /* synthetic */ OfflineTtsZipVoiceModelConfig(String str, String str2, String str3, String str4, String str5, String str6, float f, float f2, float f3, float f4, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? 0.1f : f, (i & bc.d) != 0 ? 0.5f : f2, (i & bc.e) != 0 ? 0.1f : f3, (i & 512) != 0 ? 1.0f : f4);
    }

    public static /* synthetic */ OfflineTtsZipVoiceModelConfig copy$default(OfflineTtsZipVoiceModelConfig offlineTtsZipVoiceModelConfig, String str, String str2, String str3, String str4, String str5, String str6, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineTtsZipVoiceModelConfig.tokens;
        }
        if ((i & 2) != 0) {
            str2 = offlineTtsZipVoiceModelConfig.encoder;
        }
        if ((i & 4) != 0) {
            str3 = offlineTtsZipVoiceModelConfig.decoder;
        }
        if ((i & 8) != 0) {
            str4 = offlineTtsZipVoiceModelConfig.vocoder;
        }
        if ((i & 16) != 0) {
            str5 = offlineTtsZipVoiceModelConfig.dataDir;
        }
        if ((i & 32) != 0) {
            str6 = offlineTtsZipVoiceModelConfig.lexicon;
        }
        if ((i & 64) != 0) {
            f = offlineTtsZipVoiceModelConfig.featScale;
        }
        if ((i & bc.d) != 0) {
            f2 = offlineTtsZipVoiceModelConfig.tShift;
        }
        if ((i & bc.e) != 0) {
            f3 = offlineTtsZipVoiceModelConfig.targetRms;
        }
        if ((i & 512) != 0) {
            f4 = offlineTtsZipVoiceModelConfig.guidanceScale;
        }
        float f5 = f3;
        float f6 = f4;
        float f7 = f;
        float f8 = f2;
        String str7 = str5;
        String str8 = str6;
        return offlineTtsZipVoiceModelConfig.copy(str, str2, str3, str4, str7, str8, f7, f8, f5, f6);
    }

    public final String component1() {
        return this.tokens;
    }

    public final float component10() {
        return this.guidanceScale;
    }

    public final String component2() {
        return this.encoder;
    }

    public final String component3() {
        return this.decoder;
    }

    public final String component4() {
        return this.vocoder;
    }

    public final String component5() {
        return this.dataDir;
    }

    public final String component6() {
        return this.lexicon;
    }

    public final float component7() {
        return this.featScale;
    }

    public final float component8() {
        return this.tShift;
    }

    public final float component9() {
        return this.targetRms;
    }

    public final OfflineTtsZipVoiceModelConfig copy(String str, String str2, String str3, String str4, String str5, String str6, float f, float f2, float f3, float f4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new OfflineTtsZipVoiceModelConfig(str, str2, str3, str4, str5, str6, f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsZipVoiceModelConfig)) {
            return false;
        }
        OfflineTtsZipVoiceModelConfig offlineTtsZipVoiceModelConfig = (OfflineTtsZipVoiceModelConfig) obj;
        return nc2.a(this.tokens, offlineTtsZipVoiceModelConfig.tokens) && nc2.a(this.encoder, offlineTtsZipVoiceModelConfig.encoder) && nc2.a(this.decoder, offlineTtsZipVoiceModelConfig.decoder) && nc2.a(this.vocoder, offlineTtsZipVoiceModelConfig.vocoder) && nc2.a(this.dataDir, offlineTtsZipVoiceModelConfig.dataDir) && nc2.a(this.lexicon, offlineTtsZipVoiceModelConfig.lexicon) && Float.compare(this.featScale, offlineTtsZipVoiceModelConfig.featScale) == 0 && Float.compare(this.tShift, offlineTtsZipVoiceModelConfig.tShift) == 0 && Float.compare(this.targetRms, offlineTtsZipVoiceModelConfig.targetRms) == 0 && Float.compare(this.guidanceScale, offlineTtsZipVoiceModelConfig.guidanceScale) == 0;
    }

    public final String getDataDir() {
        return this.dataDir;
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final float getFeatScale() {
        return this.featScale;
    }

    public final float getGuidanceScale() {
        return this.guidanceScale;
    }

    public final String getLexicon() {
        return this.lexicon;
    }

    public final float getTShift() {
        return this.tShift;
    }

    public final float getTargetRms() {
        return this.targetRms;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public final String getVocoder() {
        return this.vocoder;
    }

    public int hashCode() {
        return (((((((((((((((((this.tokens.hashCode() * 31) + this.encoder.hashCode()) * 31) + this.decoder.hashCode()) * 31) + this.vocoder.hashCode()) * 31) + this.dataDir.hashCode()) * 31) + this.lexicon.hashCode()) * 31) + Float.hashCode(this.featScale)) * 31) + Float.hashCode(this.tShift)) * 31) + Float.hashCode(this.targetRms)) * 31) + Float.hashCode(this.guidanceScale);
    }

    public final void setDataDir(String str) {
        str.getClass();
        this.dataDir = str;
    }

    public final void setDecoder(String str) {
        str.getClass();
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        str.getClass();
        this.encoder = str;
    }

    public final void setFeatScale(float f) {
        this.featScale = f;
    }

    public final void setGuidanceScale(float f) {
        this.guidanceScale = f;
    }

    public final void setLexicon(String str) {
        str.getClass();
        this.lexicon = str;
    }

    public final void setTShift(float f) {
        this.tShift = f;
    }

    public final void setTargetRms(float f) {
        this.targetRms = f;
    }

    public final void setTokens(String str) {
        str.getClass();
        this.tokens = str;
    }

    public final void setVocoder(String str) {
        str.getClass();
        this.vocoder = str;
    }

    public String toString() {
        return "OfflineTtsZipVoiceModelConfig(tokens=" + this.tokens + ", encoder=" + this.encoder + ", decoder=" + this.decoder + ", vocoder=" + this.vocoder + ", dataDir=" + this.dataDir + ", lexicon=" + this.lexicon + ", featScale=" + this.featScale + ", tShift=" + this.tShift + ", targetRms=" + this.targetRms + ", guidanceScale=" + this.guidanceScale + ')';
    }

    public OfflineTtsZipVoiceModelConfig(String str, String str2, String str3, String str4, String str5, String str6, float f, float f2, float f3, float f4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.tokens = str;
        this.encoder = str2;
        this.decoder = str3;
        this.vocoder = str4;
        this.dataDir = str5;
        this.lexicon = str6;
        this.featScale = f;
        this.tShift = f2;
        this.targetRms = f3;
        this.guidanceScale = f4;
    }

    public OfflineTtsZipVoiceModelConfig() {
        this(null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 1023, null);
    }
}
