package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineNeMoCtcModelConfig {
    private String model;

    public /* synthetic */ OnlineNeMoCtcModelConfig(String str, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ OnlineNeMoCtcModelConfig copy$default(OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onlineNeMoCtcModelConfig.model;
        }
        return onlineNeMoCtcModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OnlineNeMoCtcModelConfig copy(String str) {
        str.getClass();
        return new OnlineNeMoCtcModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnlineNeMoCtcModelConfig) && nc2.a(this.model, ((OnlineNeMoCtcModelConfig) obj).model);
    }

    public final String getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public final void setModel(String str) {
        str.getClass();
        this.model = str;
    }

    public String toString() {
        return "OnlineNeMoCtcModelConfig(model=" + this.model + ')';
    }

    public OnlineNeMoCtcModelConfig(String str) {
        str.getClass();
        this.model = str;
    }

    public OnlineNeMoCtcModelConfig() {
        this(null, 1, null);
    }
}
