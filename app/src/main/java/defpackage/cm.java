package defpackage;

import android.util.Log;
import androidx.lifecycle.g$b;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cm extends du1 implements qt1$m {
    public final qt1 t;
    public boolean u;
    public int v;
    public boolean w;

    public cm(qt1 qt1Var) {
        super(qt1Var.r0(), qt1Var.t0() != null ? qt1Var.t0().k().getClassLoader() : null);
        this.v = -1;
        this.w = false;
        this.t = qt1Var;
    }

    public String A() {
        return this.k;
    }

    public void B() {
        if (this.s != null) {
            for (int i = 0; i < this.s.size(); i++) {
                ((Runnable) this.s.get(i)).run();
            }
            this.s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public ws1 C(ArrayList arrayList, ws1 ws1Var) {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            du1$a du1_a = (du1$a) this.c.get(size);
            int i = du1_a.a;
            if (i == 1) {
                arrayList.remove(du1_a.b);
            } else if (i != 3) {
                switch (i) {
                    case 6:
                        arrayList.add(du1_a.b);
                        break;
                    case 7:
                        arrayList.remove(du1_a.b);
                        break;
                    case 8:
                        ws1Var = null;
                        break;
                    case 9:
                        ws1Var = du1_a.b;
                        break;
                    case 10:
                        du1_a.i = du1_a.h;
                        break;
                }
            } else {
                arrayList.add(du1_a.b);
            }
        }
        return ws1Var;
    }

    @Override // defpackage.qt1$m
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.i) {
            return true;
        }
        this.t.g(this);
        return true;
    }

    @Override // defpackage.du1
    public int g() {
        return u(false);
    }

    @Override // defpackage.du1
    public int h() {
        return u(true);
    }

    @Override // defpackage.du1
    public void i() {
        k();
        this.t.Z(this, false);
    }

    @Override // defpackage.du1
    public void j() {
        k();
        this.t.Z(this, true);
    }

    @Override // defpackage.du1
    public void l(int i, ws1 ws1Var, String str, int i2) {
        super.l(i, ws1Var, str, i2);
        ws1Var.t = this.t;
    }

    @Override // defpackage.du1
    public du1 m(ws1 ws1Var) {
        qt1 qt1Var = ws1Var.t;
        if (qt1Var == null || qt1Var == this.t) {
            return super.m(ws1Var);
        }
        bm.a("Cannot hide Fragment attached to a different FragmentManager. Fragment ", ws1Var);
        return null;
    }

    @Override // defpackage.du1
    public boolean n() {
        return this.c.isEmpty();
    }

    @Override // defpackage.du1
    public du1 o(ws1 ws1Var) {
        qt1 qt1Var = ws1Var.t;
        if (qt1Var == null || qt1Var == this.t) {
            return super.o(ws1Var);
        }
        bm.a("Cannot remove Fragment attached to a different FragmentManager. Fragment ", ws1Var);
        return null;
    }

    @Override // defpackage.du1
    public du1 q(ws1 ws1Var, g$b g_b) {
        if (ws1Var.t != this.t) {
            yt.a("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ", this.t);
            return null;
        }
        if (g_b == g$b.INITIALIZED && ws1Var.a > -1) {
            tk5.a("Cannot set maximum Lifecycle to ", g_b, " after the Fragment has been created");
            return null;
        }
        if (g_b != g$b.DESTROYED) {
            return super.q(ws1Var, g_b);
        }
        tk5.a("Cannot set maximum Lifecycle to ", g_b, ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        return null;
    }

    @Override // defpackage.du1
    public du1 s(ws1 ws1Var) {
        qt1 qt1Var = ws1Var.t;
        if (qt1Var == null || qt1Var == this.t) {
            return super.s(ws1Var);
        }
        bm.a("Cannot show Fragment attached to a different FragmentManager. Fragment ", ws1Var);
        return null;
    }

    public void t(int i) {
        if (this.i) {
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.c.size();
            for (int i2 = 0; i2 < size; i2++) {
                du1$a du1_a = (du1$a) this.c.get(i2);
                ws1 ws1Var = du1_a.b;
                if (ws1Var != null) {
                    ws1Var.s += i;
                    if (qt1.G0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + du1_a.b + " to " + du1_a.b.s);
                    }
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.v >= 0) {
            sb.append(" #");
            sb.append(this.v);
        }
        if (this.k != null) {
            sb.append(" ");
            sb.append(this.k);
        }
        sb.append("}");
        return sb.toString();
    }

    public int u(boolean z) {
        if (this.u) {
            uk5.a("commit already called");
            return 0;
        }
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new tn2("FragmentManager"));
            v("  ", printWriter);
            printWriter.close();
        }
        this.u = true;
        if (this.i) {
            this.v = this.t.j();
        } else {
            this.v = -1;
        }
        this.t.W(this, z);
        return this.v;
    }

    public void v(String str, PrintWriter printWriter) {
        w(str, printWriter, true);
    }

    public void w(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.k);
            printWriter.print(" mIndex=");
            printWriter.print(this.v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.u);
            if (this.h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.h));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.f != 0 || this.g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.g));
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.m);
            }
            if (this.n != 0 || this.o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.o);
            }
        }
        if (this.c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            du1$a du1_a = (du1$a) this.c.get(i);
            switch (du1_a.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + du1_a.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(du1_a.b);
            if (z) {
                if (du1_a.d != 0 || du1_a.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(du1_a.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(du1_a.e));
                }
                if (du1_a.f != 0 || du1_a.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(du1_a.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(du1_a.g));
                }
            }
        }
    }

    public void x() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            du1$a du1_a = (du1$a) this.c.get(i);
            ws1 ws1Var = du1_a.b;
            if (ws1Var != null) {
                ws1Var.n = this.w;
                ws1Var.H1(false);
                ws1Var.G1(this.h);
                ws1Var.J1(this.p, this.q);
            }
            switch (du1_a.a) {
                case 1:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.i1(ws1Var, false);
                    this.t.h(ws1Var);
                    break;
                case 2:
                default:
                    wk5.a("Unknown cmd: ", du1_a.a);
                    return;
                case 3:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.a1(ws1Var);
                    break;
                case 4:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.D0(ws1Var);
                    break;
                case 5:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.i1(ws1Var, false);
                    this.t.m1(ws1Var);
                    break;
                case 6:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.u(ws1Var);
                    break;
                case 7:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.i1(ws1Var, false);
                    this.t.l(ws1Var);
                    break;
                case 8:
                    this.t.k1(ws1Var);
                    break;
                case 9:
                    this.t.k1(null);
                    break;
                case 10:
                    this.t.j1(ws1Var, du1_a.i);
                    break;
            }
        }
    }

    public void y() {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            du1$a du1_a = (du1$a) this.c.get(size);
            ws1 ws1Var = du1_a.b;
            if (ws1Var != null) {
                ws1Var.n = this.w;
                ws1Var.H1(true);
                ws1Var.G1(qt1.e1(this.h));
                ws1Var.J1(this.q, this.p);
            }
            switch (du1_a.a) {
                case 1:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.i1(ws1Var, true);
                    this.t.a1(ws1Var);
                    break;
                case 2:
                default:
                    wk5.a("Unknown cmd: ", du1_a.a);
                    return;
                case 3:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.h(ws1Var);
                    break;
                case 4:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.m1(ws1Var);
                    break;
                case 5:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.i1(ws1Var, true);
                    this.t.D0(ws1Var);
                    break;
                case 6:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.l(ws1Var);
                    break;
                case 7:
                    ws1Var.B1(du1_a.d, du1_a.e, du1_a.f, du1_a.g);
                    this.t.i1(ws1Var, true);
                    this.t.u(ws1Var);
                    break;
                case 8:
                    this.t.k1(null);
                    break;
                case 9:
                    this.t.k1(ws1Var);
                    break;
                case 10:
                    this.t.j1(ws1Var, du1_a.h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    public ws1 z(ArrayList arrayList, ws1 ws1Var) {
        ws1 ws1Var2 = ws1Var;
        int i = 0;
        while (i < this.c.size()) {
            du1$a du1_a = (du1$a) this.c.get(i);
            int i2 = du1_a.a;
            if (i2 == 1) {
                arrayList.add(du1_a.b);
            } else if (i2 == 2) {
                ws1 ws1Var3 = du1_a.b;
                int i3 = ws1Var3.y;
                boolean z = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ws1 ws1Var4 = (ws1) arrayList.get(size);
                    if (ws1Var4.y == i3) {
                        if (ws1Var4 == ws1Var3) {
                            z = true;
                        } else {
                            if (ws1Var4 == ws1Var2) {
                                this.c.add(i, new du1$a(9, ws1Var4, true));
                                i++;
                                ws1Var2 = null;
                            }
                            du1$a du1_a2 = new du1$a(3, ws1Var4, true);
                            du1_a2.d = du1_a.d;
                            du1_a2.f = du1_a.f;
                            du1_a2.e = du1_a.e;
                            du1_a2.g = du1_a.g;
                            this.c.add(i, du1_a2);
                            arrayList.remove(ws1Var4);
                            i++;
                        }
                    }
                }
                if (z) {
                    this.c.remove(i);
                    i--;
                } else {
                    du1_a.a = 1;
                    du1_a.c = true;
                    arrayList.add(ws1Var3);
                }
            } else if (i2 == 3 || i2 == 6) {
                arrayList.remove(du1_a.b);
                ws1 ws1Var5 = du1_a.b;
                if (ws1Var5 == ws1Var2) {
                    this.c.add(i, new du1$a(9, ws1Var5));
                    i++;
                    ws1Var2 = null;
                }
            } else if (i2 == 7) {
                arrayList.add(du1_a.b);
            } else if (i2 == 8) {
                this.c.add(i, new du1$a(9, ws1Var2, true));
                du1_a.c = true;
                i++;
                ws1Var2 = du1_a.b;
            }
            i++;
        }
        return ws1Var2;
    }
}
