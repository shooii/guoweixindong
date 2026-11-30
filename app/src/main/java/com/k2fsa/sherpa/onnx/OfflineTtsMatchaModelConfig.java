package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineTtsMatchaModelConfig {
    private String acousticModel;
    private String dataDir;
    private String dictDir;
    private float lengthScale;
    private String lexicon;
    private float noiseScale;
    private String tokens;
    private String vocoder;

    public /* synthetic */ OfflineTtsMatchaModelConfig(String str, String str2, String str3, String str4, String str5, String str6, float f, float f2, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? 1.0f : f, (i & bc.d) != 0 ? 1.0f : f2);
    }

    public static /* synthetic */ OfflineTtsMatchaModelConfig copy$default(OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig, String str, String str2, String str3, String str4, String str5, String str6, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineTtsMatchaModelConfig.acousticModel;
        }
        if ((i & 2) != 0) {
            str2 = offlineTtsMatchaModelConfig.vocoder;
        }
        if ((i & 4) != 0) {
            str3 = offlineTtsMatchaModelConfig.lexicon;
        }
        if ((i & 8) != 0) {
            str4 = offlineTtsMatchaModelConfig.tokens;
        }
        if ((i & 16) != 0) {
            str5 = offlineTtsMatchaModelConfig.dataDir;
        }
        if ((i & 32) != 0) {
            str6 = offlineTtsMatchaModelConfig.dictDir;
        }
        if ((i & 64) != 0) {
            f = offlineTtsMatchaModelConfig.noiseScale;
        }
        if ((i & bc.d) != 0) {
            f2 = offlineTtsMatchaModelConfig.lengthScale;
        }
        float f3 = f;
        float f4 = f2;
        String str7 = str5;
        String str8 = str6;
        return offlineTtsMatchaModelConfig.copy(str, str2, str3, str4, str7, str8, f3, f4);
    }

    public final String component1() {
        return this.acousticModel;
    }

    public final String component2() {
        return this.vocoder;
    }

    public final String component3() {
        return this.lexicon;
    }

    public final String component4() {
        return this.tokens;
    }

    public final String component5() {
        return this.dataDir;
    }

    public final String component6() {
        return this.dictDir;
    }

    public final float component7() {
        return this.noiseScale;
    }

    public final float component8() {
        return this.lengthScale;
    }

    public final OfflineTtsMatchaModelConfig copy(String str, String str2, String str3, String str4, String str5, String str6, float f, float f2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new OfflineTtsMatchaModelConfig(str, str2, str3, str4, str5, str6, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsMatchaModelConfig)) {
            return false;
        }
        OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig = (OfflineTtsMatchaModelConfig) obj;
        return nc2.a(this.acousticModel, offlineTtsMatchaModelConfig.acousticModel) && nc2.a(this.vocoder, offlineTtsMatchaModelConfig.vocoder) && nc2.a(this.lexicon, offlineTtsMatchaModelConfig.lexicon) && nc2.a(this.tokens, offlineTtsMatchaModelConfig.tokens) && nc2.a(this.dataDir, offlineTtsMatchaModelConfig.dataDir) && nc2.a(this.dictDir, offlineTtsMatchaModelConfig.dictDir) && Float.compare(this.noiseScale, offlineTtsMatchaModelConfig.noiseScale) == 0 && Float.compare(this.lengthScale, offlineTtsMatchaModelConfig.lengthScale) == 0;
    }

    public final String getAcousticModel() {
        return this.acousticModel;
    }

    public final String getDataDir() {
        return this.dataDir;
    }

    public final String getDictDir() {
        return this.dictDir;
    }

    public final float getLengthScale() {
        return this.lengthScale;
    }

    public final String getLexicon() {
        return this.lexicon;
    }

    public final float getNoiseScale() {
        return this.noiseScale;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public final String getVocoder() {
        return this.vocoder;
    }

    public int hashCode() {
        return (((((((((((((this.acousticModel.hashCode() * 31) + this.vocoder.hashCode()) * 31) + this.lexicon.hashCode()) * 31) + this.tokens.hashCode()) * 31) + this.dataDir.hashCode()) * 31) + this.dictDir.hashCode()) * 31) + Float.hashCode(this.noiseScale)) * 31) + Float.hashCode(this.lengthScale);
    }

    public final void setAcousticModel(String str) {
        str.getClass();
        this.acousticModel = str;
    }

    public final void setDataDir(String str) {
        str.getClass();
        this.dataDir = str;
    }

    public final void setDictDir(String str) {
        str.getClass();
        this.dictDir = str;
    }

    public final void setLengthScale(float f) {
        this.lengthScale = f;
    }

    public final void setLexicon(String str) {
        str.getClass();
        this.lexicon = str;
    }

    public final void setNoiseScale(float f) {
        this.noiseScale = f;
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
        return "OfflineTtsMatchaModelConfig(acousticModel=" + this.acousticModel + ", vocoder=" + this.vocoder + ", lexicon=" + this.lexicon + ", tokens=" + this.tokens + ", dataDir=" + this.dataDir + ", dictDir=" + this.dictDir + ", noiseScale=" + this.noiseScale + ", lengthScale=" + this.lengthScale + ')';
    }

    public OfflineTtsMatchaModelConfig(String str, String str2, String str3, String str4, String str5, String str6, float f, float f2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.acousticModel = str;
        this.vocoder = str2;
        this.lexicon = str3;
        this.tokens = str4;
        this.dataDir = str5;
        this.dictDir = str6;
        this.noiseScale = f;
        this.lengthScale = f2;
    }

    public OfflineTtsMatchaModelConfig() {
        this(null, null, null, null, null, null, 0.0f, 0.0f, 255, null);
    }
}
