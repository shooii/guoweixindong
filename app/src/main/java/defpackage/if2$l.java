package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$l extends if2 {
    public final int a;
    public final int b;

    public if2$l(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00cd  */
    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        Object objE2;
        int i;
        oe2$a oe2_a2 = oe2_a.b;
        if (oe2_a2 != null && (oe2_a2.h || ((oe2_a2.c instanceof if2$b) && oe2_a.d == null))) {
            c(oe2_a);
            return;
        }
        int i2 = 0;
        if (xf2Var.A0()) {
            vd2 vd2Var = new vd2();
            int iQ2 = xf2Var.Q2();
            while (true) {
                i = this.a;
                if (i2 >= iQ2) {
                    break;
                }
                if (i < 0 || (i2 >= i && i2 < this.b)) {
                    vd2Var.add(xf2Var.w1());
                } else {
                    xf2Var.P2();
                }
                i2++;
            }
            if (i < 0) {
                int size = vd2Var.size();
                for (int i3 = size - 1; i3 >= 0; i3--) {
                    int i4 = i3 - size;
                    if (i4 < this.a || i4 >= this.b) {
                        vd2Var.remove(i3);
                    }
                }
            }
            oe2_a.g = vd2Var;
            oe2_a.h = true;
            return;
        }
        vd2 vd2Var2 = new vd2();
        xf2Var.N0();
        while (true) {
            char c = xf2Var.d;
            if (c != 26) {
                if (c == ']') {
                    xf2Var.N0();
                } else {
                    int i5 = this.a;
                    if (i5 < 0 || (i2 >= i5 && i2 < this.b)) {
                        if (c == '\"' || c == '\'') {
                            objE2 = xf2Var.E2();
                        } else if (c == '+') {
                            xf2Var.x2();
                            objE2 = xf2Var.i0();
                        } else if (c == '[') {
                            objE2 = xf2Var.x1();
                        } else if (c == 'f') {
                            objE2 = Boolean.valueOf(xf2Var.F1());
                        } else if (c == 'n') {
                            xf2Var.u2();
                            objE2 = null;
                        } else if (c == 't') {
                            objE2 = Boolean.valueOf(xf2Var.F1());
                        } else if (c != '{') {
                            if (c != '-' && c != '.') {
                                switch (c) {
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
                            }
                            xf2Var.x2();
                            objE2 = xf2Var.i0();
                        } else {
                            objE2 = xf2Var.y2();
                        }
                        vd2Var2.add(objE2);
                    } else {
                        xf2Var.P2();
                        if (xf2Var.d == ',') {
                            xf2Var.N0();
                        }
                    }
                    i2++;
                }
            }
        }
        if (this.a < 0) {
            int size2 = vd2Var2.size();
            for (int i6 = size2 - 1; i6 >= 0; i6--) {
                int i7 = i6 - size2;
                if (i7 < this.a || i7 >= this.b) {
                    vd2Var2.remove(i6);
                }
            }
        }
        oe2_a.g = vd2Var2;
        oe2_a.h = true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        vd2 vd2Var = new vd2();
        int i = 0;
        if (!(obj instanceof List)) {
            if (!(obj instanceof Object[])) {
                he2.a("TODO");
                return;
            }
            Object[] objArr = (Object[]) obj;
            while (i < objArr.length) {
                int i2 = this.a;
                if ((i >= i2 && i <= this.b) || (i - objArr.length > i2 && i - objArr.length <= this.b)) {
                    vd2Var.add(objArr[i]);
                }
                i++;
            }
            oe2_a.g = vd2Var;
            oe2_a.h = true;
            return;
        }
        List list = (List) obj;
        int size = list.size();
        while (i < size) {
            int i3 = this.a;
            if (i3 < 0) {
                int i4 = i - size;
                if (i4 >= i3 && i4 < this.b) {
                    vd2Var.add(list.get(i));
                }
            } else if (i >= i3 && i < this.b) {
                vd2Var.add(list.get(i));
            }
            i++;
        }
        oe2_a.g = vd2Var;
        oe2_a.h = true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    @Override // defpackage.if2
    public boolean d(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (!(obj instanceof List)) {
            le2.a("UnsupportedOperation ", if2$l.class);
            return false;
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            int i3 = this.a;
            if (i3 < 0) {
                int i4 = i2 - size;
                if (i4 >= i3 && i4 < this.b) {
                    list.remove(i2);
                    i++;
                }
            } else if (i2 >= i3 && i2 < this.b) {
                list.remove(i2);
                i++;
            }
        }
        return i > 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0029  */
    @Override // defpackage.if2
    public void e(oe2$a oe2_a, Object obj) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj2 = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (!(obj2 instanceof List)) {
            le2.a("UnsupportedOperation ", if2$l.class);
            return;
        }
        List list = (List) obj2;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int i2 = this.a;
            if (i2 < 0) {
                int i3 = i - size;
                if (i3 >= i2 && i3 < this.b) {
                    list.set(i, obj);
                }
            } else if (i >= i2 && i < this.b) {
                list.set(i, obj);
            }
        }
    }
}
