package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineTransducerModelConfig {
    private String decoder;
    private String encoder;
    private String joiner;
    private QnnConfig qnnConfig;

    public /* synthetic */ OfflineTransducerModelConfig(String str, String str2, String str3, QnnConfig qnnConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? new QnnConfig(null, null, null, 7, null) : qnnConfig);
    }

    public static /* synthetic */ OfflineTransducerModelConfig copy$default(OfflineTransducerModelConfig offlineTransducerModelConfig, String str, String str2, String str3, QnnConfig qnnConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineTransducerModelConfig.encoder;
        }
        if ((i & 2) != 0) {
            str2 = offlineTransducerModelConfig.decoder;
        }
        if ((i & 4) != 0) {
            str3 = offlineTransducerModelConfig.joiner;
        }
        if ((i & 8) != 0) {
            qnnConfig = offlineTransducerModelConfig.qnnConfig;
        }
        return offlineTransducerModelConfig.copy(str, str2, str3, qnnConfig);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final String component3() {
        return this.joiner;
    }

    public final QnnConfig component4() {
        return this.qnnConfig;
    }

    public final OfflineTransducerModelConfig copy(String str, String str2, String str3, QnnConfig qnnConfig) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        qnnConfig.getClass();
        return new OfflineTransducerModelConfig(str, str2, str3, qnnConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTransducerModelConfig)) {
            return false;
        }
        OfflineTransducerModelConfig offlineTransducerModelConfig = (OfflineTransducerModelConfig) obj;
        return nc2.a(this.encoder, offlineTransducerModelConfig.encoder) && nc2.a(this.decoder, offlineTransducerModelConfig.decoder) && nc2.a(this.joiner, offlineTransducerModelConfig.joiner) && nc2.a(this.qnnConfig, offlineTransducerModelConfig.qnnConfig);
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getJoiner() {
        return this.joiner;
    }

    public final QnnConfig getQnnConfig() {
        return this.qnnConfig;
    }

    public int hashCode() {
        return (((((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + this.joiner.hashCode()) * 31) + this.qnnConfig.hashCode();
    }

    public final void setDecoder(String str) {
        str.getClass();
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        str.getClass();
        this.encoder = str;
    }

    public final void setJoiner(String str) {
        str.getClass();
        this.joiner = str;
    }

    public final void setQnnConfig(QnnConfig qnnConfig) {
        qnnConfig.getClass();
        this.qnnConfig = qnnConfig;
    }

    public String toString() {
        return "OfflineTransducerModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", joiner=" + this.joiner + ", qnnConfig=" + this.qnnConfig + ')';
    }

    public OfflineTransducerModelConfig(String str, String str2, String str3, QnnConfig qnnConfig) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        qnnConfig.getClass();
        this.encoder = str;
        this.decoder = str2;
        this.joiner = str3;
        this.qnnConfig = qnnConfig;
    }

    public OfflineTransducerModelConfig() {
        this(null, null, null, null, 15, null);
    }
}
