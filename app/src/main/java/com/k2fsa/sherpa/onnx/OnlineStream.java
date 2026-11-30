package com.k2fsa.sherpa.onnx;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineStream {
    public static final OnlineStream$Companion Companion = new OnlineStream$Companion(null);
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public /* synthetic */ OnlineStream(long j, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? 0L : j);
    }

    private final native void acceptWaveform(long j, float[] fArr, int i);

    private final native void delete(long j);

    private final native String getOption(long j, String str);

    private final native void inputFinished(long j);

    private final native void setOption(long j, String str, String str2);

    public final void acceptWaveform(float[] fArr, int i) {
        fArr.getClass();
        acceptWaveform(this.ptr, fArr, i);
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final String getOption(String str) {
        str.getClass();
        return getOption(this.ptr, str);
    }

    public final long getPtr() {
        return this.ptr;
    }

    public final void inputFinished() {
        inputFinished(this.ptr);
    }

    public final void release() {
        finalize();
    }

    public final void setOption(String str, String str2) {
        str.getClass();
        str2.getClass();
        setOption(this.ptr, str, str2);
    }

    public final void setPtr(long j) {
        this.ptr = j;
    }

    public final void use(Function1 function1) {
        function1.getClass();
        try {
            function1.invoke(this);
        } finally {
            release();
        }
    }

    public OnlineStream(long j) {
        this.ptr = j;
    }

    public OnlineStream() {
        this(0L, 1, null);
    }
}
