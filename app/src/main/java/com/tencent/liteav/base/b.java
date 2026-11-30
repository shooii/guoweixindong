package com.tencent.liteav.base;

import android.os.StrictMode;
import android.os.StrictMode$ThreadPolicy;
import android.os.StrictMode$VmPolicy;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b implements Closeable {
    private final StrictMode$ThreadPolicy a;
    private final StrictMode$VmPolicy b;

    private b(StrictMode$ThreadPolicy strictMode$ThreadPolicy) {
        this.a = strictMode$ThreadPolicy;
        this.b = null;
    }

    public static b a() {
        return new b(StrictMode.allowThreadDiskWrites(), (byte) 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        StrictMode$ThreadPolicy strictMode$ThreadPolicy = this.a;
        if (strictMode$ThreadPolicy != null) {
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy);
        }
        StrictMode$VmPolicy strictMode$VmPolicy = this.b;
        if (strictMode$VmPolicy != null) {
            StrictMode.setVmPolicy(strictMode$VmPolicy);
        }
    }

    private b(StrictMode$ThreadPolicy strictMode$ThreadPolicy, byte b) {
        this(strictMode$ThreadPolicy);
    }
}
