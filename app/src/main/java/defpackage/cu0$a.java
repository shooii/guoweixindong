package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cu0$a {
    public final String a;
    public int b;
    public long c;
    public cv2$b d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ cu0 g;

    public cu0$a(cu0 cu0Var, String str, int i, cv2$b cv2_b) {
        this.g = cu0Var;
        this.a = str;
        this.b = i;
        this.c = cv2_b == null ? -1L : cv2_b.d;
        if (cv2_b == null || !cv2_b.b()) {
            return;
        }
        this.d = cv2_b;
    }

    public static /* synthetic */ String a(cu0$a cu0_a) {
        return cu0_a.a;
    }

    public static /* synthetic */ long b(cu0$a cu0_a) {
        return cu0_a.c;
    }

    public static /* synthetic */ int c(cu0$a cu0_a) {
        return cu0_a.b;
    }

    public static /* synthetic */ boolean d(cu0$a cu0_a) {
        return cu0_a.e;
    }

    public static /* synthetic */ boolean e(cu0$a cu0_a, boolean z) {
        cu0_a.e = z;
        return z;
    }

    public static /* synthetic */ boolean f(cu0$a cu0_a) {
        return cu0_a.f;
    }

    public static /* synthetic */ boolean g(cu0$a cu0_a, boolean z) {
        cu0_a.f = z;
        return z;
    }

    public static /* synthetic */ cv2$b h(cu0$a cu0_a) {
        return cu0_a.d;
    }

    public boolean i(int i, cv2$b cv2_b) {
        if (cv2_b != null) {
            long j = cv2_b.d;
            if (j != -1) {
                cv2$b cv2_b2 = this.d;
                if (cv2_b2 == null) {
                    return !cv2_b.b() && cv2_b.d == this.c;
                }
                return j == cv2_b2.d && cv2_b.b == cv2_b2.b && cv2_b.c == cv2_b2.c;
            }
        }
        return i == this.b;
    }

    public boolean j(i9$a i9_a) {
        cv2$b cv2_b = i9_a.d;
        if (cv2_b == null) {
            return this.b != i9_a.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (cv2_b.d > j) {
            return true;
        }
        if (this.d == null) {
            return false;
        }
        int iB = i9_a.b.b(cv2_b.a);
        int iB2 = i9_a.b.b(this.d.a);
        cv2$b cv2_b2 = i9_a.d;
        if (cv2_b2.d < this.d.d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        boolean zB = cv2_b2.b();
        cv2$b cv2_b3 = i9_a.d;
        if (!zB) {
            int i = cv2_b3.e;
            return i == -1 || i > this.d.b;
        }
        int i2 = cv2_b3.b;
        int i3 = cv2_b3.c;
        cv2$b cv2_b4 = this.d;
        int i4 = cv2_b4.b;
        return i2 > i4 || (i2 == i4 && i3 > cv2_b4.c);
    }

    public void k(int i, cv2$b cv2_b) {
        if (this.c != -1 || i != this.b || cv2_b == null || cv2_b.d < cu0.i(this.g)) {
            return;
        }
        this.c = cv2_b.d;
    }

    public final int l(iz4 iz4Var, iz4 iz4Var2, int i) {
        if (i >= iz4Var.p()) {
            if (i < iz4Var2.p()) {
                return i;
            }
            return -1;
        }
        iz4Var.n(i, cu0.j(this.g));
        for (int i2 = cu0.j(this.g).n; i2 <= cu0.j(this.g).o; i2++) {
            int iB = iz4Var2.b(iz4Var.m(i2));
            if (iB != -1) {
                return iz4Var2.f(iB, cu0.k(this.g)).c;
            }
        }
        return -1;
    }

    public boolean m(iz4 iz4Var, iz4 iz4Var2) {
        int iL = l(iz4Var, iz4Var2, this.b);
        this.b = iL;
        if (iL == -1) {
            return false;
        }
        cv2$b cv2_b = this.d;
        return cv2_b == null || iz4Var2.b(cv2_b.a) != -1;
    }
}
