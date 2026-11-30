package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lt4 {
    public final ht4 a;
    public final b50 b;
    public lt4$c c;
    public lt4$b d;

    public lt4(b50 b50Var, ht4 ht4Var) {
        this.b = b50Var;
        this.a = ht4Var;
    }

    public static /* synthetic */ void a(lt4 lt4Var, at4 at4Var, Map$Entry map$Entry) {
        lt4Var.d(at4Var, map$Entry);
    }

    public static /* synthetic */ void b(Map map, wt4$h wt4_h) {
        for (Map$Entry map$Entry : map.entrySet()) {
            int iB = wt4_h.b() - ((eo3) map$Entry.getKey()).c();
            if (((eo3) map$Entry.getKey()).g()) {
                iB = -iB;
            }
            ((at4) map$Entry.getValue()).y(t25.u(iB), -1);
        }
    }

    public static /* synthetic */ void c(lt4 lt4Var) {
        lt4$c lt4_c = lt4Var.c;
        if (lt4_c != null) {
            Iterator it = lt4_c.values().iterator();
            while (it.hasNext()) {
                ((at4) it.next()).i();
            }
        }
    }

    public final void d(at4 at4Var, Map$Entry map$Entry) {
        at4 at4Var2 = (at4) map$Entry.getValue();
        vw1.j(at4Var2.j(((eo3) map$Entry.getKey()).b(), ct4$a.f(at4Var.r().f(), ((eo3) map$Entry.getKey()).a(), at4Var.t() ? this.b : null, ((eo3) map$Entry.getKey()).c(), ((eo3) map$Entry.getKey()).g()), null), new lt4$a(this, at4Var2), b70.c());
    }

    public ht4 e() {
        return this.a;
    }

    public void f() {
        this.a.release();
        wy4.e(new kt4(this));
    }

    public final void g(at4 at4Var, Map map) {
        for (Map$Entry map$Entry : map.entrySet()) {
            d(at4Var, map$Entry);
            ((at4) map$Entry.getValue()).e(new it4(this, at4Var, map$Entry));
        }
    }

    public final void h(at4 at4Var) {
        try {
            this.a.c(at4Var.k(this.b));
        } catch (wx3 e) {
            wn2.d("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e);
        }
    }

    public void i(at4 at4Var, Map map) {
        at4Var.f(new jt4(map));
    }

    public lt4$c j(lt4$b lt4_b) {
        wy4.b();
        this.d = lt4_b;
        this.c = new lt4$c();
        at4 at4VarB = lt4_b.b();
        for (eo3 eo3Var : lt4_b.a()) {
            this.c.put(eo3Var, k(at4VarB, eo3Var));
        }
        h(at4VarB);
        g(at4VarB, this.c);
        i(at4VarB, this.c);
        return this.c;
    }

    public final at4 k(at4 at4Var, eo3 eo3Var) {
        Rect rectP;
        Rect rectA = eo3Var.a();
        int iC = eo3Var.c();
        boolean zG = eo3Var.g();
        Matrix matrix = new Matrix(at4Var.q());
        Matrix matrixE = t25.e(new RectF(rectA), t25.r(eo3Var.d()), iC, zG);
        matrix.postConcat(matrixE);
        hw3.a(t25.j(t25.f(rectA, iC), eo3Var.d()));
        if (eo3Var.j()) {
            hw3.b(eo3Var.a().contains(at4Var.n()), String.format("Output crop rect %s must contain input crop rect %s", eo3Var.a(), at4Var.n()));
            rectP = new Rect();
            RectF rectF = new RectF(at4Var.n());
            matrixE.mapRect(rectF);
            rectF.round(rectP);
        } else {
            rectP = t25.p(eo3Var.d());
        }
        Rect rect = rectP;
        return new at4(eo3Var.e(), eo3Var.b(), at4Var.r().i().f(eo3Var.d()).a(), matrix, false, rect, at4Var.p() - iC, -1, at4Var.v() != zG);
    }
}
