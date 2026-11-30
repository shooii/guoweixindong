package defpackage;

import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ck6 extends d03 implements dn {
    public static final en l = new en$a().a();
    public final boolean g;
    public final en h;
    public final nf7 i;
    public int j;
    public boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck6(en enVar, nw6 nw6Var, Executor executor, se7 se7Var, yz2 yz2Var) {
        super(nw6Var, executor);
        enVar.b();
        this.h = enVar;
        boolean zF = v06.f();
        this.g = zF;
        j77 j77Var = new j77();
        j77Var.i(v06.c(enVar));
        m77 m77VarJ = j77Var.j();
        x67 x67Var = new x67();
        x67Var.e(zF ? u67.TYPE_THICK : u67.TYPE_THIN);
        x67Var.g(m77VarJ);
        se7Var.d(ve7.e(x67Var, 1), w67.ON_DEVICE_BARCODE_CREATE);
        this.i = null;
    }

    public static /* bridge */ /* synthetic */ en l() {
        return l;
    }

    public final kw4 S(kw4 kw4Var, int i, int i2) {
        return kw4Var.m(new kd6(this, i, i2));
    }

    @Override // defpackage.en3
    public final uh1[] a() {
        return this.g ? fn3.a : new uh1[]{fn3.b};
    }

    @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable, defpackage.dn
    public final synchronized void close() {
        super.close();
    }

    @Override // defpackage.dn
    public final kw4 f(p92 p92Var) {
        return S(super.b(p92Var), p92Var.j(), p92Var.f());
    }

    public final /* synthetic */ kw4 k(int i, int i2, List list) {
        return sw4.d(list);
    }
}
