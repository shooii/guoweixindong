package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpeechSegment {
    private final float[] samples;
    private final int start;

    public SpeechSegment(int i, float[] fArr) {
        fArr.getClass();
        this.start = i;
        this.samples = fArr;
    }

    public final float[] getSamples() {
        return this.samples;
    }

    public final int getStart() {
        return this.start;
    }
}
