package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class kz4 {
    public final long a;
    public final TimeUnit b;
    public final zc4 c;

    public kz4(long j, TimeUnit timeUnit, zc4 zc4Var) {
        this.a = j;
        this.b = timeUnit;
        this.c = zc4Var;
    }

    public String toString() {
        return "{value=" + this.a + ", timeUnit=" + this.b + '}';
    }
}
