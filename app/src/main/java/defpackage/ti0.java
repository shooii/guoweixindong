package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ti0 {
    public int b;
    public boolean c;
    public final vi0 d;
    public final ti0$b e;
    public ti0 f;
    public wj4 i;
    public HashSet a = null;
    public int g = 0;
    public int h = Integer.MIN_VALUE;

    public ti0(vi0 vi0Var, ti0$b ti0_b) {
        this.d = vi0Var;
        this.e = ti0_b;
    }

    public boolean a(ti0 ti0Var, int i, int i2, boolean z) {
        if (ti0Var == null) {
            p();
            return true;
        }
        if (!z && !o(ti0Var)) {
            return false;
        }
        this.f = ti0Var;
        if (ti0Var.a == null) {
            ti0Var.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public void b(int i, ArrayList arrayList, tg5 tg5Var) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                yy1.a(((ti0) it.next()).d, i, arrayList, tg5Var);
            }
        }
    }

    public HashSet c() {
        return this.a;
    }

    public int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public int e() {
        ti0 ti0Var;
        if (this.d.T() == 8) {
            return 0;
        }
        return (this.h == Integer.MIN_VALUE || (ti0Var = this.f) == null || ti0Var.d.T() != 8) ? this.g : this.h;
    }

    public final ti0 f() {
        switch (ti0$a.a[this.e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.d.Q;
            case 3:
                return this.d.O;
            case 4:
                return this.d.R;
            case 5:
                return this.d.P;
            default:
                nj5.a(this.e.name());
                return null;
        }
    }

    public vi0 g() {
        return this.d;
    }

    public wj4 h() {
        return this.i;
    }

    public ti0 i() {
        return this.f;
    }

    public ti0$b j() {
        return this.e;
    }

    public boolean k() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((ti0) it.next()).f().n()) {
                return true;
            }
        }
        return false;
    }

    public boolean l() {
        HashSet hashSet = this.a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean m() {
        return this.c;
    }

    public boolean n() {
        return this.f != null;
    }

    public boolean o(ti0 ti0Var) {
        if (ti0Var == null) {
            return false;
        }
        ti0$b ti0_bJ = ti0Var.j();
        ti0$b ti0_b = this.e;
        if (ti0_bJ == ti0_b) {
            return ti0_b != ti0$b.BASELINE || (ti0Var.g().X() && g().X());
        }
        switch (ti0$a.a[ti0_b.ordinal()]) {
            case 1:
                return (ti0_bJ == ti0$b.BASELINE || ti0_bJ == ti0$b.CENTER_X || ti0_bJ == ti0$b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = ti0_bJ == ti0$b.LEFT || ti0_bJ == ti0$b.RIGHT;
                if (ti0Var.g() instanceof cz1) {
                    return z || ti0_bJ == ti0$b.CENTER_X;
                }
                return z;
            case 4:
            case 5:
                boolean z2 = ti0_bJ == ti0$b.TOP || ti0_bJ == ti0$b.BOTTOM;
                if (ti0Var.g() instanceof cz1) {
                    return z2 || ti0_bJ == ti0$b.CENTER_Y;
                }
                return z2;
            case 6:
                return (ti0_bJ == ti0$b.LEFT || ti0_bJ == ti0$b.RIGHT) ? false : true;
            default:
                nj5.a(this.e.name());
            case 7:
            case 8:
            case 9:
                return false;
        }
    }

    public void p() {
        HashSet hashSet;
        ti0 ti0Var = this.f;
        if (ti0Var != null && (hashSet = ti0Var.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public void q() {
        this.c = false;
        this.b = 0;
    }

    public void r(iv ivVar) {
        wj4 wj4Var = this.i;
        if (wj4Var == null) {
            this.i = new wj4(wj4$a.UNRESTRICTED, null);
        } else {
            wj4Var.e();
        }
    }

    public void s(int i) {
        this.b = i;
        this.c = true;
    }

    public String toString() {
        return this.d.r() + ":" + this.e.toString();
    }
}
