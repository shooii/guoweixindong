package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n54$a implements Comparable {
    public long b = -9223372036854775807L;
    public final List a = new ArrayList();

    public int a(n54$a n54_a) {
        return Long.compare(this.b, n54_a.b);
    }

    public void b(long j, op3 op3Var) {
        fw3.d(j != -9223372036854775807L);
        fw3.s(this.a.isEmpty());
        this.b = j;
        this.a.add(op3Var);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return a((n54$a) obj);
    }
}
