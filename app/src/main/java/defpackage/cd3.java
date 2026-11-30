package defpackage;

import java.lang.reflect.Type;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cd3 extends x63 {
    public cd3(Class cls, String str, String str2, long j, Supplier supplier, Function function, ri1[] ri1VarArr) {
        super(cls, str, str2, j, null, supplier, function, ri1VarArr);
    }

    @Override // defpackage.x63, defpackage.w63
    public Object createInstance(Map map, long j) {
        return c55.z(this.b, map instanceof ie2 ? (ie2) map : new ie2(map));
    }

    @Override // defpackage.x63, defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Z0()) {
            return null;
        }
        w63 w63VarT = xf2Var.T(this.b, this.g, this.e | j);
        if (w63VarT != null && w63VarT.getObjectClass() != this.b) {
            return w63VarT.readJSONBObject(xf2Var, type, obj, j);
        }
        if (xf2Var.t0()) {
            if (xf2Var.H0()) {
                return readArrayMappingJSONBObject(xf2Var, type, obj, j);
            }
            he2.a(xf2Var.s0("expect object, but " + wd2.a(xf2Var.o0())));
            return null;
        }
        xf2Var.c1();
        ie2 ie2Var = new ie2();
        int i = 0;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (jK1 == this.n && i == 0) {
                long jI2 = xf2Var.I2();
                xf2$c xf2_cB0 = xf2Var.b0();
                w63 w63VarAutoType = autoType(xf2_cB0, jI2);
                if (w63VarAutoType == null) {
                    String strM0 = xf2Var.m0();
                    w63 w63VarL = xf2_cB0.l(strM0, null);
                    if (w63VarL == null) {
                        he2.a(xf2Var.s0("auotype not support : " + strM0));
                        return null;
                    }
                    w63VarAutoType = w63VarL;
                }
                if (w63VarAutoType != this) {
                    xf2Var.M2(true);
                    return w63VarAutoType.readJSONBObject(xf2Var, type, obj, j);
                }
            } else if (jK1 != 0) {
                ri1 fieldReader = getFieldReader(jK1);
                if (fieldReader == null && xf2Var.K0(this.e | j)) {
                    fieldReader = getFieldReaderLCase(xf2Var.h0());
                }
                if (fieldReader == null) {
                    ie2Var.put(xf2Var.c0(), xf2Var.w1());
                } else {
                    ie2Var.put(fieldReader.b, fieldReader.y(xf2Var));
                }
            }
            i++;
        }
        Object objZ = c55.z(this.b, ie2Var);
        eg2 eg2Var = this.k;
        if (eg2Var != null) {
            eg2Var.j(objZ);
        }
        return objZ;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0127  */
    /* JADX WARN: Code duplicated, block: B:84:0x0143  */
    /* JADX WARN: Code duplicated, block: B:85:0x014f  */
    @Override // defpackage.m83, defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        ri1 fieldReader;
        String strM0;
        Class clsApply;
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, j);
        }
        if (xf2Var.Z0()) {
            xf2Var.Q0();
            return null;
        }
        if (xf2Var.t0() && xf2Var.I0(getFeatures() | j)) {
            return readArrayMappingObject(xf2Var, type, obj, j);
        }
        ie2 ie2Var = new ie2();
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
        int i = 0;
        while (!xf2Var.b1()) {
            xf2$c xf2_cB0 = xf2Var.b0();
            long jK1 = xf2Var.K1();
            xf2$a xf2_aD = xf2_cB0.d();
            if (i == 0 && jK1 == getTypeKeyHash()) {
                long features = j | getFeatures() | xf2_cB0.h();
                if ((xf2$d.SupportAutoType.mask & features) == 0 && xf2_aD == null) {
                    fieldReader = getFieldReader(jK1);
                    if (fieldReader == null) {
                        fieldReader = getFieldReaderLCase(xf2Var.h0());
                    }
                    if (fieldReader == null) {
                        ie2Var.put(xf2Var.c0(), xf2Var.w1());
                    } else {
                        ie2Var.put(fieldReader.b, fieldReader.y(xf2Var));
                    }
                } else {
                    long jG2 = xf2Var.G2();
                    w63 w63VarJ = (xf2_aD == null || xf2_aD.apply(jG2, this.b, features) != null || (clsApply = xf2_aD.apply(xf2Var.m0(), this.b, features)) == null) ? null : xf2_cB0.j(clsApply);
                    if (w63VarJ == null) {
                        w63VarJ = autoType(xf2_cB0, jG2);
                    }
                    if (w63VarJ == null) {
                        String strM1 = xf2Var.m0();
                        w63 w63VarM = xf2_cB0.m(strM1, this.b, features);
                        if (w63VarM == null) {
                            he2.a(xf2Var.s0("No suitable ObjectReader found for" + strM1));
                            return null;
                        }
                        w63VarJ = w63VarM;
                        strM0 = strM1;
                    } else {
                        strM0 = null;
                    }
                    if (w63VarJ != this) {
                        ri1 fieldReader2 = w63VarJ.getFieldReader(jK1);
                        if (fieldReader2 != null && strM0 == null) {
                            strM0 = xf2Var.m0();
                        }
                        String str = strM0;
                        Object object = w63VarJ.readObject(xf2Var, null, null, j | getFeatures());
                        if (fieldReader2 != null) {
                            fieldReader2.c(object, str);
                        }
                        return object;
                    }
                }
            } else {
                fieldReader = getFieldReader(jK1);
                if (fieldReader == null && xf2Var.K0(j | getFeatures())) {
                    fieldReader = getFieldReaderLCase(xf2Var.h0());
                }
                if (fieldReader == null) {
                    ie2Var.put(xf2Var.c0(), xf2Var.w1());
                } else {
                    ie2Var.put(fieldReader.b, fieldReader.y(xf2Var));
                }
            }
            i++;
        }
        xf2Var.Q0();
        Object objZ = c55.z(this.b, ie2Var);
        Function buildFunction = getBuildFunction();
        if (buildFunction != null) {
            objZ = buildFunction.apply(objZ);
        }
        eg2 eg2Var = this.k;
        if (eg2Var != null) {
            eg2Var.j(objZ);
        }
        return objZ;
    }

    @Override // defpackage.x63, defpackage.w63
    public Object createInstance(long j) {
        return c55.z(this.b, new ie2());
    }
}
