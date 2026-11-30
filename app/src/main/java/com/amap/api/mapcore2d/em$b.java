package com.amap.api.mapcore2d;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class em$b implements Closeable {
    final /* synthetic */ em a;
    private final String b;
    private final long c;
    private final InputStream[] d;
    private final long[] e;

    private em$b(em emVar, String str, long j, InputStream[] inputStreamArr, long[] jArr) {
        this.a = emVar;
        this.b = str;
        this.c = j;
        this.d = inputStreamArr;
        this.e = jArr;
    }

    public InputStream a(int i) {
        return this.d[i];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        for (InputStream inputStream : this.d) {
            ep.a(inputStream);
        }
    }

    public /* synthetic */ em$b(em emVar, String str, long j, InputStream[] inputStreamArr, long[] jArr, em$1 em_1) {
        this(emVar, str, j, inputStreamArr, jArr);
    }
}
