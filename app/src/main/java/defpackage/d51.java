package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d51 {
    public final ht4 a;
    public final b50 b;
    public final b50 c;
    public d51$c d;
    public d51$b e;

    public d51(b50 b50Var, b50 b50Var2, ht4 ht4Var) {
        this.b = b50Var;
        this.c = b50Var2;
        this.a = ht4Var;
    }

    public static /* synthetic */ void a(d51 d51Var) {
        d51$c d51_c = d51Var.d;
        if (d51_c != null) {
            Iterator it = d51_c.values().iterator();
            while (it.hasNext()) {
                ((at4) it.next()).i();
            }
        }
    }

    public static /* synthetic */ void b(d51 d51Var, b50 b50Var, b50 b50Var2, at4 at4Var, at4 at4Var2, Map$Entry map$Entry) {
        d51Var.c(b50Var, b50Var2, at4Var, at4Var2, map$Entry);
    }

    public final void c(b50 b50Var, b50 b50Var2, at4 at4Var, at4 at4Var2, Map$Entry map$Entry) {
        at4 at4Var3 = (at4) map$Entry.getValue();
        Size sizeF = at4Var.r().f();
        Rect rectA = ((p41) map$Entry.getKey()).a().a();
        if (!at4Var.t()) {
            b50Var = null;
        }
        ct4$a ct4_aF = ct4$a.f(sizeF, rectA, b50Var, ((p41) map$Entry.getKey()).a().c(), ((p41) map$Entry.getKey()).a().g());
        Size sizeF2 = at4Var2.r().f();
        Rect rectA2 = ((p41) map$Entry.getKey()).b().a();
        if (!at4Var2.t()) {
            b50Var2 = null;
        }
        vw1.j(at4Var3.j(((p41) map$Entry.getKey()).a().b(), ct4_aF, ct4$a.f(sizeF2, rectA2, b50Var2, ((p41) map$Entry.getKey()).b().c(), ((p41) map$Entry.getKey()).b().g())), new d51$a(this, at4Var3), b70.c());
    }

    public void d() {
        this.a.release();
        wy4.e(new b51(this));
    }

    public final void e(b50 b50Var, b50 b50Var2, at4 at4Var, at4 at4Var2, Map map) {
        for (Map$Entry map$Entry : map.entrySet()) {
            d51 d51Var = this;
            b50 b50Var3 = b50Var;
            b50 b50Var4 = b50Var2;
            at4 at4Var3 = at4Var;
            at4 at4Var4 = at4Var2;
            d51Var.c(b50Var3, b50Var4, at4Var3, at4Var4, map$Entry);
            ((at4) map$Entry.getValue()).e(new c51(d51Var, b50Var3, b50Var4, at4Var3, at4Var4, map$Entry));
            this = d51Var;
            b50Var = b50Var3;
            b50Var2 = b50Var4;
            at4Var = at4Var3;
            at4Var2 = at4Var4;
        }
    }

    public final void f(b50 b50Var, at4 at4Var, Map map, boolean z) {
        try {
            this.a.c(at4Var.l(b50Var, z));
        } catch (wx3 e) {
            wn2.d("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e);
        }
    }

    public d51$c g(d51$b d51_b) {
        wy4.b();
        this.e = d51_b;
        this.d = new d51$c();
        at4 at4VarB = this.e.b();
        at4 at4VarC = this.e.c();
        for (p41 p41Var : this.e.a()) {
            this.d.put(p41Var, h(at4VarB, p41Var.a()));
        }
        f(this.b, at4VarB, this.d, true);
        f(this.c, at4VarC, this.d, false);
        e(this.b, this.c, at4VarB, at4VarC, this.d);
        return this.d;
    }

    public final at4 h(at4 at4Var, eo3 eo3Var) {
        Rect rectA = eo3Var.a();
        int iC = eo3Var.c();
        boolean zG = eo3Var.g();
        Matrix matrix = new Matrix();
        hw3.a(t25.j(t25.f(rectA, iC), eo3Var.d()));
        Rect rectP = t25.p(eo3Var.d());
        return new at4(eo3Var.e(), eo3Var.b(), at4Var.r().i().f(eo3Var.d()).a(), matrix, false, rectP, at4Var.p() - iC, -1, at4Var.v() != zG);
    }
}
