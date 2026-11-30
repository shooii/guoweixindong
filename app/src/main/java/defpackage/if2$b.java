package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$b extends if2 {
    public static final long c = wq1.a("*");
    public static final long d = wq1.a("");
    public final String a;
    public final long b;

    public if2$b(String str, long j) {
        this.a = str;
        this.b = j;
    }

    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        vd2 vd2Var = new vd2();
        f(xf2Var, oe2_a, vd2Var);
        oe2_a.g = vd2Var;
        oe2_a.h = true;
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        vd2 vd2Var = new vd2();
        long j = this.b;
        ((j == c || j == d) ? new if2$b$c(oe2_a, vd2Var, 0) : new if2$b$b(this, oe2_a, vd2Var)).accept(obj);
        if (vd2Var.size() == 1 && (vd2Var.get(0) instanceof Collection)) {
            oe2_a.g = vd2Var.get(0);
        } else {
            oe2_a.g = vd2Var;
        }
        Object obj2 = oe2_a.g;
        if ((obj2 instanceof List) && (oe2_a.d instanceof re2)) {
            oe2_a.g = new oe2$e((List) obj2);
        }
        oe2_a.h = true;
    }

    @Override // defpackage.if2
    public boolean d(oe2$a oe2_a) {
        e(oe2_a, null);
        oe2_a.h = true;
        return true;
    }

    @Override // defpackage.if2
    public void e(oe2$a oe2_a, Object obj) {
        oe2$a oe2_a2 = oe2_a.b;
        new if2$b$a(this, oe2_a, obj).a(oe2_a2 == null ? oe2_a.f : oe2_a2.g);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x010c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0112  */
    public void f(xf2 xf2Var, oe2$a oe2_a, List list) {
        Object objE2;
        if (xf2Var.A0()) {
            if (!xf2Var.S0((byte) -90)) {
                if (!xf2Var.t0()) {
                    xf2Var.P2();
                    return;
                }
                int iQ2 = xf2Var.Q2();
                for (int i = 0; i < iQ2; i++) {
                    if (xf2Var.D0() || xf2Var.t0()) {
                        f(xf2Var, oe2_a, list);
                    } else {
                        xf2Var.P2();
                    }
                }
                return;
            }
            while (!xf2Var.S0((byte) -91)) {
                long jK1 = xf2Var.K1();
                if (jK1 != 0) {
                    if (jK1 == this.b) {
                        if (xf2Var.t0()) {
                            list.addAll(xf2Var.x1());
                        } else {
                            list.add(xf2Var.w1());
                        }
                    } else if (xf2Var.D0() || xf2Var.t0()) {
                        f(xf2Var, oe2_a, list);
                    } else {
                        xf2Var.P2();
                    }
                }
            }
            return;
        }
        char c2 = xf2Var.d;
        if (c2 != '{') {
            if (c2 != '[') {
                xf2Var.P2();
                return;
            }
            xf2Var.N0();
            while (true) {
                char c3 = xf2Var.d;
                if (c3 == ']') {
                    xf2Var.N0();
                    break;
                }
                if (c3 == '{' || c3 == '[') {
                    f(xf2Var, oe2_a, list);
                } else {
                    xf2Var.P2();
                }
                if (xf2Var.d == ',') {
                    xf2Var.N0();
                    break;
                }
            }
            if (xf2Var.d == ',') {
                xf2Var.N0();
                return;
            }
            return;
        }
        xf2Var.N0();
        while (xf2Var.d != '}') {
            boolean z = xf2Var.K1() == this.b;
            char c4 = xf2Var.d;
            if (!z && c4 != '{' && c4 != '[') {
                xf2Var.P2();
            } else if (c4 == '\"' || c4 == '\'') {
                objE2 = xf2Var.E2();
                if (objE2 instanceof Collection) {
                    list.addAll((Collection) objE2);
                } else {
                    list.add(objE2);
                }
                if (xf2Var.d == ',') {
                    xf2Var.N0();
                }
            } else {
                if (c4 != '+' && c4 != '-') {
                    if (c4 != '[') {
                        if (c4 != 'f') {
                            if (c4 == 'n') {
                                xf2Var.u2();
                                objE2 = null;
                            } else if (c4 != 't') {
                                if (c4 != '{') {
                                    switch (c4) {
                                        case '0':
                                        case '1':
                                        case '2':
                                        case '3':
                                        case '4':
                                        case '5':
                                        case '6':
                                        case '7':
                                        case '8':
                                        case '9':
                                            break;
                                        default:
                                            ne2.a("TODO : ", xf2Var.d);
                                            return;
                                    }
                                } else if (!z) {
                                    f(xf2Var, oe2_a, list);
                                } else if (c4 == '[') {
                                    objE2 = xf2Var.x1();
                                } else {
                                    objE2 = xf2Var.y2();
                                }
                            }
                            if (objE2 instanceof Collection) {
                                list.addAll((Collection) objE2);
                            } else {
                                list.add(objE2);
                            }
                            if (xf2Var.d == ',') {
                                xf2Var.N0();
                            }
                        }
                        objE2 = Boolean.valueOf(xf2Var.F1());
                        if (objE2 instanceof Collection) {
                            list.addAll((Collection) objE2);
                        } else {
                            list.add(objE2);
                        }
                        if (xf2Var.d == ',') {
                            xf2Var.N0();
                        }
                    } else if (!z) {
                        if (c4 == '[') {
                            objE2 = xf2Var.x1();
                        } else {
                            objE2 = xf2Var.y2();
                        }
                        if (objE2 instanceof Collection) {
                            list.addAll((Collection) objE2);
                        } else {
                            list.add(objE2);
                        }
                        if (xf2Var.d == ',') {
                            xf2Var.N0();
                        }
                    } else {
                        f(xf2Var, oe2_a, list);
                    }
                }
                xf2Var.x2();
                objE2 = xf2Var.i0();
                if (objE2 instanceof Collection) {
                    list.addAll((Collection) objE2);
                } else {
                    list.add(objE2);
                }
                if (xf2Var.d == ',') {
                    xf2Var.N0();
                }
            }
        }
        xf2Var.N0();
        if (xf2Var.d == ',') {
            xf2Var.N0();
        }
    }

    public String toString() {
        return ".." + this.a;
    }
}
