package defpackage;

import androidx.camera.core.b$a;
import androidx.camera.core.c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wv4 implements sv4, b$a, cw4$a {
    public final l62 b;
    public z62 c;
    public k64 d;
    public final List e;
    public final Deque a = new ArrayDeque();
    public boolean f = false;

    public wv4(l62 l62Var) {
        wy4.b();
        this.b = l62Var;
        this.e = new ArrayList();
    }

    public static /* synthetic */ void f(wv4 wv4Var, k64 k64Var) {
        wv4Var.e.remove(k64Var);
    }

    public static /* synthetic */ void g(wv4 wv4Var) {
        wv4Var.d = null;
        wv4Var.i();
    }

    @Override // androidx.camera.core.b$a
    public void a(c cVar) {
        b70.c().execute(new tv4(this));
    }

    @Override // defpackage.sv4
    public void b() {
        wy4.b();
        m62 m62Var = new m62(3, "Camera is closed.", null);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((cw4) it.next()).x(m62Var);
        }
        this.a.clear();
        ArrayList arrayList = new ArrayList(this.e);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((k64) obj).l(m62Var);
        }
    }

    @Override // defpackage.sv4
    public void c(cw4 cw4Var) {
        wy4.b();
        this.a.offer(cw4Var);
        i();
    }

    @Override // defpackage.sv4
    public void d(z62 z62Var) {
        wy4.b();
        this.c = z62Var;
        z62Var.k(this);
    }

    @Override // defpackage.cw4$a
    public void e(cw4 cw4Var) {
        wy4.b();
        wn2.a("TakePictureManagerImpl", "Add a new request for retrying.");
        this.a.addFirst(cw4Var);
        i();
    }

    public boolean h() {
        return this.d != null;
    }

    public void i() {
        cw4 cw4Var;
        wy4.b();
        if (h() || this.f || this.c.h() == 0 || (cw4Var = (cw4) this.a.poll()) == null) {
            return;
        }
        k64 k64Var = new k64(cw4Var, this);
        k(k64Var);
        fp3 fp3VarE = this.c.e(cw4Var, k64Var, k64Var.o());
        z50 z50Var = (z50) fp3VarE.a;
        Objects.requireNonNull(z50Var);
        hy3 hy3Var = (hy3) fp3VarE.b;
        Objects.requireNonNull(hy3Var);
        this.c.m(hy3Var);
        k64Var.s(j(z50Var));
    }

    public final yl2 j(z50 z50Var) {
        wy4.b();
        this.b.b();
        yl2 yl2VarA = this.b.a(z50Var.a());
        vw1.j(yl2VarA, new wv4$a(this, z50Var), b70.c());
        return yl2VarA;
    }

    public final void k(k64 k64Var) {
        hw3.i(!h());
        this.d = k64Var;
        k64Var.o().a(new uv4(this), b70.a());
        this.e.add(k64Var);
        k64Var.p().a(new vv4(this, k64Var), b70.a());
    }

    @Override // defpackage.sv4
    public void pause() {
        wy4.b();
        this.f = true;
        k64 k64Var = this.d;
        if (k64Var != null) {
            k64Var.m();
        }
    }

    @Override // defpackage.sv4
    public void resume() {
        wy4.b();
        this.f = false;
        i();
    }
}
