package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fd3 extends x63 {
    public final ri1[] A;
    public final Function B;
    public final String[] z;

    public fd3(Class cls, String str, String str2, long j, Function function, List list, String[] strArr, ri1[] ri1VarArr, ri1[] ri1VarArr2, Class[] clsArr, String[] strArr2) {
        super(cls, str, str2, j, null, null, null, clsArr, strArr2, i(ri1VarArr, ri1VarArr2));
        this.z = strArr;
        this.B = function;
        this.A = ri1VarArr2;
    }

    public static ri1[] i(ri1[] ri1VarArr, ri1[] ri1VarArr2) {
        if (ri1VarArr2 == null) {
            return ri1VarArr;
        }
        int length = ri1VarArr.length;
        ri1[] ri1VarArr3 = (ri1[]) Arrays.copyOf(ri1VarArr, ri1VarArr2.length + length);
        System.arraycopy(ri1VarArr2, 0, ri1VarArr3, length, ri1VarArr2.length);
        return ri1VarArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [fd3, m83, w63, x63] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.LinkedHashMap] */
    @Override // defpackage.x63, defpackage.w63
    public Object createInstance(Map map, long j) {
        Class<?> cls;
        Class<?> cls2;
        Function functionT;
        hd3 hd3VarI = ce2.i();
        Object obj = map.get(getTypeKey());
        ?? linkedHashMap = 0;
        if (obj instanceof String) {
            String str = (String) obj;
            w63 w63VarAutoType = (xf2$d.SupportAutoType.mask & j) != 0 ? autoType(hd3VarI, wq1.a(str)) : null;
            if (w63VarAutoType == null) {
                w63VarAutoType = hd3VarI.o(str, getObjectClass(), getFeatures() | j);
            }
            if (w63VarAutoType != this && w63VarAutoType != null) {
                return w63VarAutoType.createInstance(map, j);
            }
        }
        for (Map$Entry map$Entry : map.entrySet()) {
            String string = map$Entry.getKey().toString();
            Object value = map$Entry.getValue();
            ri1 fieldReader = getFieldReader(string);
            if (fieldReader != null) {
                if (value != null && (cls = value.getClass()) != (cls2 = fieldReader.c) && (functionT = hd3VarI.t(cls, cls2)) != null) {
                    value = functionT.apply(value);
                }
                if (linkedHashMap == 0) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(Long.valueOf(fieldReader instanceof wl1 ? ((wl1) fieldReader).A : fieldReader.n), value);
            }
        }
        if (linkedHashMap == 0) {
            linkedHashMap = Collections.EMPTY_MAP;
        }
        Object objCreateInstanceNoneDefaultConstructor = createInstanceNoneDefaultConstructor(linkedHashMap);
        int i = 0;
        while (true) {
            ri1[] ri1VarArr = this.A;
            if (i >= ri1VarArr.length) {
                return objCreateInstanceNoneDefaultConstructor;
            }
            ri1 ri1Var = ri1VarArr[i];
            Object objCreateInstance = map.get(ri1Var.b);
            if (objCreateInstance != null) {
                Class<?> cls3 = objCreateInstance.getClass();
                Class<?> cls4 = ri1Var.c;
                if (cls3 != cls4) {
                    Function functionT2 = hd3VarI.t(cls3, cls4);
                    if (functionT2 != null) {
                        objCreateInstance = functionT2.apply(objCreateInstance);
                    } else if (objCreateInstance instanceof Map) {
                        objCreateInstance = ri1Var.n(ce2.c(hd3VarI, new xf2$d[0])).createInstance((Map) objCreateInstance, ri1Var.e | j);
                    }
                }
                ri1Var.c(objCreateInstanceNoneDefaultConstructor, objCreateInstance);
            }
            i++;
        }
    }

    @Override // defpackage.w63
    public Object createInstanceNoneDefaultConstructor(Map map) {
        return this.B.apply(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [fd3, m83, x63] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.Map] */
    @Override // defpackage.x63, defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        ?? linkedHashMap;
        w63 w63VarL;
        w63 w63VarT;
        if (!this.j) {
            xf2Var.X(this.b);
        }
        byte bO0 = xf2Var.o0();
        HashMap map = null;
        if (bO0 == -81) {
            xf2Var.N0();
            return null;
        }
        if (bO0 == -110 && (w63VarT = xf2Var.T(this.b, this.g, this.e | j)) != null && w63VarT != this) {
            return w63VarT.readJSONBObject(xf2Var, type, obj, j);
        }
        int i = 0;
        if (!xf2Var.t0()) {
            xf2Var.c1();
            int i2 = 0;
            HashMap map2 = null;
            linkedHashMap = 0;
            while (!xf2Var.b1()) {
                long jK1 = xf2Var.K1();
                if (jK1 != 0) {
                    if (jK1 == w63.a && i2 == 0) {
                        long jG2 = xf2Var.G2();
                        xf2$c xf2_cB0 = xf2Var.b0();
                        w63 w63VarK = xf2_cB0.k(jG2);
                        if (w63VarK == null) {
                            String strM0 = xf2Var.m0();
                            w63VarL = xf2_cB0.l(strM0, this.b);
                            if (w63VarL == null) {
                                he2.a(xf2Var.s0("auotype not support : " + strM0));
                                return null;
                            }
                        } else {
                            w63VarL = w63VarK;
                        }
                        Object jSONBObject = w63VarL.readJSONBObject(xf2Var, type, obj, j);
                        xf2Var.Q0();
                        return jSONBObject;
                    }
                    ri1 fieldReader = getFieldReader(jK1);
                    if (fieldReader == null) {
                        c(xf2Var, null);
                    } else if (xf2Var.E0()) {
                        xf2Var.N0();
                        String strE2 = xf2Var.E2();
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        map2.put(Long.valueOf(jK1), strE2);
                    } else {
                        Object objY = fieldReader.y(xf2Var);
                        linkedHashMap = linkedHashMap;
                        if (linkedHashMap == 0) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        linkedHashMap.put(Long.valueOf(fieldReader.n), objY);
                    }
                }
                i2++;
                linkedHashMap = linkedHashMap;
            }
            map = map2;
        } else {
            if (!xf2Var.H0()) {
                he2.a(xf2Var.s0("expect object, but " + wd2.a(xf2Var.o0())));
                return null;
            }
            int iQ2 = xf2Var.Q2();
            int i3 = 0;
            linkedHashMap = 0;
            while (i3 < iQ2) {
                ri1 ri1Var = this.o[i3];
                Object objY2 = ri1Var.y(xf2Var);
                if (linkedHashMap == 0) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(Long.valueOf(ri1Var.n), objY2);
                i3++;
                linkedHashMap = linkedHashMap;
            }
        }
        if (linkedHashMap == 0) {
            linkedHashMap = Collections.EMPTY_MAP;
        }
        Object objCreateInstanceNoneDefaultConstructor = createInstanceNoneDefaultConstructor(linkedHashMap);
        if (this.A != null) {
            while (true) {
                ri1[] ri1VarArr = this.A;
                if (i >= ri1VarArr.length) {
                    break;
                }
                ri1 ri1Var2 = ri1VarArr[i];
                ri1Var2.c(objCreateInstanceNoneDefaultConstructor, linkedHashMap.get(Long.valueOf(ri1Var2.n)));
                i++;
            }
        }
        if (map != null) {
            for (Map$Entry map$Entry : map.entrySet()) {
                Long l = (Long) map$Entry.getKey();
                String str = (String) map$Entry.getValue();
                ri1 fieldReader2 = getFieldReader(l.longValue());
                if ("..".equals(str)) {
                    fieldReader2.c(objCreateInstanceNoneDefaultConstructor, objCreateInstanceNoneDefaultConstructor);
                } else {
                    fieldReader2.g(xf2Var, objCreateInstanceNoneDefaultConstructor, str);
                }
            }
        }
        return objCreateInstanceNoneDefaultConstructor;
    }

    @Override // defpackage.m83, defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!this.j) {
            xf2Var.X(this.b);
        }
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, 0L);
        }
        int i = 0;
        if (xf2Var.I0(j | this.e) && xf2Var.P0()) {
            LinkedHashMap linkedHashMap = null;
            while (true) {
                ri1[] ri1VarArr = this.o;
                if (i >= ri1VarArr.length) {
                    break;
                }
                ri1 ri1Var = ri1VarArr[i];
                Object objY = ri1Var.y(xf2Var);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(Long.valueOf(ri1Var.n), objY);
                i++;
                linkedHashMap = linkedHashMap;
            }
            if (!xf2Var.O0()) {
                he2.a(xf2Var.s0("array not end, " + xf2Var.U()));
                return null;
            }
            xf2Var.Q0();
            Map map = linkedHashMap;
            if (linkedHashMap == null) {
                map = Collections.EMPTY_MAP;
            }
            return createInstanceNoneDefaultConstructor(map);
        }
        if (!xf2Var.c1()) {
            if (xf2Var.L0()) {
                xf2Var.M2(false);
            } else if (xf2Var.a1()) {
                return null;
            }
        }
        xf2$c xf2_cB0 = xf2Var.b0();
        long jH = this.e | j | xf2_cB0.h();
        int i2 = 0;
        LinkedHashMap linkedHashMap2 = null;
        IdentityHashMap identityHashMap = null;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (jK1 != 0) {
                if (jK1 == this.n && i2 == 0) {
                    long jG2 = xf2Var.G2();
                    if (jG2 != this.g) {
                        w63 w63VarK0 = (xf2$d.SupportAutoType.mask & jH) != 0 ? xf2Var.k0(jG2, this.b, this.e) : xf2_cB0.l(xf2Var.m0(), this.b);
                        if (w63VarK0 == null) {
                            w63VarK0 = xf2_cB0.m(xf2Var.m0(), this.b, this.e);
                        }
                        w63 w63Var = w63VarK0;
                        if (w63Var != null) {
                            Object object = w63Var.readObject(xf2Var, type, obj, 0L);
                            xf2Var.Q0();
                            return object;
                        }
                    }
                } else {
                    ri1 fieldReader = getFieldReader(jK1);
                    if (fieldReader == null && (xf2$d.SupportSmartMatch.mask & jH) != 0) {
                        fieldReader = getFieldReaderLCase(xf2Var.h0());
                    }
                    if (fieldReader == null) {
                        c(xf2Var, null);
                    } else if (xf2Var.E0()) {
                        String strD2 = xf2Var.D2();
                        if (identityHashMap == null) {
                            identityHashMap = new IdentityHashMap();
                        }
                        identityHashMap.put(fieldReader, strD2);
                    } else {
                        Object objY2 = fieldReader.y(xf2Var);
                        if (linkedHashMap2 == null) {
                            linkedHashMap2 = new LinkedHashMap();
                        }
                        linkedHashMap2.put(Long.valueOf(fieldReader instanceof wl1 ? ((wl1) fieldReader).A : fieldReader.n), objY2);
                    }
                }
            }
            i2++;
        }
        Object objApply = this.B.apply(linkedHashMap2 == null ? Collections.EMPTY_MAP : linkedHashMap2);
        if (this.A != null && linkedHashMap2 != null) {
            while (true) {
                ri1[] ri1VarArr2 = this.A;
                if (i >= ri1VarArr2.length) {
                    break;
                }
                ri1 ri1Var2 = ri1VarArr2[i];
                Object obj2 = linkedHashMap2.get(Long.valueOf(ri1Var2.n));
                if (obj2 != null) {
                    ri1Var2.c(objApply, obj2);
                }
                i++;
            }
        }
        if (identityHashMap != null) {
            for (Map$Entry map$Entry : identityHashMap.entrySet()) {
                ((ri1) map$Entry.getKey()).g(xf2Var, objApply, (String) map$Entry.getValue());
            }
        }
        xf2Var.Q0();
        return objApply;
    }

    @Override // defpackage.x63, defpackage.w63
    public Object createInstance(Collection collection) {
        long j;
        Class<?> cls;
        Class<?> cls2;
        Function functionT;
        hd3 hd3VarI = ce2.i();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            ri1[] ri1VarArr = this.o;
            if (i >= ri1VarArr.length) {
                break;
            }
            ri1 ri1Var = ri1VarArr[i];
            if (next != null && (cls = next.getClass()) != (cls2 = ri1Var.c) && (functionT = hd3VarI.t(cls, cls2)) != null) {
                next = functionT.apply(next);
            }
            if (ri1Var instanceof wl1) {
                j = ((wl1) ri1Var).A;
            } else {
                j = ri1Var.n;
            }
            linkedHashMap.put(Long.valueOf(j), next);
            i++;
        }
        return createInstanceNoneDefaultConstructor(linkedHashMap);
    }
}
