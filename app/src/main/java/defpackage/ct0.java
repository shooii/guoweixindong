package defpackage;

import android.media.NotProvisionedException;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ct0 implements x31 {
    public va1$d A;
    public final List a;
    public final va1 b;
    public final ct0$a c;
    public final ct0$b d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final HashMap h;
    public final yk0 i;
    public final nm2 j;
    public final dv3 k;
    public final bu2 l;
    public final UUID m;
    public final Looper n;
    public final ct0$e o;
    public final Object p;
    public int q;
    public int r;
    public HandlerThread s;
    public ct0$c t;
    public tl0 u;
    public x31$a v;
    public byte[] w;
    public byte[] x;
    public va1$a y;
    public ii2$b z;

    public ct0(UUID uuid, va1 va1Var, ct0$a ct0_a, ct0$b ct0_b, List list, int i, boolean z, boolean z2, byte[] bArr, HashMap map, bu2 bu2Var, Looper looper, nm2 nm2Var, dv3 dv3Var) {
        if (i == 1 || i == 3) {
            fw3.n(bArr);
        }
        this.m = uuid;
        this.c = ct0_a;
        this.d = ct0_b;
        this.b = va1Var;
        this.e = i;
        this.f = z;
        this.g = z2;
        if (bArr != null) {
            this.x = bArr;
            this.a = null;
        } else {
            this.a = Collections.unmodifiableList((List) fw3.n(list));
        }
        this.h = map;
        this.l = bu2Var;
        this.i = new yk0();
        this.j = nm2Var;
        this.k = dv3Var;
        this.q = 2;
        this.n = looper;
        this.o = new ct0$e(this, looper);
        this.p = new Object();
    }

    public static /* synthetic */ void j(Throwable th, e41$a e41_a) {
        e41_a.l((Exception) th);
    }

    public static /* synthetic */ void k(ii2 ii2Var, e41$a e41_a) {
        e41_a.h(ii2Var);
    }

    public static /* synthetic */ void l(int i, e41$a e41_a) {
        e41_a.k(i);
    }

    public static /* synthetic */ void m(ct0 ct0Var, Object obj, Object obj2) {
        ct0Var.G(obj, obj2);
    }

    public static /* synthetic */ void n(ct0 ct0Var, Object obj, Object obj2) {
        ct0Var.A(obj, obj2);
    }

    public static /* synthetic */ UUID o(ct0 ct0Var) {
        return ct0Var.m;
    }

    public static /* synthetic */ bu2 p(ct0 ct0Var) {
        return ct0Var.l;
    }

    public static /* synthetic */ Object q(ct0 ct0Var) {
        return ct0Var.p;
    }

    public static /* synthetic */ ii2$b r(ct0 ct0Var) {
        return ct0Var.z;
    }

    public static /* synthetic */ nm2 s(ct0 ct0Var) {
        return ct0Var.j;
    }

    public static /* synthetic */ ct0$e t(ct0 ct0Var) {
        return ct0Var.o;
    }

    public final void A(Object obj, Object obj2) {
        ii2 ii2VarD;
        if (obj == this.y && y()) {
            this.y = null;
            synchronized (this.p) {
                ii2VarD = ((ii2$b) fw3.n(this.z)).d();
                this.z = null;
            }
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                B((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = ((bu2$b) obj2).a;
                int i = this.e;
                va1 va1Var = this.b;
                if (i == 3) {
                    va1Var.k((byte[]) f85.h(this.x), bArr);
                    u(new ys0());
                    return;
                }
                byte[] bArrK = va1Var.k(this.w, bArr);
                int i2 = this.e;
                if ((i2 == 2 || (i2 == 0 && this.x != null)) && bArrK != null && bArrK.length != 0) {
                    this.x = bArrK;
                }
                this.q = 4;
                u(new zs0(ii2VarD));
            } catch (Exception | NoSuchMethodError e) {
                B(e, true);
            }
        }
    }

    public final void B(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || i41.d(th)) {
            this.c.c(this);
        } else {
            z(th, z ? 1 : 2);
        }
    }

    public final void C() {
        if (this.e == 0 && this.q == 4) {
            f85.h(this.w);
            v(false);
        }
    }

    public void D(int i) {
        if (i != 2) {
            return;
        }
        C();
    }

    public void E() {
        if (H()) {
            v(true);
        }
    }

    public void F(Exception exc, boolean z) {
        z(exc, z ? 1 : 3);
    }

    public final void G(Object obj, Object obj2) {
        if (obj == this.A) {
            if (this.q == 2 || y()) {
                this.A = null;
                if (obj2 instanceof Exception) {
                    this.c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.b.e(((bu2$b) obj2).a);
                    this.c.b();
                } catch (Exception e) {
                    this.c.a(e, true);
                }
            }
        }
    }

    public final boolean H() {
        if (y()) {
            return true;
        }
        try {
            byte[] bArrC = this.b.c();
            this.w = bArrC;
            this.b.g(bArrC, this.k);
            this.u = this.b.h(this.w);
            this.q = 3;
            u(new xs0(3));
            fw3.n(this.w);
            return true;
        } catch (NotProvisionedException unused) {
            this.c.c(this);
            return false;
        } catch (Exception | NoSuchMethodError e) {
            if (i41.d(e)) {
                this.c.c(this);
                return false;
            }
            z(e, 1);
            return false;
        }
    }

    public final void I(byte[] bArr, int i, boolean z) {
        try {
            synchronized (this.p) {
                try {
                    ii2$b ii2_b = new ii2$b();
                    this.z = ii2_b;
                    List list = this.a;
                    if (list != null) {
                        ii2_b.e(list);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.y = this.b.m(bArr, this.a, i, this.h);
            ((ct0$c) f85.h(this.t)).b(2, fw3.n(this.y), z);
        } catch (Exception | NoSuchMethodError e) {
            B(e, true);
        }
    }

    public void J() {
        this.A = this.b.b();
        ((ct0$c) f85.h(this.t)).b(1, fw3.n(this.A), true);
    }

    public final boolean K() {
        try {
            this.b.d(this.w, this.x);
            return true;
        } catch (Exception | NoSuchMethodError e) {
            z(e, 1);
            return false;
        }
    }

    public final void L() {
        if (Thread.currentThread() != this.n.getThread()) {
            nn2.i("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.n.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // defpackage.x31
    public final UUID a() {
        L();
        return this.m;
    }

    @Override // defpackage.x31
    public boolean b() {
        L();
        return this.f;
    }

    @Override // defpackage.x31
    public final x31$a c() {
        L();
        if (this.q == 1) {
            return this.v;
        }
        return null;
    }

    @Override // defpackage.x31
    public final tl0 d() {
        L();
        return this.u;
    }

    @Override // defpackage.x31
    public void f(e41$a e41_a) {
        L();
        int i = this.r;
        if (i <= 0) {
            nn2.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.r = i2;
        if (i2 == 0) {
            this.q = 0;
            ((ct0$e) f85.h(this.o)).removeCallbacksAndMessages(null);
            ((ct0$c) f85.h(this.t)).c();
            this.t = null;
            ((HandlerThread) f85.h(this.s)).quit();
            this.s = null;
            this.u = null;
            this.v = null;
            this.y = null;
            synchronized (this.p) {
                this.z = null;
            }
            this.A = null;
            byte[] bArr = this.w;
            if (bArr != null) {
                this.b.j(bArr);
                this.w = null;
            }
        }
        if (e41_a != null) {
            this.i.c(e41_a);
            if (this.i.count(e41_a) == 0) {
                e41_a.m();
            }
        }
        this.d.b(this, this.r);
    }

    @Override // defpackage.x31
    public Map g() {
        L();
        byte[] bArr = this.w;
        if (bArr == null) {
            return null;
        }
        return this.b.a(bArr);
    }

    @Override // defpackage.x31
    public final int getState() {
        L();
        return this.q;
    }

    @Override // defpackage.x31
    public void h(e41$a e41_a) {
        L();
        if (this.r < 0) {
            nn2.c("DefaultDrmSession", "Session reference count less than zero: " + this.r);
            this.r = 0;
        }
        if (e41_a != null) {
            this.i.a(e41_a);
        }
        int i = this.r + 1;
        this.r = i;
        if (i == 1) {
            fw3.s(this.q == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.s = handlerThread;
            handlerThread.start();
            this.t = new ct0$c(this, this.s.getLooper());
            if (H()) {
                v(true);
            }
        } else if (e41_a != null && y() && this.i.count(e41_a) == 1) {
            e41_a.k(this.q);
        }
        this.d.a(this, this.r);
    }

    @Override // defpackage.x31
    public boolean i(String str) {
        L();
        return this.b.i((byte[]) fw3.n(this.w), str);
    }

    public final void u(wj0 wj0Var) {
        Iterator it = this.i.elementSet().iterator();
        while (it.hasNext()) {
            wj0Var.accept((e41$a) it.next());
        }
    }

    public final void v(boolean z) {
        if (this.g) {
            return;
        }
        byte[] bArr = (byte[]) f85.h(this.w);
        int i = this.e;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.x == null || K()) {
                    I(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            fw3.n(this.x);
            fw3.n(this.w);
            I(this.x, 3, z);
            return;
        }
        if (this.x == null) {
            I(bArr, 1, z);
            return;
        }
        if (this.q == 4 || K()) {
            long jW = w();
            if (this.e == 0 && jW <= 60) {
                nn2.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jW);
                I(bArr, 2, z);
                return;
            }
            if (jW <= 0) {
                z(new ji2(), 2);
            } else {
                this.q = 4;
                u(new bt0());
            }
        }
    }

    public final long w() {
        if (!ev.d.equals(this.m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) fw3.n(qg5.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    public boolean x(byte[] bArr) {
        L();
        return Arrays.equals(this.w, bArr);
    }

    public final boolean y() {
        int i = this.q;
        return i == 3 || i == 4;
    }

    public final void z(Throwable th, int i) {
        this.v = new x31$a(th, i41.b(th, i));
        nn2.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            u(new at0(th));
        } else if (!(th instanceof Error)) {
            wk0.a("Unexpected Throwable subclass", th);
            return;
        } else if (!i41.e(th) && !i41.d(th)) {
            throw ((Error) th);
        }
        if (this.q != 4) {
            this.q = 1;
        }
    }
}
