package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class id3 extends x63 {
    public id3(Class cls, Supplier supplier, String str, Class[] clsArr, String[] strArr, Class cls2, ri1... ri1VarArr) {
        super(cls, str, null, xf2$d.SupportAutoType.mask, null, supplier, null, clsArr, strArr, cls2, ri1VarArr);
    }

    @Override // defpackage.x63, defpackage.w63
    public Object createInstance(long j) {
        Supplier supplier = this.c;
        if (supplier == null) {
            return null;
        }
        return supplier.get();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:129:0x020e  */
    /* JADX WARN: Code duplicated, block: B:131:0x021f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0223  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x012b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0185  */
    /* JADX WARN: Code duplicated, block: B:94:0x018b  */
    @Override // defpackage.m83, defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        w63 w63Var;
        int i;
        ri1 fieldReader;
        Object objW2;
        Object objM0;
        long j2;
        long j3;
        w63 w63VarAutoType;
        String strM0;
        ri1 fieldReader2;
        Object obj2;
        Object object;
        w63 w63VarM;
        Type type2;
        Class clsApply;
        Enum enumB;
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, j);
        }
        if (!this.j) {
            xf2Var.X(this.b);
        }
        w63 w63Var2 = null;
        if (xf2Var.Z0()) {
            xf2Var.Q0();
            return null;
        }
        int i2 = 0;
        if (!xf2Var.F0()) {
            xf2$f xf2_fM0 = xf2Var.M0();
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
            Object objApply = null;
            while (!xf2Var.b1()) {
                xf2$c xf2_cB0 = xf2Var.b0();
                long jK1 = xf2Var.K1();
                xf2$a xf2_aD = xf2_cB0.d();
                if (jK1 == getTypeKeyHash()) {
                    long features = j | getFeatures() | xf2_cB0.h();
                    if ((features & xf2$d.SupportAutoType.mask) == j4 && xf2_aD == null) {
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
                    } else {
                        long jG2 = xf2Var.G2();
                        if (jG2 == -1 && xf2Var.C0()) {
                            objW2 = xf2Var.w2();
                            String string = objW2.toString();
                            objM0 = string;
                            jG2 = wq1.a(string);
                        } else {
                            objW2 = w63Var2;
                            objM0 = objW2;
                        }
                        if (xf2_aD != null) {
                            Class clsApply2 = xf2_aD.apply(jG2, this.b, features);
                            w63Var = w63Var2;
                            i = i2;
                            j2 = jG2;
                            j3 = features;
                            if (clsApply2 == null && (clsApply = xf2_aD.apply(xf2Var.m0(), this.b, j3)) != null) {
                                w63VarAutoType = xf2_cB0.j(clsApply);
                            }
                            if (w63VarAutoType == null) {
                                w63VarAutoType = autoType(xf2_cB0, j2);
                            }
                            if (w63VarAutoType == null) {
                                strM0 = xf2Var.m0();
                                w63VarM = xf2_cB0.m(strM0, this.b, j3);
                                if (w63VarM == null && (type2 = this.x) != null) {
                                    w63VarM = xf2_cB0.j(type2);
                                }
                                w63VarAutoType = w63VarM;
                                if (w63VarAutoType == null) {
                                    he2.a(xf2Var.s0("No suitable ObjectReader found for" + strM0));
                                    return w63Var;
                                }
                            } else {
                                strM0 = w63Var;
                            }
                            if (w63VarAutoType == this) {
                                fieldReader2 = w63VarAutoType.getFieldReader(jK1);
                                if (fieldReader2 == null && strM0 == null) {
                                    if (objM0 == null) {
                                        objM0 = xf2Var.m0();
                                    }
                                    obj2 = objM0;
                                } else {
                                    obj2 = strM0;
                                }
                                if (i != 0) {
                                    xf2Var.L2(xf2_fM0);
                                }
                                object = w63VarAutoType.readObject(xf2Var, type, obj, j | getFeatures());
                                if (fieldReader2 != null) {
                                    if (objW2 != null) {
                                        fieldReader2.c(object, objW2);
                                        return object;
                                    }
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
                        w63VarAutoType = w63Var;
                        if (w63VarAutoType == null) {
                            w63VarAutoType = autoType(xf2_cB0, j2);
                        }
                        if (w63VarAutoType == null) {
                            strM0 = xf2Var.m0();
                            w63VarM = xf2_cB0.m(strM0, this.b, j3);
                            if (w63VarM == null) {
                                w63VarM = xf2_cB0.j(type2);
                            }
                            w63VarAutoType = w63VarM;
                            if (w63VarAutoType == null) {
                                he2.a(xf2Var.s0("No suitable ObjectReader found for" + strM0));
                                return w63Var;
                            }
                        } else {
                            strM0 = w63Var;
                        }
                        if (w63VarAutoType == this) {
                            fieldReader2 = w63VarAutoType.getFieldReader(jK1);
                            if (fieldReader2 == null) {
                                obj2 = strM0;
                            } else {
                                obj2 = strM0;
                            }
                            if (i != 0) {
                                xf2Var.L2(xf2_fM0);
                            }
                            object = w63VarAutoType.readObject(xf2Var, type, obj, j | getFeatures());
                            if (fieldReader2 != null) {
                                if (objW2 != null) {
                                    fieldReader2.c(object, objW2);
                                    return object;
                                }
                                fieldReader2.c(object, obj2);
                            }
                            return object;
                        }
                    }
                } else {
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
                }
                i2 = i + 1;
                w63Var2 = w63Var;
                j4 = 0;
            }
            if (objApply == null) {
                objApply = createInstance(xf2Var.b0().h() | j);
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
        long jI2 = xf2Var.I2();
        while (true) {
            Class[] clsArr = this.v;
            if (i2 >= clsArr.length) {
                he2.a(xf2Var.s0("not support input " + xf2Var.m0()));
                return null;
            }
            Class cls = clsArr[i2];
            if (Enum.class.isAssignableFrom(cls)) {
                w63 w63VarJ0 = xf2Var.j0(cls);
                if (w63VarJ0 instanceof x93) {
                    enumB = ((x93) w63VarJ0).b(jI2);
                } else {
                    enumB = w63VarJ0 instanceof w93 ? ((w93) w63VarJ0).b(jI2) : null;
                }
                if (enumB != null) {
                    return enumB;
                }
            }
            i2++;
        }
    }
}
