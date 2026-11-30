package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class GeneratedAudio {
    private final int sampleRate;
    private final float[] samples;

    public GeneratedAudio(float[] fArr, int i) {
        fArr.getClass();
        this.samples = fArr;
        this.sampleRate = i;
    }

    private final native boolean saveImpl(String str, float[] fArr, int i);

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final float[] getSamples() {
        return this.samples;
    }

    public final boolean save(String str) {
        str.getClass();
        return saveImpl(str, this.samples, this.sampleRate);
    }
}
