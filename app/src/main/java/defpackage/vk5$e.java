package defpackage;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vk5$e implements Closeable {
    public final String a;
    public final long b;
    public final InputStream[] c;
    public final long[] d;
    public final /* synthetic */ vk5 e;

    public vk5$e(vk5 vk5Var, String str, long j, InputStream[] inputStreamArr, long[] jArr) {
        this.e = vk5Var;
        this.a = str;
        this.b = j;
        this.c = inputStreamArr;
        this.d = jArr;
    }

    public final InputStream a() {
        return this.c[0];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (InputStream inputStream : this.c) {
            vk5.R(inputStream);
        }
    }

    public /* synthetic */ vk5$e(vk5 vk5Var, String str, long j, InputStream[] inputStreamArr, long[] jArr, byte b) {
        this(vk5Var, str, j, inputStreamArr, jArr);
    }
}
