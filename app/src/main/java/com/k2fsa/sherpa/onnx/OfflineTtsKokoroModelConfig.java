package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineTtsKokoroModelConfig {
    private String dataDir;
    private String dictDir;
    private String lang;
    private float lengthScale;
    private String lexicon;
    private String model;
    private String tokens;
    private String voices;

    public /* synthetic */ OfflineTtsKokoroModelConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, float f, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & bc.d) != 0 ? 1.0f : f);
    }

    public static /* synthetic */ OfflineTtsKokoroModelConfig copy$default(OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineTtsKokoroModelConfig.model;
        }
        if ((i & 2) != 0) {
            str2 = offlineTtsKokoroModelConfig.voices;
        }
        if ((i & 4) != 0) {
            str3 = offlineTtsKokoroModelConfig.tokens;
        }
        if ((i & 8) != 0) {
            str4 = offlineTtsKokoroModelConfig.dataDir;
        }
        if ((i & 16) != 0) {
            str5 = offlineTtsKokoroModelConfig.lexicon;
        }
        if ((i & 32) != 0) {
            str6 = offlineTtsKokoroModelConfig.lang;
        }
        if ((i & 64) != 0) {
            str7 = offlineTtsKokoroModelConfig.dictDir;
        }
        if ((i & bc.d) != 0) {
            f = offlineTtsKokoroModelConfig.lengthScale;
        }
        String str8 = str7;
        float f2 = f;
        String str9 = str5;
        String str10 = str6;
        return offlineTtsKokoroModelConfig.copy(str, str2, str3, str4, str9, str10, str8, f2);
    }

    public final String component1() {
        return this.model;
    }

    public final String component2() {
        return this.voices;
    }

    public final String component3() {
        return this.tokens;
    }

    public final String component4() {
        return this.dataDir;
    }

    public final String component5() {
        return this.lexicon;
    }

    public final String component6() {
        return this.lang;
    }

    public final String component7() {
        return this.dictDir;
    }

    public final float component8() {
        return this.lengthScale;
    }

    public final OfflineTtsKokoroModelConfig copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, float f) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        return new OfflineTtsKokoroModelConfig(str, str2, str3, str4, str5, str6, str7, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsKokoroModelConfig)) {
            return false;
        }
        OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig = (OfflineTtsKokoroModelConfig) obj;
        return nc2.a(this.model, offlineTtsKokoroModelConfig.model) && nc2.a(this.voices, offlineTtsKokoroModelConfig.voices) && nc2.a(this.tokens, offlineTtsKokoroModelConfig.tokens) && nc2.a(this.dataDir, offlineTtsKokoroModelConfig.dataDir) && nc2.a(this.lexicon, offlineTtsKokoroModelConfig.lexicon) && nc2.a(this.lang, offlineTtsKokoroModelConfig.lang) && nc2.a(this.dictDir, offlineTtsKokoroModelConfig.dictDir) && Float.compare(this.lengthScale, offlineTtsKokoroModelConfig.lengthScale) == 0;
    }

    public final String getDataDir() {
        return this.dataDir;
    }

    public final String getDictDir() {
        return this.dictDir;
    }

    public final String getLang() {
        return this.lang;
    }

    public final float getLengthScale() {
        return this.lengthScale;
    }

    public final String getLexicon() {
        return this.lexicon;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public final String getVoices() {
        return this.voices;
    }

    public int hashCode() {
        return (((((((((((((this.model.hashCode() * 31) + this.voices.hashCode()) * 31) + this.tokens.hashCode()) * 31) + this.dataDir.hashCode()) * 31) + this.lexicon.hashCode()) * 31) + this.lang.hashCode()) * 31) + this.dictDir.hashCode()) * 31) + Float.hashCode(this.lengthScale);
    }

    public final void setDataDir(String str) {
        str.getClass();
        this.dataDir = str;
    }

    public final void setDictDir(String str) {
        str.getClass();
        this.dictDir = str;
    }

    public final void setLang(String str) {
        str.getClass();
        this.lang = str;
    }

    public final void setLengthScale(float f) {
        this.lengthScale = f;
    }

    public final void setLexicon(String str) {
        str.getClass();
        this.lexicon = str;
    }

    public final void setModel(String str) {
        str.getClass();
        this.model = str;
    }

    public final void setTokens(String str) {
        str.getClass();
        this.tokens = str;
    }

    public final void setVoices(String str) {
        str.getClass();
        this.voices = str;
    }

    public String toString() {
        return "OfflineTtsKokoroModelConfig(model=" + this.model + ", voices=" + this.voices + ", tokens=" + this.tokens + ", dataDir=" + this.dataDir + ", lexicon=" + this.lexicon + ", lang=" + this.lang + ", dictDir=" + this.dictDir + ", lengthScale=" + this.lengthScale + ')';
    }

    public OfflineTtsKokoroModelConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, float f) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        this.model = str;
        this.voices = str2;
        this.tokens = str3;
        this.dataDir = str4;
        this.lexicon = str5;
        this.lang = str6;
        this.dictDir = str7;
        this.lengthScale = f;
    }

    public OfflineTtsKokoroModelConfig() {
        this(null, null, null, null, null, null, null, 0.0f, 255, null);
    }
}
