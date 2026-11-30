package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpeakerEmbeddingManager {
    public static final SpeakerEmbeddingManager$Companion Companion = new SpeakerEmbeddingManager$Companion(null);
    private final int dim;
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public SpeakerEmbeddingManager(int i) {
        this.dim = i;
        this.ptr = create(i);
    }

    private final native boolean add(long j, String str, float[] fArr);

    private final native boolean addList(long j, String str, float[][] fArr);

    private final native String[] allSpeakerNames(long j);

    private final native boolean contains(long j, String str);

    private final native long create(int i);

    private final native void delete(long j);

    private final native int numSpeakers(long j);

    private final native boolean remove(long j, String str);

    private final native String search(long j, float[] fArr, float f);

    private final native boolean verify(long j, String str, float[] fArr, float f);

    public final boolean add(String str, float[] fArr) {
        str.getClass();
        fArr.getClass();
        return add(this.ptr, str, fArr);
    }

    public final String[] allSpeakerNames() {
        return allSpeakerNames(this.ptr);
    }

    public final boolean contains(String str) {
        str.getClass();
        return contains(this.ptr, str);
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final int getDim() {
        return this.dim;
    }

    public final int numSpeakers() {
        return numSpeakers(this.ptr);
    }

    public final void release() {
        finalize();
    }

    public final boolean remove(String str) {
        str.getClass();
        return remove(this.ptr, str);
    }

    public final String search(float[] fArr, float f) {
        fArr.getClass();
        return search(this.ptr, fArr, f);
    }

    public final boolean verify(String str, float[] fArr, float f) {
        str.getClass();
        fArr.getClass();
        return verify(this.ptr, str, fArr, f);
    }

    public final boolean add(String str, float[][] fArr) {
        str.getClass();
        fArr.getClass();
        return addList(this.ptr, str, fArr);
    }
}
