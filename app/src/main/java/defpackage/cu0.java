package defpackage;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cu0 implements au3 {
    public static final mr4 i = new bu0();
    public static final Random j = new Random();
    public final iz4$c a;
    public final iz4$b b;
    public final HashMap c;
    public final mr4 d;
    public au3$a e;
    public iz4 f;
    public String g;
    public long h;

    public cu0(mr4 mr4Var) {
        this.d = mr4Var;
        this.a = new iz4$c();
        this.b = new iz4$b();
        this.c = new HashMap();
        this.f = iz4.a;
        this.h = -1L;
    }

    public static /* synthetic */ String h() {
        return m();
    }

    public static /* synthetic */ long i(cu0 cu0Var) {
        return cu0Var.n();
    }

    public static /* synthetic */ iz4$c j(cu0 cu0Var) {
        return cu0Var.a;
    }

    public static /* synthetic */ iz4$b k(cu0 cu0Var) {
        return cu0Var.b;
    }

    public static String m() {
        byte[] bArr = new byte[12];
        j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // defpackage.au3
    public synchronized String a() {
        return this.g;
    }

    @Override // defpackage.au3
    public synchronized void b(i9$a i9_a) {
        try {
            fw3.n(this.e);
            iz4 iz4Var = this.f;
            this.f = i9_a.b;
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                cu0$a cu0_a = (cu0$a) it.next();
                if (!cu0_a.m(iz4Var, this.f) || cu0_a.j(i9_a)) {
                    it.remove();
                    if (cu0$a.a(cu0_a).equals(this.g)) {
                        l(cu0_a);
                    }
                    if (cu0$a.d(cu0_a)) {
                        this.e.J(i9_a, cu0$a.a(cu0_a), false);
                    }
                }
            }
            p(i9_a);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.au3
    public synchronized void c(i9$a i9_a) {
        fw3.n(this.e);
        if (i9_a.b.q()) {
            return;
        }
        cv2$b cv2_b = i9_a.d;
        if (cv2_b != null) {
            long j2 = cv2_b.d;
            if (j2 != -1 && j2 < n()) {
                return;
            }
            cu0$a cu0_a = (cu0$a) this.c.get(this.g);
            if (cu0_a != null && cu0$a.b(cu0_a) == -1 && cu0$a.c(cu0_a) != i9_a.c) {
                return;
            }
        }
        cu0$a cu0_aO = o(i9_a.c, i9_a.d);
        if (this.g == null) {
            this.g = cu0$a.a(cu0_aO);
        }
        cv2$b cv2_b2 = i9_a.d;
        if (cv2_b2 != null && cv2_b2.b()) {
            cv2$b cv2_b3 = i9_a.d;
            cv2$b cv2_b4 = new cv2$b(cv2_b3.a, cv2_b3.d, cv2_b3.b);
            cu0$a cu0_aO2 = o(i9_a.c, cv2_b4);
            if (!cu0$a.d(cu0_aO2)) {
                cu0$a.e(cu0_aO2, true);
                i9_a.b.h(i9_a.d.a, this.b);
                this.e.G(new i9$a(i9_a.a, i9_a.b, i9_a.c, cv2_b4, Math.max(0L, f85.r1(this.b.f(i9_a.d.b)) + this.b.n()), i9_a.f, i9_a.g, i9_a.h, i9_a.i, i9_a.j), cu0$a.a(cu0_aO2));
            }
        }
        if (!cu0$a.d(cu0_aO)) {
            cu0$a.e(cu0_aO, true);
            this.e.G(i9_a, cu0$a.a(cu0_aO));
        }
        if (cu0$a.a(cu0_aO).equals(this.g) && !cu0$a.f(cu0_aO)) {
            cu0$a.g(cu0_aO, true);
            this.e.r(i9_a, cu0$a.a(cu0_aO));
        }
    }

    @Override // defpackage.au3
    public synchronized String d(iz4 iz4Var, cv2$b cv2_b) {
        return cu0$a.a(o(iz4Var.h(cv2_b.a, this.b).c, cv2_b));
    }

    @Override // defpackage.au3
    public synchronized void e(i9$a i9_a, int i2) {
        try {
            fw3.n(this.e);
            boolean z = i2 == 0;
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                cu0$a cu0_a = (cu0$a) it.next();
                if (cu0_a.j(i9_a)) {
                    it.remove();
                    boolean zEquals = cu0$a.a(cu0_a).equals(this.g);
                    if (zEquals) {
                        l(cu0_a);
                    }
                    if (cu0$a.d(cu0_a)) {
                        this.e.J(i9_a, cu0$a.a(cu0_a), z && zEquals && cu0$a.f(cu0_a));
                    }
                }
            }
            p(i9_a);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.au3
    public synchronized void f(i9$a i9_a) {
        au3$a au3_a;
        try {
            String str = this.g;
            if (str != null) {
                l((cu0$a) fw3.n((cu0$a) this.c.get(str)));
            }
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                cu0$a cu0_a = (cu0$a) it.next();
                it.remove();
                if (cu0$a.d(cu0_a) && (au3_a = this.e) != null) {
                    au3_a.J(i9_a, cu0$a.a(cu0_a), false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.au3
    public void g(au3$a au3_a) {
        this.e = au3_a;
    }

    public final void l(cu0$a cu0_a) {
        if (cu0$a.b(cu0_a) != -1 && cu0$a.d(cu0_a)) {
            this.h = cu0$a.b(cu0_a);
        }
        this.g = null;
    }

    public final long n() {
        cu0$a cu0_a = (cu0$a) this.c.get(this.g);
        return (cu0_a == null || cu0$a.b(cu0_a) == -1) ? this.h + 1 : cu0$a.b(cu0_a);
    }

    public final cu0$a o(int i2, cv2$b cv2_b) {
        cu0$a cu0_a = null;
        long j2 = Long.MAX_VALUE;
        for (cu0$a cu0_a2 : this.c.values()) {
            cu0_a2.k(i2, cv2_b);
            if (cu0_a2.i(i2, cv2_b)) {
                long jB = cu0$a.b(cu0_a2);
                if (jB == -1 || jB < j2) {
                    cu0_a = cu0_a2;
                    j2 = jB;
                } else if (jB == j2 && cu0$a.h((cu0$a) f85.h(cu0_a)) != null && cu0$a.h(cu0_a2) != null) {
                    cu0_a = cu0_a2;
                }
            }
        }
        if (cu0_a != null) {
            return cu0_a;
        }
        String str = (String) this.d.get();
        cu0$a cu0_a3 = new cu0$a(this, str, i2, cv2_b);
        this.c.put(str, cu0_a3);
        return cu0_a3;
    }

    public final void p(i9$a i9_a) {
        if (i9_a.b.q()) {
            String str = this.g;
            if (str != null) {
                l((cu0$a) fw3.n((cu0$a) this.c.get(str)));
                return;
            }
            return;
        }
        cu0$a cu0_a = (cu0$a) this.c.get(this.g);
        cu0$a cu0_aO = o(i9_a.c, i9_a.d);
        this.g = cu0$a.a(cu0_aO);
        c(i9_a);
        cv2$b cv2_b = i9_a.d;
        if (cv2_b == null || !cv2_b.b()) {
            return;
        }
        if (cu0_a != null && cu0$a.b(cu0_a) == i9_a.d.d && cu0$a.h(cu0_a) != null && cu0$a.h(cu0_a).b == i9_a.d.b && cu0$a.h(cu0_a).c == i9_a.d.c) {
            return;
        }
        cv2$b cv2_b2 = i9_a.d;
        this.e.z(i9_a, cu0$a.a(o(i9_a.c, new cv2$b(cv2_b2.a, cv2_b2.d))), cu0$a.a(cu0_aO));
    }

    public cu0() {
        this(i);
    }
}
