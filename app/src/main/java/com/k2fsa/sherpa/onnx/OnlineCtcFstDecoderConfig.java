package com.k2fsa.sherpa.onnx;

import com.tencent.trtc.hardwareearmonitor.honor.HonorResultCode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineCtcFstDecoderConfig {
    private String graph;
    private int maxActive;

    public /* synthetic */ OnlineCtcFstDecoderConfig(String str, int i, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? HonorResultCode.AUDIO_PLAY_SERVICE_SUCCESS : i);
    }

    public static /* synthetic */ OnlineCtcFstDecoderConfig copy$default(OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onlineCtcFstDecoderConfig.graph;
        }
        if ((i2 & 2) != 0) {
            i = onlineCtcFstDecoderConfig.maxActive;
        }
        return onlineCtcFstDecoderConfig.copy(str, i);
    }

    public final String component1() {
        return this.graph;
    }

    public final int component2() {
        return this.maxActive;
    }

    public final OnlineCtcFstDecoderConfig copy(String str, int i) {
        str.getClass();
        return new OnlineCtcFstDecoderConfig(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineCtcFstDecoderConfig)) {
            return false;
        }
        OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig = (OnlineCtcFstDecoderConfig) obj;
        return nc2.a(this.graph, onlineCtcFstDecoderConfig.graph) && this.maxActive == onlineCtcFstDecoderConfig.maxActive;
    }

    public final String getGraph() {
        return this.graph;
    }

    public final int getMaxActive() {
        return this.maxActive;
    }

    public int hashCode() {
        return (this.graph.hashCode() * 31) + Integer.hashCode(this.maxActive);
    }

    public final void setGraph(String str) {
        str.getClass();
        this.graph = str;
    }

    public final void setMaxActive(int i) {
        this.maxActive = i;
    }

    public String toString() {
        return "OnlineCtcFstDecoderConfig(graph=" + this.graph + ", maxActive=" + this.maxActive + ')';
    }

    public OnlineCtcFstDecoderConfig(String str, int i) {
        str.getClass();
        this.graph = str;
        this.maxActive = i;
    }

    public OnlineCtcFstDecoderConfig() {
        this(null, 0, 3, null);
    }
}
