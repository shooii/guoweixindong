package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ee3 extends xh3 {
    public static final ee3 e = new ee3(Object.class);
    public final byte[] b;
    public final long c;
    public final Type d;

    public ee3(Type type) {
        this.d = type;
        if (type == Object.class) {
            this.b = wd2.b("[O");
            this.c = wq1.a("[0");
            return;
        }
        String str = "[" + c55.o((Class) type);
        this.b = wd2.b(str);
        this.c = wq1.a(str);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        String strY0;
        if (ig2Var.d) {
            writeJSONB(ig2Var, obj, obj2, type, j);
            return;
        }
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        boolean zD0 = ig2Var.d0();
        Object[] objArr = (Object[]) obj;
        ig2Var.C0();
        Class<?> cls = null;
        be3 be3VarV = null;
        for (int i = 0; i < objArr.length; i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            Object obj3 = objArr[i];
            if (obj3 == null) {
                ig2Var.G1();
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    zD0 = ig2Var.d0();
                    be3VarV = ig2Var.V(cls2);
                    if (zD0) {
                        zD0 = !yh3.n(cls2);
                    }
                    cls = cls2;
                }
                if (!zD0 || (strY0 = ig2Var.y0(i, obj3)) == null) {
                    be3VarV.write(ig2Var, obj3, Integer.valueOf(i), this.d, j);
                    if (zD0) {
                        ig2Var.w0(obj3);
                    }
                } else {
                    ig2Var.P1(strY0);
                    ig2Var.w0(obj3);
                }
            }
        }
        ig2Var.e();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        be3 be3Var;
        ig2 ig2Var2;
        String strY0;
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        boolean zD0 = ig2Var.d0();
        Object[] objArr = (Object[]) obj;
        if (ig2Var.m0(obj, type)) {
            ig2Var.b2(this.b, this.c);
        }
        ig2Var.D0(objArr.length);
        Class<?> cls = null;
        int i = 0;
        boolean zD1 = zD0;
        be3 be3Var2 = null;
        while (i < objArr.length) {
            Object obj3 = objArr[i];
            if (obj3 == null) {
                ig2Var.G1();
                ig2Var2 = ig2Var;
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 == cls) {
                    be3Var = be3Var2;
                } else {
                    zD1 = ig2Var.d0();
                    be3 be3VarV = ig2Var.V(cls2);
                    if (zD1) {
                        zD1 = !yh3.n(cls2);
                    }
                    be3Var = be3VarV;
                    cls = cls2;
                }
                if (!zD1 || (strY0 = ig2Var.y0(i, obj3)) == null) {
                    ig2Var2 = ig2Var;
                    be3Var.writeJSONB(ig2Var2, obj3, Integer.valueOf(i), this.d, 0L);
                    if (zD1) {
                        ig2Var2.w0(obj3);
                    }
                } else {
                    ig2Var.P1(strY0);
                    ig2Var.w0(obj3);
                    ig2Var2 = ig2Var;
                }
                be3Var2 = be3Var;
            }
            i++;
            ig2Var = ig2Var2;
        }
    }
}
