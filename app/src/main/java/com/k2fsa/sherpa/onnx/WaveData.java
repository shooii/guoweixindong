package com.k2fsa.sherpa.onnx;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class WaveData {
    private final int sampleRate;
    private final float[] samples;

    public WaveData(float[] fArr, int i) {
        fArr.getClass();
        this.samples = fArr;
        this.sampleRate = i;
    }

    public static /* synthetic */ WaveData copy$default(WaveData waveData, float[] fArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fArr = waveData.samples;
        }
        if ((i2 & 2) != 0) {
            i = waveData.sampleRate;
        }
        return waveData.copy(fArr, i);
    }

    public final float[] component1() {
        return this.samples;
    }

    public final int component2() {
        return this.sampleRate;
    }

    public final WaveData copy(float[] fArr, int i) {
        fArr.getClass();
        return new WaveData(fArr, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!nc2.a(WaveData.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        WaveData waveData = (WaveData) obj;
        return Arrays.equals(this.samples, waveData.samples) && this.sampleRate == waveData.sampleRate;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final float[] getSamples() {
        return this.samples;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.samples) * 31) + this.sampleRate;
    }

    public String toString() {
        return "WaveData(samples=" + Arrays.toString(this.samples) + ", sampleRate=" + this.sampleRate + ')';
    }
}
