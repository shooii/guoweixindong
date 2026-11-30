package defpackage;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class oc3 extends gd3 {
    public static final oc3 c = new oc3();

    public oc3() {
        super(Object.class);
    }

    @Override // defpackage.w63
    public Object createInstance(Map map, long j) {
        hd3 hd3VarI = ce2.i();
        Object obj = map.get(getTypeKey());
        if (obj instanceof String) {
            String str = (String) obj;
            w63 w63VarAutoType = (xf2$d.SupportAutoType.mask & j) != 0 ? autoType(hd3VarI, wq1.a(str)) : null;
            if (w63VarAutoType == null && (w63VarAutoType = hd3VarI.o(str, getObjectClass(), getFeatures() | j)) == null) {
                he2.a("No suitable ObjectReader found for".concat(str));
                return null;
            }
            if (w63VarAutoType != this) {
                return w63VarAutoType.createInstance(map, j);
            }
        }
        return map;
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        w63 w63VarT;
        byte bO0 = xf2Var.o0();
        if (bO0 >= 73 && bO0 <= 125) {
            return xf2Var.E2();
        }
        if (bO0 == -110 && (w63VarT = xf2Var.T(Object.class, 0L, j)) != null) {
            return w63VarT.readJSONBObject(xf2Var, type, obj, j);
        }
        if (bO0 != -81) {
            return xf2Var.w1();
        }
        xf2Var.N0();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:171:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:65:0x0135  */
    /* JADX WARN: Code duplicated, block: B:71:0x0144  */
    /* JADX WARN: Code duplicated, block: B:73:0x014a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x015a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0173  */
    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        long j2;
        String strE2;
        long jK1;
        Object obj2;
        Map map;
        Map map2;
        int i;
        Object objJ1;
        char cU;
        Object objE2;
        Object objPut;
        char cU2;
        w63 w63VarL;
        Class objectClass;
        Class<?> clsLoadClass;
        if (xf2Var.A0()) {
            return xf2Var.w1();
        }
        xf2$c xf2_cB0 = xf2Var.b0();
        char c2 = 'f';
        char c3 = 'S';
        char c4 = '+';
        if (!xf2Var.D0()) {
            char cU3 = xf2Var.U();
            if (cU3 == '/') {
                xf2Var.N2();
                cU3 = xf2Var.U();
            }
            if (cU3 == '\"' || cU3 == '\'') {
                return xf2Var.E2();
            }
            if (cU3 != '+') {
                if (cU3 == 'S') {
                    if (!xf2Var.d1()) {
                        he2.a(xf2Var.r0());
                        return null;
                    }
                    HashSet hashSet = new HashSet();
                    xf2Var.s1(hashSet);
                    return hashSet;
                }
                if (cU3 == '[') {
                    return xf2Var.x1();
                }
                if (cU3 != 'f') {
                    if (cU3 == 'n') {
                        return xf2Var.v2();
                    }
                    if (cU3 != 't') {
                        if (cU3 != '-' && cU3 != '.') {
                            switch (cU3) {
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
                    }
                }
                return Boolean.valueOf(xf2Var.F1());
            }
            return xf2Var.w2();
        }
        xf2Var.c1();
        if (xf2Var.F0()) {
            jK1 = xf2Var.K1();
            if (jK1 == w63.a) {
                if (xf2_cB0.r(xf2$d.SupportAutoType)) {
                    j2 = 0;
                    w63VarL = xf2_cB0.k(xf2Var.G2());
                    if (w63VarL == null || (objectClass = w63VarL.getObjectClass()) == null) {
                        strE2 = null;
                    } else {
                        ClassLoader classLoader = objectClass.getClassLoader();
                        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                        if (classLoader != contextClassLoader) {
                            strE2 = xf2Var.m0();
                            if (contextClassLoader == null) {
                                try {
                                    contextClassLoader = oc3.class.getClassLoader();
                                } catch (ClassNotFoundException unused) {
                                    clsLoadClass = null;
                                }
                            }
                            clsLoadClass = contextClassLoader.loadClass(strE2);
                            if (!objectClass.equals(clsLoadClass)) {
                                w63VarL = xf2_cB0.j(clsLoadClass);
                            }
                        } else {
                            strE2 = null;
                        }
                    }
                    if (w63VarL == null) {
                        strE2 = xf2Var.m0();
                        w63VarL = xf2_cB0.l(strE2, null);
                    }
                } else {
                    j2 = 0;
                    strE2 = xf2Var.E2();
                    w63VarL = xf2_cB0.l(strE2, null);
                    if (w63VarL == null && xf2Var.b0().r(xf2$d.ErrorOnNotSupportAutoType)) {
                        he2.a(xf2Var.s0("autoType not support : " + strE2));
                        return null;
                    }
                }
                if (w63VarL != null) {
                    xf2Var.M2(true);
                    return w63VarL.readObject(xf2Var, type, obj, j);
                }
            } else {
                j2 = 0;
                strE2 = null;
            }
        } else {
            j2 = 0;
            strE2 = null;
            jK1 = 0;
        }
        Supplier supplierN = xf2Var.b0().n();
        if (supplierN == null) {
            obj2 = null;
            if (((j | xf2_cB0.h()) & xf2$d.UseNativeObject.mask) != j2) {
                map2 = new HashMap();
            } else {
                map = (Map) hc3.s.createInstance(xf2Var.Y(j));
            }
            if (strE2 != null) {
                if (!strE2.equals("java.util.ImmutableCollections$Map1") && !strE2.equals("java.util.ImmutableCollections$MapN")) {
                    map.put("@type", strE2);
                }
                jK1 = j2;
            }
            i = 0;
            while (!xf2Var.b1()) {
                if (i != 0 && strE2 == null && jK1 != j2) {
                    objJ1 = xf2Var.c0();
                } else if (xf2Var.C0()) {
                    objJ1 = xf2Var.w2();
                    xf2Var.T0(':');
                } else {
                    objJ1 = xf2Var.J1();
                }
                if (objJ1 == null) {
                    cU2 = xf2Var.U();
                    if (cU2 != '{' || cU2 == '[') {
                        objJ1 = xf2Var.w1();
                        if (!xf2Var.T0(':')) {
                            he2.a(xf2Var.s0("illegal input"));
                            return obj2;
                        }
                    } else {
                        objJ1 = xf2Var.M1();
                        if (xf2Var.U() == ':') {
                            xf2Var.N0();
                        }
                    }
                }
                Object obj3 = objJ1;
                cU = xf2Var.U();
                if (cU != '\"' || cU == '\'') {
                    objE2 = xf2Var.E2();
                } else if (cU == c4) {
                    objE2 = xf2Var.w2();
                } else if (cU != c3) {
                    if (cU == '[') {
                        objE2 = xf2Var.x1();
                    } else if (cU == c2) {
                        objE2 = Boolean.valueOf(xf2Var.F1());
                    } else if (cU == 'n') {
                        xf2Var.u2();
                        objE2 = obj2;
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
                                    return obj2;
                            }
                        }
                        objE2 = xf2Var.w2();
                    } else {
                        objE2 = xf2Var.y2();
                    }
                } else {
                    if (!xf2Var.d1()) {
                        he2.a(xf2Var.r0());
                        return obj2;
                    }
                    objE2 = xf2Var.q1(HashSet.class);
                }
                objPut = map.put(obj3, objE2);
                if (objPut == null && ((j | xf2_cB0.h()) & xf2$d.DuplicateKeyValueAsArray.mask) != j2) {
                    if (objPut instanceof Collection) {
                        ((Collection) objPut).add(objE2);
                        map.put(obj3, objPut);
                    } else {
                        map.put(obj3, vd2.of(objPut, objE2));
                    }
                }
                i++;
                c2 = 'f';
                c3 = 'S';
                c4 = '+';
            }
            xf2Var.Q0();
            return map;
        }
        map2 = (Map) supplierN.get();
        obj2 = null;
        map = map2;
        if (strE2 != null) {
            if (!strE2.equals("java.util.ImmutableCollections$Map1")) {
                map.put("@type", strE2);
            }
            jK1 = j2;
        }
        i = 0;
        while (!xf2Var.b1()) {
            if (i != 0) {
                if (xf2Var.C0()) {
                    objJ1 = xf2Var.w2();
                    xf2Var.T0(':');
                } else {
                    objJ1 = xf2Var.J1();
                }
            } else if (xf2Var.C0()) {
                objJ1 = xf2Var.w2();
                xf2Var.T0(':');
            } else {
                objJ1 = xf2Var.J1();
            }
            if (objJ1 == null) {
                cU2 = xf2Var.U();
                if (cU2 != '{') {
                    objJ1 = xf2Var.w1();
                    if (!xf2Var.T0(':')) {
                        he2.a(xf2Var.s0("illegal input"));
                        return obj2;
                    }
                } else {
                    objJ1 = xf2Var.w1();
                    if (!xf2Var.T0(':')) {
                        he2.a(xf2Var.s0("illegal input"));
                        return obj2;
                    }
                }
            }
            Object obj4 = objJ1;
            cU = xf2Var.U();
            if (cU != '\"') {
                objE2 = xf2Var.E2();
            } else {
                objE2 = xf2Var.E2();
            }
            objPut = map.put(obj4, objE2);
            if (objPut == null) {
            }
            i++;
            c2 = 'f';
            c3 = 'S';
            c4 = '+';
        }
        xf2Var.Q0();
        return map;
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        return collection;
    }

    @Override // defpackage.gd3, defpackage.w63
    public Object createInstance(long j) {
        return new ie2();
    }
}
