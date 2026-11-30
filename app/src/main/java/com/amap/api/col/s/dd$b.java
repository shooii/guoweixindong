package com.amap.api.col.s;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dd$b implements Closeable {
    final /* synthetic */ dd a;
    private final String b;
    private final long c;
    private final InputStream[] d;
    private final long[] e;

    private dd$b(dd ddVar, String str, long j, InputStream[] inputStreamArr, long[] jArr) {
        this.a = ddVar;
        this.b = str;
        this.c = j;
        this.d = inputStreamArr;
        this.e = jArr;
    }

    public final InputStream a() {
        return this.d[0];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (InputStream inputStream : this.d) {
            dd.a(inputStream);
        }
    }

    public /* synthetic */ dd$b(dd ddVar, String str, long j, InputStream[] inputStreamArr, long[] jArr, byte b) {
        this(ddVar, str, j, inputStreamArr, jArr);
    }
}
