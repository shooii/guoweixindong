package androidx.camera.core;

import android.view.Surface;
import defpackage.ab4;
import defpackage.bb4;
import defpackage.n72;
import defpackage.n72$a;
import defpackage.pi4;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e implements n72 {
    public final n72 d;
    public final Surface e;
    public b$a f;
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public final b$a g = new bb4(this);

    public e(n72 n72Var) {
        this.d = n72Var;
        this.e = n72Var.getSurface();
    }

    public static /* synthetic */ void a(e eVar, n72$a n72_a, n72 n72Var) {
        eVar.getClass();
        n72_a.a(eVar);
    }

    public static /* synthetic */ void h(e eVar, c cVar) {
        b$a b_a;
        synchronized (eVar.a) {
            try {
                int i = eVar.b - 1;
                eVar.b = i;
                if (eVar.c && i == 0) {
                    eVar.close();
                }
                b_a = eVar.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (b_a != null) {
            b_a.a(cVar);
        }
    }

    @Override // defpackage.n72
    public c b() {
        c cVarL;
        synchronized (this.a) {
            cVarL = l(this.d.b());
        }
        return cVarL;
    }

    @Override // defpackage.n72
    public int c() {
        int iC;
        synchronized (this.a) {
            iC = this.d.c();
        }
        return iC;
    }

    @Override // defpackage.n72
    public void close() {
        synchronized (this.a) {
            try {
                Surface surface = this.e;
                if (surface != null) {
                    surface.release();
                }
                this.d.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.n72
    public void d() {
        synchronized (this.a) {
            this.d.d();
        }
    }

    @Override // defpackage.n72
    public int e() {
        int iE;
        synchronized (this.a) {
            iE = this.d.e();
        }
        return iE;
    }

    @Override // defpackage.n72
    public void f(n72$a n72_a, Executor executor) {
        synchronized (this.a) {
            this.d.f(new ab4(this, n72_a), executor);
        }
    }

    @Override // defpackage.n72
    public c g() {
        c cVarL;
        synchronized (this.a) {
            cVarL = l(this.d.g());
        }
        return cVarL;
    }

    @Override // defpackage.n72
    public int getHeight() {
        int height;
        synchronized (this.a) {
            height = this.d.getHeight();
        }
        return height;
    }

    @Override // defpackage.n72
    public Surface getSurface() {
        Surface surface;
        synchronized (this.a) {
            surface = this.d.getSurface();
        }
        return surface;
    }

    @Override // defpackage.n72
    public int getWidth() {
        int width;
        synchronized (this.a) {
            width = this.d.getWidth();
        }
        return width;
    }

    public int i() {
        int iE;
        synchronized (this.a) {
            iE = this.d.e() - this.b;
        }
        return iE;
    }

    public void j() {
        synchronized (this.a) {
            try {
                this.c = true;
                this.d.d();
                if (this.b == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(b$a b_a) {
        synchronized (this.a) {
            this.f = b_a;
        }
    }

    public final c l(c cVar) {
        if (cVar == null) {
            return null;
        }
        this.b++;
        pi4 pi4Var = new pi4(cVar);
        pi4Var.a(this.g);
        return pi4Var;
    }
}
