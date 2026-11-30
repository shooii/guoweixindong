package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p45 implements wp4 {
    public final k45 a;
    public final long[] b;
    public final Map c;
    public final Map d;
    public final Map e;

    public p45(k45 k45Var, Map map, Map map2, Map map3) {
        this.a = k45Var;
        this.d = map2;
        this.e = map3;
        this.c = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.b = k45Var.j();
    }

    @Override // defpackage.wp4
    public int a(long j) {
        int iD = f85.d(this.b, j, false, false);
        if (iD < this.b.length) {
            return iD;
        }
        return -1;
    }

    @Override // defpackage.wp4
    public List b(long j) {
        return this.a.h(j, this.c, this.d, this.e);
    }

    @Override // defpackage.wp4
    public long c(int i) {
        return this.b[i];
    }

    @Override // defpackage.wp4
    public int d() {
        return this.b.length;
    }
}
