package defpackage;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fe3 extends xh3 {
    public static final fe3 h = new fe3(Float.class, null);
    public static final fe3 i = new fe3(Double.class, null);
    public static final fe3 j = new fe3(BigDecimal.class, null);
    public final byte[] b;
    public final long c;
    public final Class d;
    public volatile be3 e;
    public final DecimalFormat f;
    public final boolean g;

    public fe3(Class cls, DecimalFormat decimalFormat) {
        this.d = cls;
        this.f = decimalFormat;
        String str = "[" + c55.o(cls);
        this.b = wd2.b(str);
        this.c = wq1.a(str);
        this.g = !yh3.n(cls);
    }

    public be3 b(ig2 ig2Var) {
        be3 be3VarV;
        be3 be3Var = this.e;
        if (be3Var != null) {
            return be3Var;
        }
        Class cls = this.d;
        if (cls == Float.class) {
            be3VarV = this.f != null ? new lg3(this.f) : lg3.c;
        } else if (cls == Double.class) {
            be3VarV = this.f != null ? new ig3(this.f) : ig3.c;
        } else if (cls == BigDecimal.class) {
            be3VarV = this.f != null ? new wf3(this.f, null) : wf3.d;
        } else {
            be3VarV = ig2Var.V(cls);
        }
        this.e = be3VarV;
        return be3VarV;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j2) {
        String strY0;
        if (ig2Var.d) {
            writeJSONB(ig2Var, obj, obj2, type, j2);
            return;
        }
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        boolean zD0 = ig2Var.d0();
        if (zD0) {
            zD0 = this.g;
        }
        Object[] objArr = (Object[]) obj;
        ig2Var.C0();
        for (int i2 = 0; i2 < objArr.length; i2++) {
            if (i2 != 0) {
                ig2Var.T0();
            }
            Object obj3 = objArr[i2];
            if (obj3 == null) {
                ig2Var.G1();
            } else {
                be3 be3VarB = b(ig2Var);
                if (!zD0 || (strY0 = ig2Var.y0(i2, obj3)) == null) {
                    be3VarB.write(ig2Var, obj3, Integer.valueOf(i2), this.d, j2);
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
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j2) {
        ig2 ig2Var2;
        String strY0;
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        boolean zD0 = ig2Var.d0();
        if (zD0) {
            zD0 = this.g;
        }
        Object[] objArr = (Object[]) obj;
        if (ig2Var.m0(obj, type)) {
            ig2Var.b2(this.b, this.c);
        }
        ig2Var.D0(objArr.length);
        int i2 = 0;
        while (i2 < objArr.length) {
            Object obj3 = objArr[i2];
            if (obj3 == null) {
                ig2Var.G1();
            } else {
                be3 be3VarB = b(ig2Var);
                if (!zD0 || (strY0 = ig2Var.y0(i2, obj3)) == null) {
                    ig2Var2 = ig2Var;
                    be3VarB.writeJSONB(ig2Var2, obj3, Integer.valueOf(i2), this.d, 0L);
                    if (zD0) {
                        ig2Var2.w0(obj3);
                    }
                } else {
                    ig2Var.P1(strY0);
                    ig2Var.w0(obj3);
                }
                i2++;
                ig2Var = ig2Var2;
            }
            ig2Var2 = ig2Var;
            i2++;
            ig2Var = ig2Var2;
        }
    }
}
