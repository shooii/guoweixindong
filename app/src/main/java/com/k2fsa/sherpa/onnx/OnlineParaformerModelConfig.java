package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineParaformerModelConfig {
    private String decoder;
    private String encoder;

    public /* synthetic */ OnlineParaformerModelConfig(String str, String str2, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ OnlineParaformerModelConfig copy$default(OnlineParaformerModelConfig onlineParaformerModelConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onlineParaformerModelConfig.encoder;
        }
        if ((i & 2) != 0) {
            str2 = onlineParaformerModelConfig.decoder;
        }
        return onlineParaformerModelConfig.copy(str, str2);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final OnlineParaformerModelConfig copy(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new OnlineParaformerModelConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineParaformerModelConfig)) {
            return false;
        }
        OnlineParaformerModelConfig onlineParaformerModelConfig = (OnlineParaformerModelConfig) obj;
        return nc2.a(this.encoder, onlineParaformerModelConfig.encoder) && nc2.a(this.decoder, onlineParaformerModelConfig.decoder);
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public int hashCode() {
        return (this.encoder.hashCode() * 31) + this.decoder.hashCode();
    }

    public final void setDecoder(String str) {
        str.getClass();
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        str.getClass();
        this.encoder = str;
    }

    public String toString() {
        return "OnlineParaformerModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ')';
    }

    public OnlineParaformerModelConfig(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.encoder = str;
        this.decoder = str2;
    }

    public OnlineParaformerModelConfig() {
        this(null, null, 3, null);
    }
}
