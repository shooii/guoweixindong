package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpokenLanguageIdentificationWhisperConfig {
    private String decoder;
    private String encoder;
    private int tailPaddings;

    public /* synthetic */ SpokenLanguageIdentificationWhisperConfig(String str, String str2, int i, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? -1 : i);
    }

    public static /* synthetic */ SpokenLanguageIdentificationWhisperConfig copy$default(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = spokenLanguageIdentificationWhisperConfig.encoder;
        }
        if ((i2 & 2) != 0) {
            str2 = spokenLanguageIdentificationWhisperConfig.decoder;
        }
        if ((i2 & 4) != 0) {
            i = spokenLanguageIdentificationWhisperConfig.tailPaddings;
        }
        return spokenLanguageIdentificationWhisperConfig.copy(str, str2, i);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final int component3() {
        return this.tailPaddings;
    }

    public final SpokenLanguageIdentificationWhisperConfig copy(String str, String str2, int i) {
        str.getClass();
        str2.getClass();
        return new SpokenLanguageIdentificationWhisperConfig(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpokenLanguageIdentificationWhisperConfig)) {
            return false;
        }
        SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig = (SpokenLanguageIdentificationWhisperConfig) obj;
        return nc2.a(this.encoder, spokenLanguageIdentificationWhisperConfig.encoder) && nc2.a(this.decoder, spokenLanguageIdentificationWhisperConfig.decoder) && this.tailPaddings == spokenLanguageIdentificationWhisperConfig.tailPaddings;
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final int getTailPaddings() {
        return this.tailPaddings;
    }

    public int hashCode() {
        return (((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + Integer.hashCode(this.tailPaddings);
    }

    public final void setDecoder(String str) {
        str.getClass();
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        str.getClass();
        this.encoder = str;
    }

    public final void setTailPaddings(int i) {
        this.tailPaddings = i;
    }

    public String toString() {
        return "SpokenLanguageIdentificationWhisperConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", tailPaddings=" + this.tailPaddings + ')';
    }

    public SpokenLanguageIdentificationWhisperConfig(String str, String str2, int i) {
        str.getClass();
        str2.getClass();
        this.encoder = str;
        this.decoder = str2;
        this.tailPaddings = i;
    }

    public SpokenLanguageIdentificationWhisperConfig() {
        this(null, null, 0, 7, null);
    }
}
