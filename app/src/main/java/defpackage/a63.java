package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a63 extends gd3 {
    public static final a63 c = new a63();
    public static final long d = wq1.a("[O");

    public a63() {
        super(Object[].class);
    }

    public Object[] a(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return objArr;
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(long j) {
        return super.createInstance(j);
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        xf2 xf2Var2;
        long j2;
        Object objValueOf;
        if (xf2Var.o0() == -110) {
            xf2Var2 = xf2Var;
            j2 = j;
            w63 w63VarT = xf2Var2.T(Object[].class, d, j2);
            if (w63VarT != this) {
                return w63VarT.readJSONBObject(xf2Var2, type, obj, j2);
            }
        } else {
            xf2Var2 = xf2Var;
            j2 = j;
        }
        int iQ2 = xf2Var2.Q2();
        if (iQ2 == -1) {
            return null;
        }
        Object[] objArr = new Object[iQ2];
        for (int i = 0; i < iQ2; i++) {
            byte bO0 = xf2Var2.o0();
            if (bO0 >= 73 && bO0 <= 125) {
                objValueOf = xf2Var2.E2();
            } else if (bO0 == -110) {
                w63 w63VarT2 = xf2Var2.T(Object.class, 0L, j2);
                if (w63VarT2 != null) {
                    xf2 xf2Var3 = xf2Var2;
                    objValueOf = w63VarT2.readJSONBObject(xf2Var3, null, null, j2);
                    xf2Var2 = xf2Var3;
                } else {
                    objValueOf = xf2Var2.w1();
                }
            } else if (bO0 == -81) {
                xf2Var2.N0();
                objValueOf = null;
            } else if (bO0 == -79) {
                xf2Var2.N0();
                objValueOf = Boolean.TRUE;
            } else if (bO0 == -80) {
                xf2Var2.N0();
                objValueOf = Boolean.FALSE;
            } else {
                objValueOf = bO0 == -66 ? Long.valueOf(xf2Var2.V1()) : xf2Var2.w1();
            }
            objArr[i] = objValueOf;
        }
        return objArr;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object objE2;
        if (xf2Var.a1()) {
            return null;
        }
        if (!xf2Var.P0()) {
            he2.a(xf2Var.s0("TODO"));
            return null;
        }
        Object[] objArrCopyOf = new Object[16];
        int i = 0;
        while (!xf2Var.O0()) {
            int i2 = i + 1;
            if (i2 - objArrCopyOf.length > 0) {
                int length = objArrCopyOf.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            }
            char cU = xf2Var.U();
            if (cU == '\"') {
                objE2 = xf2Var.E2();
            } else if (cU == '+') {
                objE2 = xf2Var.w2();
            } else if (cU == '[') {
                objE2 = xf2Var.x1();
            } else if (cU == 'f') {
                objE2 = Boolean.valueOf(xf2Var.F1());
            } else if (cU == 'n') {
                xf2Var.u2();
                objE2 = null;
            } else if (cU == 't') {
                objE2 = Boolean.valueOf(xf2Var.F1());
            } else if (cU != '{') {
                if (cU != '-' && cU != '.') {
                    switch (cU) {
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
                            he2.a(xf2Var.r0());
                            return null;
                    }
                }
                objE2 = xf2Var.w2();
            } else {
                objE2 = xf2Var.y2();
            }
            objArrCopyOf[i] = objE2;
            i = i2;
        }
        xf2Var.Q0();
        return Arrays.copyOf(objArrCopyOf, i);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(Collection collection) {
        return a(collection);
    }
}
