package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class n63 extends x63 {
    public final long A;
    public final long B;
    public final ri1 z;

    public n63(Class cls, String str, String str2, long j, eg2 eg2Var, Supplier supplier, Function function, ri1... ri1VarArr) {
        super(cls, str, str2, j, eg2Var, supplier, function, ri1VarArr);
        ri1 ri1Var = ri1VarArr[0];
        this.z = ri1Var;
        this.A = ri1Var.n;
        this.B = ri1Var.o;
        this.i = ri1Var.j != null;
    }

    @Override // defpackage.x63, defpackage.w63
    public ri1 getFieldReader(long j) {
        if (j == this.A) {
            return this.z;
        }
        return null;
    }

    @Override // defpackage.x63, defpackage.w63
    public ri1 getFieldReaderLCase(long j) {
        if (j == this.B) {
            return this.z;
        }
        return null;
    }

    @Override // defpackage.x63
    public void h(Object obj) {
        this.z.e(obj);
    }

    @Override // defpackage.x63, defpackage.w63
    public Object readArrayMappingJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!this.j) {
            xf2Var.X(this.b);
        }
        w63 w63VarA = a(xf2Var, this.b, this.e | j);
        if (w63VarA != null && w63VarA != this && w63VarA.getObjectClass() != this.b) {
            return w63VarA.readArrayMappingJSONBObject(xf2Var, type, obj, j);
        }
        Object obj2 = this.c.get();
        int iQ2 = xf2Var.Q2();
        if (iQ2 > 0) {
            this.z.z(xf2Var, obj2);
            for (int i = 1; i < iQ2; i++) {
                xf2Var.P2();
            }
        }
        Function function = this.d;
        return function != null ? function.apply(obj2) : obj2;
    }

    @Override // defpackage.x63, defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object objAllocateInstance;
        w63 w63VarL;
        if (!this.j) {
            xf2Var.X(this.b);
        }
        w63 w63VarA = a(xf2Var, this.b, this.e | j);
        if (w63VarA != null && w63VarA != this && w63VarA.getObjectClass() != this.b) {
            return w63VarA.readJSONBObject(xf2Var, type, obj, j);
        }
        if (xf2Var.t0()) {
            Object obj2 = this.c.get();
            int iQ2 = xf2Var.Q2();
            if (iQ2 > 0) {
                this.z.z(xf2Var, obj2);
                for (int i = 1; i < iQ2; i++) {
                    xf2Var.P2();
                }
            }
            Function function = this.d;
            return function != null ? function.apply(obj2) : obj2;
        }
        int i2 = 0;
        if (!xf2Var.S0((byte) -90)) {
            if (!xf2Var.L0()) {
                he2.a(xf2Var.s0("expect object, but " + wd2.a(xf2Var.o0())));
                return null;
            }
            xf2Var.M2(false);
        }
        Supplier supplier = this.c;
        if (supplier != null) {
            objAllocateInstance = supplier.get();
        } else if (((xf2Var.b0().h() | j) & xf2$d.FieldBased.mask) != 0) {
            try {
                objAllocateInstance = md2.a.allocateInstance(this.b);
            } catch (InstantiationException e) {
                od2.a(xf2Var.s0("create instance error"), e);
                return null;
            }
        } else {
            objAllocateInstance = null;
        }
        if (objAllocateInstance != null && this.i) {
            h(objAllocateInstance);
        }
        while (!xf2Var.S0((byte) -91)) {
            long jK1 = xf2Var.K1();
            if (jK1 == getTypeKeyHash() && i2 == 0) {
                long jG2 = xf2Var.G2();
                xf2$c xf2_cB0 = xf2Var.b0();
                w63 w63VarAutoType = autoType(xf2_cB0, jG2);
                if (w63VarAutoType == null) {
                    String strM0 = xf2Var.m0();
                    w63VarL = xf2_cB0.l(strM0, null);
                    if (w63VarL == null) {
                        he2.a(xf2Var.s0("auotype not support : " + strM0));
                        return null;
                    }
                } else {
                    w63VarL = w63VarAutoType;
                }
                if (w63VarL != this) {
                    return w63VarL.readJSONBObject(xf2Var, type, obj, j);
                }
            } else if (jK1 != 0) {
                if (jK1 == this.A) {
                    this.z.A(xf2Var, objAllocateInstance);
                } else if (xf2Var.K0(this.e | j) && xf2Var.h0() == this.B) {
                    this.z.z(xf2Var, objAllocateInstance);
                } else {
                    c(xf2Var, objAllocateInstance);
                }
            }
            i2++;
        }
        Function function2 = this.d;
        if (function2 != null) {
            objAllocateInstance = function2.apply(objAllocateInstance);
        }
        eg2 eg2Var = this.k;
        if (eg2Var != null) {
            eg2Var.j(objAllocateInstance);
        }
        return objAllocateInstance;
    }

    @Override // defpackage.m83, defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        w63 w63Var;
        if (!this.j) {
            xf2Var.X(this.b);
        }
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, 0L);
        }
        if (xf2Var.a1()) {
            return null;
        }
        long jY = xf2Var.Y(this.e | j);
        if (xf2Var.t0()) {
            if ((xf2$d.SupportArrayToBean.mask & jY) == 0) {
                return d(xf2Var, type, obj, jY);
            }
            xf2Var.N0();
            Object obj2 = this.c.get();
            this.z.z(xf2Var, obj2);
            if (xf2Var.O0()) {
                xf2Var.Q0();
                Function function = this.d;
                return function != null ? function.apply(obj2) : obj2;
            }
            he2.a(xf2Var.s0("array to bean end error, " + xf2Var.U()));
            return null;
        }
        xf2Var.c1();
        Supplier supplier = this.c;
        Object objApply = supplier != null ? supplier.get() : null;
        if (this.i) {
            h(objApply);
        }
        if (objApply != null && (jY & xf2$d.InitStringFieldAsEmpty.mask) != 0) {
            b(objApply);
        }
        int i = 0;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (i == 0 && jK1 == w63.a) {
                long jG2 = xf2Var.G2();
                xf2$c xf2_cB0 = xf2Var.b0();
                w63 w63VarK = xf2_cB0.k(jG2);
                if ((w63VarK != null || (w63VarK = xf2_cB0.l(xf2Var.m0(), this.b)) != null) && (w63Var = w63VarK) != this) {
                    objApply = w63Var.readObject(xf2Var, type, obj, j);
                    break;
                }
            } else if (jK1 == this.A) {
                this.z.z(xf2Var, objApply);
            } else if (xf2Var.K0(this.e | j) && xf2Var.h0() == this.B) {
                this.z.z(xf2Var, objApply);
            } else {
                c(xf2Var, objApply);
            }
            i++;
        }
        xf2Var.Q0();
        Function function2 = this.d;
        if (function2 != null) {
            objApply = function2.apply(objApply);
        }
        eg2 eg2Var = this.k;
        if (eg2Var != null) {
            eg2Var.j(objApply);
        }
        return objApply;
    }

    public n63(Class cls, long j, eg2 eg2Var, Supplier supplier, Function function, ri1 ri1Var) {
        this(cls, null, null, j, eg2Var, supplier, function, ri1Var);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var) {
        return readObject(xf2Var, null, null, this.e);
    }
}
