package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$i extends if2 {
    public final int[] a;

    public if2$i(int[] iArr) {
        this.a = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        Object objE2;
        oe2$a oe2_a2 = oe2_a.b;
        if (oe2_a2 != null && (oe2_a2.c instanceof if2$b) && oe2_a.d == null) {
            c(oe2_a);
            return;
        }
        int i = 0;
        if (xf2Var.A0()) {
            vd2 vd2Var = new vd2();
            int iQ2 = xf2Var.Q2();
            while (i < iQ2) {
                if (Arrays.binarySearch(this.a, i) >= 0) {
                    vd2Var.add(xf2Var.w1());
                } else {
                    xf2Var.P2();
                }
                i++;
            }
            oe2_a.g = vd2Var;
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
                    if (Arrays.binarySearch(this.a, i) >= 0) {
                        char c2 = xf2Var.d;
                        if (c2 == '\"' || c2 == '\'') {
                            objE2 = xf2Var.E2();
                        } else if (c2 == '+') {
                            xf2Var.x2();
                            objE2 = xf2Var.i0();
                        } else if (c2 == '[') {
                            objE2 = xf2Var.x1();
                        } else if (c2 == 'f') {
                            objE2 = Boolean.valueOf(xf2Var.F1());
                        } else if (c2 == 'n') {
                            xf2Var.u2();
                            objE2 = null;
                        } else if (c2 == 't') {
                            objE2 = Boolean.valueOf(xf2Var.F1());
                        } else if (c2 != '{') {
                            if (c2 != '-' && c2 != '.') {
                                switch (c2) {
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
                    i++;
                }
            }
        }
        oe2_a.g = vd2Var2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        Object obj;
        oe2$a oe2_a2 = oe2_a.b;
        Object obj2 = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        vd2 vd2Var = new vd2();
        int i = 0;
        if (obj2 instanceof oe2$e) {
            List list = ((oe2$e) obj2).a;
            while (i < list.size()) {
                oe2_a.g = list.get(i);
                oe2$a oe2_a3 = oe2_a;
                oe2$a oe2_a4 = new oe2$a(oe2_a.a, oe2_a3, oe2_a.c, oe2_a.d, oe2_a.e);
                c(oe2_a4);
                Object obj3 = oe2_a4.g;
                if (obj3 instanceof Collection) {
                    vd2Var.addAll((Collection) obj3);
                } else {
                    vd2Var.add(obj3);
                }
                i++;
                oe2_a = oe2_a3;
            }
            oe2_a.g = vd2Var;
            return;
        }
        int[] iArr = this.a;
        int length = iArr.length;
        while (i < length) {
            int i2 = iArr[i];
            if (obj2 instanceof List) {
                List list2 = (List) obj2;
                if (i2 < 0) {
                    int size = list2.size() + i2;
                    if (size >= 0) {
                        obj = list2.get(size);
                        if (obj instanceof Collection) {
                            vd2Var.addAll((Collection) obj);
                        } else {
                            vd2Var.add(obj);
                        }
                    }
                } else if (i2 < list2.size()) {
                    obj = list2.get(i2);
                    if (obj instanceof Collection) {
                        vd2Var.addAll((Collection) obj);
                    } else {
                        vd2Var.add(obj);
                    }
                }
            } else if (obj2 instanceof Object[]) {
                Object[] objArr = (Object[]) obj2;
                if (i2 < 0) {
                    int length2 = objArr.length + i2;
                    if (length2 >= 0) {
                        obj = objArr[length2];
                        if (obj instanceof Collection) {
                            vd2Var.addAll((Collection) obj);
                        } else {
                            vd2Var.add(obj);
                        }
                    }
                } else if (i2 < objArr.length) {
                    obj = objArr[i2];
                    if (obj instanceof Collection) {
                        vd2Var.addAll((Collection) obj);
                    } else {
                        vd2Var.add(obj);
                    }
                }
            }
            i++;
        }
        oe2_a.g = vd2Var;
    }
}
