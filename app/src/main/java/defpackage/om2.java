package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class om2 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final un0 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    public om2(long j, un0 un0Var, Uri uri, Map map, long j2, long j3, long j4) {
        this.a = j;
        this.b = un0Var;
        this.c = uri;
        this.d = map;
        this.e = j2;
        this.f = j3;
        this.g = j4;
    }

    public static long b() {
        return h.getAndIncrement();
    }

    public om2 a(long j, long j2) {
        return new om2(j, this.b, this.c, this.d, this.e, j2, this.g);
    }

    public om2(long j, un0 un0Var, long j2) {
        this(j, un0Var, un0Var.a, Collections.EMPTY_MAP, j2, 0L, 0L);
    }
}
