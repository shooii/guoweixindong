package com.k2fsa.sherpa.onnx;

import defpackage.nc2;
import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OfflineTtsSupertonicModelConfig {
    private String durationPredictor;
    private String textEncoder;
    private String ttsJson;
    private String unicodeIndexer;
    private String vectorEstimator;
    private String vocoder;
    private String voiceStyle;

    public /* synthetic */ OfflineTtsSupertonicModelConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7);
    }

    public static /* synthetic */ OfflineTtsSupertonicModelConfig copy$default(OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineTtsSupertonicModelConfig.durationPredictor;
        }
        if ((i & 2) != 0) {
            str2 = offlineTtsSupertonicModelConfig.textEncoder;
        }
        if ((i & 4) != 0) {
            str3 = offlineTtsSupertonicModelConfig.vectorEstimator;
        }
        if ((i & 8) != 0) {
            str4 = offlineTtsSupertonicModelConfig.vocoder;
        }
        if ((i & 16) != 0) {
            str5 = offlineTtsSupertonicModelConfig.ttsJson;
        }
        if ((i & 32) != 0) {
            str6 = offlineTtsSupertonicModelConfig.unicodeIndexer;
        }
        if ((i & 64) != 0) {
            str7 = offlineTtsSupertonicModelConfig.voiceStyle;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return offlineTtsSupertonicModelConfig.copy(str, str2, str11, str4, str10, str8, str9);
    }

    public final String component1() {
        return this.durationPredictor;
    }

    public final String component2() {
        return this.textEncoder;
    }

    public final String component3() {
        return this.vectorEstimator;
    }

    public final String component4() {
        return this.vocoder;
    }

    public final String component5() {
        return this.ttsJson;
    }

    public final String component6() {
        return this.unicodeIndexer;
    }

    public final String component7() {
        return this.voiceStyle;
    }

    public final OfflineTtsSupertonicModelConfig copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        return new OfflineTtsSupertonicModelConfig(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsSupertonicModelConfig)) {
            return false;
        }
        OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig = (OfflineTtsSupertonicModelConfig) obj;
        return nc2.a(this.durationPredictor, offlineTtsSupertonicModelConfig.durationPredictor) && nc2.a(this.textEncoder, offlineTtsSupertonicModelConfig.textEncoder) && nc2.a(this.vectorEstimator, offlineTtsSupertonicModelConfig.vectorEstimator) && nc2.a(this.vocoder, offlineTtsSupertonicModelConfig.vocoder) && nc2.a(this.ttsJson, offlineTtsSupertonicModelConfig.ttsJson) && nc2.a(this.unicodeIndexer, offlineTtsSupertonicModelConfig.unicodeIndexer) && nc2.a(this.voiceStyle, offlineTtsSupertonicModelConfig.voiceStyle);
    }

    public final String getDurationPredictor() {
        return this.durationPredictor;
    }

    public final String getTextEncoder() {
        return this.textEncoder;
    }

    public final String getTtsJson() {
        return this.ttsJson;
    }

    public final String getUnicodeIndexer() {
        return this.unicodeIndexer;
    }

    public final String getVectorEstimator() {
        return this.vectorEstimator;
    }

    public final String getVocoder() {
        return this.vocoder;
    }

    public final String getVoiceStyle() {
        return this.voiceStyle;
    }

    public int hashCode() {
        return (((((((((((this.durationPredictor.hashCode() * 31) + this.textEncoder.hashCode()) * 31) + this.vectorEstimator.hashCode()) * 31) + this.vocoder.hashCode()) * 31) + this.ttsJson.hashCode()) * 31) + this.unicodeIndexer.hashCode()) * 31) + this.voiceStyle.hashCode();
    }

    public final void setDurationPredictor(String str) {
        str.getClass();
        this.durationPredictor = str;
    }

    public final void setTextEncoder(String str) {
        str.getClass();
        this.textEncoder = str;
    }

    public final void setTtsJson(String str) {
        str.getClass();
        this.ttsJson = str;
    }

    public final void setUnicodeIndexer(String str) {
        str.getClass();
        this.unicodeIndexer = str;
    }

    public final void setVectorEstimator(String str) {
        str.getClass();
        this.vectorEstimator = str;
    }

    public final void setVocoder(String str) {
        str.getClass();
        this.vocoder = str;
    }

    public final void setVoiceStyle(String str) {
        str.getClass();
        this.voiceStyle = str;
    }

    public String toString() {
        return "OfflineTtsSupertonicModelConfig(durationPredictor=" + this.durationPredictor + ", textEncoder=" + this.textEncoder + ", vectorEstimator=" + this.vectorEstimator + ", vocoder=" + this.vocoder + ", ttsJson=" + this.ttsJson + ", unicodeIndexer=" + this.unicodeIndexer + ", voiceStyle=" + this.voiceStyle + ')';
    }

    public OfflineTtsSupertonicModelConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        this.durationPredictor = str;
        this.textEncoder = str2;
        this.vectorEstimator = str3;
        this.vocoder = str4;
        this.ttsJson = str5;
        this.unicodeIndexer = str6;
        this.voiceStyle = str7;
    }

    public OfflineTtsSupertonicModelConfig() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
