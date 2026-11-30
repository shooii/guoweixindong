package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class s63 extends x63 {
    public final ri1 A;
    public final ri1 B;
    public final ri1 C;
    public final ri1 D;
    public final ri1 E;
    public final long F;
    public final long G;
    public final long H;
    public final long I;
    public final long J;
    public final long K;
    public final long L;
    public final long M;
    public final long N;
    public final long O;
    public final long P;
    public final long Q;
    public final ri1 z;

    public s63(Class cls, String str, String str2, long j, eg2 eg2Var, Supplier supplier, Function function, ri1... ri1VarArr) {
        super(cls, str, str2, j, eg2Var, supplier, function, ri1VarArr);
        ri1 ri1Var = ri1VarArr[0];
        this.z = ri1Var;
        ri1 ri1Var2 = ri1VarArr[1];
        this.A = ri1Var2;
        ri1 ri1Var3 = ri1VarArr[2];
        this.B = ri1Var3;
        ri1 ri1Var4 = ri1VarArr[3];
        this.C = ri1Var4;
        ri1 ri1Var5 = ri1VarArr[4];
        this.D = ri1Var5;
        ri1 ri1Var6 = ri1VarArr[5];
        this.E = ri1Var6;
        this.F = ri1Var.n;
        this.G = ri1Var2.n;
        this.H = ri1Var3.n;
        this.I = ri1Var4.n;
        this.J = ri1Var5.n;
        this.K = ri1Var6.n;
        this.L = ri1Var.o;
        this.M = ri1Var2.o;
        this.N = ri1Var3.o;
        this.O = ri1Var4.o;
        this.P = ri1Var5.o;
        this.Q = ri1Var6.o;
        this.i = (ri1Var.j == null && ri1Var2.j == null && ri1Var3.j == null && ri1Var4.j == null && ri1Var5.j == null && ri1Var6.j == null) ? false : true;
    }

    @Override // defpackage.x63, defpackage.w63
    public ri1 getFieldReader(long j) {
        if (j == this.F) {
            return this.z;
        }
        if (j == this.G) {
            return this.A;
        }
        if (j == this.H) {
            return this.B;
        }
        if (j == this.I) {
            return this.C;
        }
        if (j == this.J) {
            return this.D;
        }
        if (j == this.K) {
            return this.E;
        }
        return null;
    }

    @Override // defpackage.x63, defpackage.w63
    public ri1 getFieldReaderLCase(long j) {
        if (j == this.L) {
            return this.z;
        }
        if (j == this.M) {
            return this.A;
        }
        if (j == this.N) {
            return this.B;
        }
        if (j == this.O) {
            return this.C;
        }
        if (j == this.P) {
            return this.D;
        }
        if (j == this.Q) {
            return this.E;
        }
        return null;
    }

    @Override // defpackage.x63
    public void h(Object obj) {
        this.z.e(obj);
        this.A.e(obj);
        this.B.e(obj);
        this.C.e(obj);
        this.D.e(obj);
        this.E.e(obj);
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
            if (iQ2 > 1) {
                this.A.z(xf2Var, obj2);
                if (iQ2 > 2) {
                    this.B.z(xf2Var, obj2);
                    if (iQ2 > 3) {
                        this.C.z(xf2Var, obj2);
                        if (iQ2 > 4) {
                            this.D.z(xf2Var, obj2);
                            if (iQ2 > 5) {
                                this.E.z(xf2Var, obj2);
                                for (int i = 6; i < iQ2; i++) {
                                    xf2Var.P2();
                                }
                            }
                        }
                    }
                }
            }
        }
        Function function = this.d;
        return function != null ? function.apply(obj2) : obj2;
    }

    @Override // defpackage.x63, defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!this.j) {
            xf2Var.X(this.b);
        }
        if (xf2Var.t0()) {
            Object obj2 = this.c.get();
            int iQ2 = xf2Var.Q2();
            if (iQ2 > 0) {
                this.z.z(xf2Var, obj2);
                if (iQ2 > 1) {
                    this.A.z(xf2Var, obj2);
                    if (iQ2 > 2) {
                        this.B.z(xf2Var, obj2);
                        if (iQ2 > 3) {
                            this.C.z(xf2Var, obj2);
                            if (iQ2 > 4) {
                                this.D.z(xf2Var, obj2);
                                if (iQ2 > 5) {
                                    this.E.z(xf2Var, obj2);
                                    for (int i = 6; i < iQ2; i++) {
                                        xf2Var.P2();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Function function = this.d;
            return function != null ? function.apply(obj2) : obj2;
        }
        w63 w63VarT = xf2Var.T(this.b, this.g, this.e | j);
        if (w63VarT != null && w63VarT.getObjectClass() != this.b) {
            return w63VarT.readJSONBObject(xf2Var, type, obj, j);
        }
        Object objAllocateInstance = null;
        if (!xf2Var.S0((byte) -90)) {
            he2.a(xf2Var.s0("expect object, but " + wd2.a(xf2Var.o0())));
            return null;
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
        }
        if (objAllocateInstance != null && this.i) {
            h(objAllocateInstance);
        }
        while (!xf2Var.S0((byte) -91)) {
            long jK1 = xf2Var.K1();
            if (jK1 != 0) {
                if (jK1 == this.F) {
                    this.z.z(xf2Var, objAllocateInstance);
                } else if (jK1 == this.G) {
                    this.A.z(xf2Var, objAllocateInstance);
                } else if (jK1 == this.H) {
                    this.B.z(xf2Var, objAllocateInstance);
                } else if (jK1 == this.I) {
                    this.C.z(xf2Var, objAllocateInstance);
                } else if (jK1 == this.J) {
                    this.D.z(xf2Var, objAllocateInstance);
                } else if (jK1 == this.K) {
                    this.E.z(xf2Var, objAllocateInstance);
                } else if (xf2Var.K0(this.e | j)) {
                    long jH0 = xf2Var.h0();
                    if (jH0 == this.L) {
                        this.z.z(xf2Var, objAllocateInstance);
                    } else if (jH0 == this.M) {
                        this.A.z(xf2Var, objAllocateInstance);
                    } else if (jH0 == this.N) {
                        this.B.z(xf2Var, objAllocateInstance);
                    } else if (jH0 == this.O) {
                        this.C.z(xf2Var, objAllocateInstance);
                    } else if (jH0 == this.P) {
                        this.D.z(xf2Var, objAllocateInstance);
                    } else if (jH0 == this.Q) {
                        this.E.z(xf2Var, objAllocateInstance);
                    } else {
                        c(xf2Var, objAllocateInstance);
                    }
                } else {
                    c(xf2Var, objAllocateInstance);
                }
            }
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
            return readJSONBObject(xf2Var, type, obj, j);
        }
        if (xf2Var.Z0()) {
            xf2Var.Q0();
            return null;
        }
        long jY = xf2Var.Y(this.e | j);
        if (xf2Var.t0()) {
            if ((xf2$d.SupportArrayToBean.mask & jY) == 0) {
                return d(xf2Var, type, obj, jY);
            }
            xf2Var.P0();
            Object obj2 = this.c.get();
            if (this.i) {
                h(obj2);
            }
            this.z.z(xf2Var, obj2);
            this.A.z(xf2Var, obj2);
            this.B.z(xf2Var, obj2);
            this.C.z(xf2Var, obj2);
            this.D.z(xf2Var, obj2);
            this.E.z(xf2Var, obj2);
            if (!xf2Var.O0()) {
                he2.a(xf2Var.s0("array to bean end error"));
                return null;
            }
            xf2Var.Q0();
            Function function = this.d;
            return function != null ? function.apply(obj2) : obj2;
        }
        xf2Var.c1();
        Object objApply = this.c.get();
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
            } else if (jK1 == this.F) {
                this.z.z(xf2Var, objApply);
            } else if (jK1 == this.G) {
                this.A.z(xf2Var, objApply);
            } else if (jK1 == this.H) {
                this.B.z(xf2Var, objApply);
            } else if (jK1 == this.I) {
                this.C.z(xf2Var, objApply);
            } else if (jK1 == this.J) {
                this.D.z(xf2Var, objApply);
            } else if (jK1 == this.K) {
                this.E.z(xf2Var, objApply);
            } else if (xf2Var.K0(this.e | j)) {
                long jH0 = xf2Var.h0();
                if (jH0 == this.L) {
                    this.z.z(xf2Var, objApply);
                } else if (jH0 == this.M) {
                    this.A.z(xf2Var, objApply);
                } else if (jH0 == this.N) {
                    this.B.z(xf2Var, objApply);
                } else if (jH0 == this.O) {
                    this.C.z(xf2Var, objApply);
                } else if (jH0 == this.P) {
                    this.D.z(xf2Var, objApply);
                } else if (jH0 == this.Q) {
                    this.E.z(xf2Var, objApply);
                } else {
                    c(xf2Var, objApply);
                }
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

    public s63(Class cls, Supplier supplier, long j, eg2 eg2Var, Function function, ri1 ri1Var, ri1 ri1Var2, ri1 ri1Var3, ri1 ri1Var4, ri1 ri1Var5, ri1 ri1Var6) {
        this(cls, null, null, j, eg2Var, supplier, function, ri1Var, ri1Var2, ri1Var3, ri1Var4, ri1Var5, ri1Var6);
    }
}
