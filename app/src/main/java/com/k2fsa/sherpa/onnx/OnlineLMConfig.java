package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineLMConfig {
    private String model;
    private float scale;

    public /* synthetic */ OnlineLMConfig(String str, float f, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.5f : f);
    }

    public static /* synthetic */ OnlineLMConfig copy$default(OnlineLMConfig onlineLMConfig, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onlineLMConfig.model;
        }
        if ((i & 2) != 0) {
            f = onlineLMConfig.scale;
        }
        return onlineLMConfig.copy(str, f);
    }

    public final String component1() {
        return this.model;
    }

    public final float component2() {
        return this.scale;
    }

    public final OnlineLMConfig copy(String str, float f) {
        str.getClass();
        return new OnlineLMConfig(str, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineLMConfig)) {
            return false;
        }
        OnlineLMConfig onlineLMConfig = (OnlineLMConfig) obj;
        return nc2.a(this.model, onlineLMConfig.model) && Float.compare(this.scale, onlineLMConfig.scale) == 0;
    }

    public final String getModel() {
        return this.model;
    }

    public final float getScale() {
        return this.scale;
    }

    public int hashCode() {
        return (this.model.hashCode() * 31) + Float.hashCode(this.scale);
    }

    public final void setModel(String str) {
        str.getClass();
        this.model = str;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public String toString() {
        return "OnlineLMConfig(model=" + this.model + ", scale=" + this.scale + ')';
    }

    public OnlineLMConfig(String str, float f) {
        str.getClass();
        this.model = str;
        this.scale = f;
    }

    public OnlineLMConfig() {
        this(null, 0.0f, 3, null);
    }
}
