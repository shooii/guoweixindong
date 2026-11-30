package defpackage;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.c;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class w43 implements n72 {
    public final n72 a;
    public hy3 b;

    public w43(n72 n72Var) {
        this.a = n72Var;
    }

    public static /* synthetic */ void a(w43 w43Var, n72$a n72_a, n72 n72Var) {
        w43Var.getClass();
        n72_a.a(w43Var);
    }

    @Override // defpackage.n72
    public c b() {
        return j(this.a.b());
    }

    @Override // defpackage.n72
    public int c() {
        return this.a.c();
    }

    @Override // defpackage.n72
    public void close() {
        this.a.close();
    }

    @Override // defpackage.n72
    public void d() {
        this.a.d();
    }

    @Override // defpackage.n72
    public int e() {
        return this.a.e();
    }

    @Override // defpackage.n72
    public void f(n72$a n72_a, Executor executor) {
        this.a.f(new v43(this, n72_a), executor);
    }

    @Override // defpackage.n72
    public c g() {
        return j(this.a.g());
    }

    @Override // defpackage.n72
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override // defpackage.n72
    public Surface getSurface() {
        return this.a.getSurface();
    }

    @Override // defpackage.n72
    public int getWidth() {
        return this.a.getWidth();
    }

    public void h(hy3 hy3Var) {
        hw3.j(this.b == null, "Pending request should be null");
        this.b = hy3Var;
    }

    public void i() {
        this.b = null;
    }

    public final c j(c cVar) {
        if (cVar == null) {
            return null;
        }
        pv4 pv4VarB = this.b == null ? pv4.b() : pv4.a(new Pair(this.b.j(), this.b.i().get(0)));
        this.b = null;
        return new xf4(cVar, new Size(cVar.getWidth(), cVar.getHeight()), new g30(new xc5(pv4VarB, cVar.L().d())));
    }
}
