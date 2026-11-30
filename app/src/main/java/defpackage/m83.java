package defpackage;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class m83 implements w63 {
    public final Class b;
    public final Supplier c;
    public final Function d;
    public final long e;
    public final String f;
    public final long g;
    public ri1 h;
    public boolean i;
    public final boolean j;
    public final eg2 k;
    public xf2$a l;

    public m83(Class cls, Supplier supplier, String str, long j, eg2 eg2Var, Function function) {
        if (str == null && cls != null) {
            str = c55.o(cls);
        }
        this.b = cls;
        this.c = supplier;
        this.d = function;
        this.e = j;
        this.f = str;
        this.g = str != null ? wq1.a(str) : 0L;
        this.k = eg2Var;
        this.j = cls != null && Serializable.class.isAssignableFrom(cls);
    }

    public final w63 a(xf2 xf2Var, Class cls, long j) {
        if (xf2Var.Y0()) {
            long jG2 = xf2Var.G2();
            xf2$c xf2_cB0 = xf2Var.b0();
            long jY = xf2Var.Y(j | this.e);
            xf2$a xf2_aD = xf2_cB0.d();
            if (xf2_aD != null) {
                Class clsApply = xf2_aD.apply(jG2, cls, j);
                if (clsApply == null) {
                    String strM0 = xf2Var.m0();
                    Class<?> clsApply2 = xf2_aD.apply(strM0, cls, j);
                    if (cls.isAssignableFrom(clsApply2)) {
                        clsApply = clsApply2;
                    } else {
                        if ((xf2Var.Y(j) & xf2$d.IgnoreAutoTypeNotMatch.mask) == 0) {
                            uf2.a("type not match. ", strM0, " -> ", cls.getName());
                            return null;
                        }
                        clsApply = cls;
                    }
                }
                return xf2_cB0.j(clsApply);
            }
            w63 w63VarK0 = xf2Var.k0(jG2, cls, j);
            if (w63VarK0 != null) {
                Class<?> objectClass = w63VarK0.getObjectClass();
                if (cls != null && objectClass != null && !cls.isAssignableFrom(objectClass)) {
                    if ((xf2$d.IgnoreAutoTypeNotMatch.mask & jY) != 0) {
                        return xf2_cB0.j(cls);
                    }
                    uf2.a("type not match. ", this.f, " -> ", cls.getName());
                    return null;
                }
                if (jG2 == this.g) {
                    return this;
                }
                if ((xf2$d.SupportAutoType.mask & jY) == 0) {
                    return null;
                }
                return w63VarK0;
            }
            he2.a(xf2Var.s0("auotype not support"));
        }
        return null;
    }

    @Override // defpackage.w63
    public void acceptExtra(Object obj, String str, Object obj2) {
        ri1 ri1Var = this.h;
        if (ri1Var == null || obj == null) {
            return;
        }
        ri1Var.f(obj, str, obj2);
    }

    public abstract void b(Object obj);

    public void c(xf2 xf2Var, Object obj) {
        ri1 fieldReaderLCase;
        ri1 ri1Var = this.h;
        if (ri1Var != null && obj != null) {
            ri1Var.x(xf2Var, obj);
            return;
        }
        if ((xf2Var.Y(this.e) & xf2$d.SupportSmartMatch.mask) != 0) {
            String strC0 = xf2Var.c0();
            if (strC0.startsWith("is") && (fieldReaderLCase = getFieldReaderLCase(wq1.b(strC0.substring(2)))) != null && fieldReaderLCase.c == Boolean.class) {
                fieldReaderLCase.z(xf2Var, obj);
                return;
            }
        }
        ld1 ld1VarG = xf2Var.b0().g();
        if (ld1VarG == null) {
            xf2Var.P2();
        } else {
            String strC1 = xf2Var.c0();
            ld1VarG.processExtra(obj, strC1, xf2Var.r1(ld1VarG.getType(strC1)));
        }
    }

    public Object d(xf2 xf2Var, Type type, Object obj, long j) {
        String str = "expect {, but [, class " + this.f;
        if (obj != null) {
            str = str + ", parent fieldName " + obj;
        }
        String strS0 = xf2Var.s0(str);
        if ((xf2Var.Y(j) & xf2$d.SupportSmartMatch.mask) != 0) {
            if (type == null) {
                type = this.b;
            }
            List listY1 = xf2Var.y1(type);
            if (listY1.size() == 1) {
                return listY1.get(0);
            }
        }
        he2.a(strS0);
        return null;
    }

    public void e(xf2 xf2Var, Object obj, long j) {
        if (xf2Var.Z0()) {
            xf2Var.Q0();
            return;
        }
        if (!xf2Var.c1()) {
            he2.a(xf2Var.r0());
            return;
        }
        while (!xf2Var.b1()) {
            ri1 fieldReader = getFieldReader(xf2Var.K1());
            if (fieldReader == null && xf2Var.K0(getFeatures() | j)) {
                fieldReader = getFieldReaderLCase(xf2Var.h0());
            }
            if (fieldReader == null) {
                c(xf2Var, obj);
            } else {
                fieldReader.z(xf2Var, obj);
            }
        }
        xf2Var.Q0();
        eg2 eg2Var = this.k;
        if (eg2Var != null) {
            eg2Var.j(obj);
        }
    }

    public void f(xf2$a xf2_a) {
        this.l = xf2_a;
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0194  */
    /* JADX WARN: Code duplicated, block: B:101:0x0198  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:74:0x0119  */
    /* JADX WARN: Code duplicated, block: B:76:0x011f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:90:0x0163  */
    /* JADX WARN: Code duplicated, block: B:98:0x0183  */
    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        w63 w63Var;
        int i;
        ri1 fieldReader;
        long j2;
        long j3;
        w63 w63VarM;
        String strM0;
        ri1 fieldReader2;
        Object obj2;
        Object object;
        Class clsApply;
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, j);
        }
        w63 w63Var2 = null;
        if (xf2Var.a1()) {
            xf2Var.Q0();
            return null;
        }
        long jY = xf2Var.Y(getFeatures() | j);
        long j4 = 0;
        if (xf2Var.t0()) {
            return (xf2$d.SupportArrayToBean.mask & jY) != 0 ? readArrayMappingObject(xf2Var, type, obj, j) : d(xf2Var, type, obj, jY);
        }
        if (!xf2Var.c1()) {
            char cU = xf2Var.U();
            if (cU == 't' || cU == 'f') {
                xf2Var.F1();
                return null;
            }
            if (cU != '\"' && cU != '\'' && cU != '}') {
                he2.a(xf2Var.r0());
                return null;
            }
        }
        int i2 = 0;
        Object objApply = null;
        while (!xf2Var.b1()) {
            xf2$c xf2_cB0 = xf2Var.b0();
            long jK1 = xf2Var.K1();
            xf2$a xf2_aD = this.l;
            if (xf2_aD == null) {
                xf2_aD = xf2_cB0.d();
            }
            xf2$a xf2_a = xf2_aD;
            if (i2 == 0 && jK1 == getTypeKeyHash()) {
                long features = j | getFeatures() | xf2_cB0.h();
                if ((features & xf2$d.SupportAutoType.mask) == j4 && xf2_a == null) {
                    w63Var = w63Var2;
                    i = i2;
                    fieldReader = getFieldReader(jK1);
                    if (fieldReader == null) {
                        fieldReader = getFieldReaderLCase(xf2Var.h0());
                    }
                    if (objApply == null) {
                        objApply = createInstance(xf2Var.b0().h() | j);
                    }
                    if (fieldReader == null) {
                        c(xf2Var, objApply);
                    } else {
                        fieldReader.z(xf2Var, objApply);
                    }
                } else {
                    long jG2 = xf2Var.G2();
                    if (xf2_a != null) {
                        Class clsApply2 = xf2_a.apply(jG2, this.b, features);
                        w63Var = w63Var2;
                        i = i2;
                        j2 = jG2;
                        j3 = features;
                        if (clsApply2 == null && (clsApply = xf2_a.apply(xf2Var.m0(), this.b, j3)) != null) {
                            w63VarM = xf2_cB0.j(clsApply);
                        }
                        if (w63VarM == null) {
                            w63VarM = autoType(xf2_cB0, j2);
                        }
                        if (w63VarM == null) {
                            strM0 = xf2Var.m0();
                            w63VarM = xf2_cB0.m(strM0, this.b, j3);
                            if (w63VarM == null) {
                                he2.a(xf2Var.s0("No suitable ObjectReader found for" + strM0));
                                return w63Var;
                            }
                        } else {
                            strM0 = w63Var;
                        }
                        if (w63VarM == this) {
                            fieldReader2 = w63VarM.getFieldReader(jK1);
                            if (fieldReader2 != null && strM0 == null) {
                                strM0 = xf2Var.m0();
                            }
                            obj2 = strM0;
                            object = w63VarM.readObject(xf2Var, null, null, j | getFeatures());
                            if (fieldReader2 != null) {
                                fieldReader2.c(object, obj2);
                            }
                            return object;
                        }
                    } else {
                        w63Var = w63Var2;
                        i = i2;
                        j2 = jG2;
                        j3 = features;
                    }
                    w63VarM = w63Var;
                    if (w63VarM == null) {
                        w63VarM = autoType(xf2_cB0, j2);
                    }
                    if (w63VarM == null) {
                        strM0 = xf2Var.m0();
                        w63VarM = xf2_cB0.m(strM0, this.b, j3);
                        if (w63VarM == null) {
                            he2.a(xf2Var.s0("No suitable ObjectReader found for" + strM0));
                            return w63Var;
                        }
                    } else {
                        strM0 = w63Var;
                    }
                    if (w63VarM == this) {
                        fieldReader2 = w63VarM.getFieldReader(jK1);
                        if (fieldReader2 != null) {
                            strM0 = xf2Var.m0();
                        }
                        obj2 = strM0;
                        object = w63VarM.readObject(xf2Var, null, null, j | getFeatures());
                        if (fieldReader2 != null) {
                            fieldReader2.c(object, obj2);
                        }
                        return object;
                    }
                }
            } else {
                w63Var = w63Var2;
                i = i2;
                fieldReader = getFieldReader(jK1);
                if (fieldReader == null && xf2Var.K0(j | getFeatures())) {
                    fieldReader = getFieldReaderLCase(xf2Var.h0());
                }
                if (objApply == null) {
                    objApply = createInstance(xf2Var.b0().h() | j);
                }
                if (fieldReader == null) {
                    c(xf2Var, objApply);
                } else {
                    fieldReader.z(xf2Var, objApply);
                }
            }
            i2 = i + 1;
            w63Var2 = w63Var;
            j4 = 0;
        }
        if (objApply == null && (objApply = createInstance(xf2Var.b0().h() | j)) != null && (xf2$d.InitStringFieldAsEmpty.mask & jY) != j4) {
            b(objApply);
        }
        xf2Var.Q0();
        Function buildFunction = getBuildFunction();
        if (buildFunction != null) {
            objApply = buildFunction.apply(objApply);
        }
        eg2 eg2Var = this.k;
        if (eg2Var != null) {
            eg2Var.j(objApply);
        }
        return objApply;
    }
}
