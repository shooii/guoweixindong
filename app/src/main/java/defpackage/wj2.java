package defpackage;

import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wj2 implements mv {
    public final long a;
    public final TreeSet b = new TreeSet(new vj2());
    public long c;

    public wj2(long j) {
        this.a = j;
    }

    public static /* synthetic */ int g(rv rvVar, rv rvVar2) {
        return h(rvVar, rvVar2);
    }

    public static int h(rv rvVar, rv rvVar2) {
        long j = rvVar.f;
        long j2 = rvVar2.f;
        if (j - j2 == 0) {
            return rvVar.a(rvVar2);
        }
        return j < j2 ? -1 : 1;
    }

    @Override // defpackage.mv
    public void a(hv hvVar, String str, long j, long j2) {
        if (j2 != -1) {
            i(hvVar, j2);
        }
    }

    @Override // defpackage.mv
    public boolean b() {
        return true;
    }

    @Override // defpackage.hv$b
    public void c(hv hvVar, rv rvVar) {
        this.b.remove(rvVar);
        this.c -= rvVar.c;
    }

    @Override // defpackage.hv$b
    public void d(hv hvVar, rv rvVar, rv rvVar2) {
        c(hvVar, rvVar);
        e(hvVar, rvVar2);
    }

    @Override // defpackage.hv$b
    public void e(hv hvVar, rv rvVar) {
        this.b.add(rvVar);
        this.c += rvVar.c;
        i(hvVar, 0L);
    }

    public final void i(hv hvVar, long j) {
        while (this.c + j > this.a && !this.b.isEmpty()) {
            hvVar.e((rv) this.b.first());
        }
    }

    @Override // defpackage.mv
    public void f() {
    }
}
