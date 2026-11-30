package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rx1 {
    public final kx1 a;
    public final Handler b;
    public final List c;
    public final x54 d;
    public final dr e;
    public boolean f;
    public boolean g;
    public boolean h;
    public r54 i;
    public rx1$a j;
    public boolean k;
    public rx1$a l;
    public Bitmap m;
    public u25 n;
    public rx1$a o;
    public int p;
    public int q;
    public int r;

    public rx1(dr drVar, x54 x54Var, kx1 kx1Var, Handler handler, r54 r54Var, u25 u25Var, Bitmap bitmap) {
        this.c = new ArrayList();
        this.d = x54Var;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new rx1$c(this)) : handler;
        this.e = drVar;
        this.b = handler;
        this.i = r54Var;
        this.a = kx1Var;
        o(u25Var, bitmap);
    }

    public static fi2 g() {
        return new j63(Double.valueOf(Math.random()));
    }

    public static r54 i(x54 x54Var, int i, int i2) {
        return x54Var.i().n0(((f64) ((f64) f64.n0(g21.b).l0(true)).e0(true)).U(i, i2));
    }

    public void a() {
        this.c.clear();
        n();
        q();
        rx1$a rx1_a = this.j;
        if (rx1_a != null) {
            this.d.l(rx1_a);
            this.j = null;
        }
        rx1$a rx1_a2 = this.l;
        if (rx1_a2 != null) {
            this.d.l(rx1_a2);
            this.l = null;
        }
        rx1$a rx1_a3 = this.o;
        if (rx1_a3 != null) {
            this.d.l(rx1_a3);
            this.o = null;
        }
        this.a.clear();
        this.k = true;
    }

    public ByteBuffer b() {
        return this.a.e().asReadOnlyBuffer();
    }

    public Bitmap c() {
        rx1$a rx1_a = this.j;
        return rx1_a != null ? rx1_a.h() : this.m;
    }

    public int d() {
        rx1$a rx1_a = this.j;
        if (rx1_a != null) {
            return rx1_a.e;
        }
        return -1;
    }

    public Bitmap e() {
        return this.m;
    }

    public int f() {
        return this.a.c();
    }

    public int h() {
        return this.r;
    }

    public int j() {
        return this.a.i() + this.p;
    }

    public int k() {
        return this.q;
    }

    public final void l() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            cw3.a(this.o == null, "Pending target must be null when starting from the first frame");
            this.a.g();
            this.h = false;
        }
        rx1$a rx1_a = this.o;
        if (rx1_a != null) {
            this.o = null;
            m(rx1_a);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.a.f());
        this.a.b();
        this.l = new rx1$a(this.b, this.a.h(), jUptimeMillis);
        this.i.n0(f64.o0(g())).D0(this.a).v0(this.l);
    }

    public void m(rx1$a rx1_a) {
        this.g = false;
        if (this.k) {
            this.b.obtainMessage(2, rx1_a).sendToTarget();
            return;
        }
        if (!this.f) {
            if (this.h) {
                this.b.obtainMessage(2, rx1_a).sendToTarget();
                return;
            } else {
                this.o = rx1_a;
                return;
            }
        }
        if (rx1_a.h() != null) {
            n();
            rx1$a rx1_a2 = this.j;
            this.j = rx1_a;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                ((rx1$b) this.c.get(size)).a();
            }
            if (rx1_a2 != null) {
                this.b.obtainMessage(2, rx1_a2).sendToTarget();
            }
        }
        l();
    }

    public final void n() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.c(bitmap);
            this.m = null;
        }
    }

    public void o(u25 u25Var, Bitmap bitmap) {
        this.n = (u25) cw3.d(u25Var);
        this.m = (Bitmap) cw3.d(bitmap);
        this.i = this.i.n0(new f64().h0(u25Var));
        this.p = b85.g(bitmap);
        this.q = bitmap.getWidth();
        this.r = bitmap.getHeight();
    }

    public final void p() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        l();
    }

    public final void q() {
        this.f = false;
    }

    public void r(rx1$b rx1_b) {
        if (this.k) {
            uk5.a("Cannot subscribe to a cleared frame loader");
            return;
        }
        if (this.c.contains(rx1_b)) {
            uk5.a("Cannot subscribe twice in a row");
            return;
        }
        boolean zIsEmpty = this.c.isEmpty();
        this.c.add(rx1_b);
        if (zIsEmpty) {
            p();
        }
    }

    public void s(rx1$b rx1_b) {
        this.c.remove(rx1_b);
        if (this.c.isEmpty()) {
            q();
        }
    }

    public rx1(a aVar, kx1 kx1Var, int i, int i2, u25 u25Var, Bitmap bitmap) {
        this(aVar.f(), a.v(aVar.h()), kx1Var, null, i(a.v(aVar.h()), i, i2), u25Var, bitmap);
    }
}
