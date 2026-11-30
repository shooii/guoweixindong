package defpackage;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.Map$Entry;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface w63 {
    public static final long a = wq1.a("@type");

    default w63 autoType(xf2$c xf2_c, long j) {
        return xf2_c.k(j);
    }

    default Object createInstance(Map map, long j) {
        hd3 hd3VarI = ce2.i();
        Object obj = map.get(getTypeKey());
        if (obj instanceof String) {
            String str = (String) obj;
            w63 w63VarAutoType = ((xf2$d.SupportAutoType.mask & j) != 0 || (this instanceof id3)) ? autoType(hd3VarI, wq1.a(str)) : null;
            if (w63VarAutoType == null) {
                w63VarAutoType = hd3VarI.o(str, getObjectClass(), getFeatures() | j);
            }
            if (w63VarAutoType != this && w63VarAutoType != null) {
                return w63VarAutoType.createInstance(map, j);
            }
        }
        Object objCreateInstance = createInstance(0L);
        for (Map$Entry map$Entry : map.entrySet()) {
            String string = map$Entry.getKey().toString();
            Object value = map$Entry.getValue();
            ri1 fieldReader = getFieldReader(string);
            if (fieldReader == null) {
                acceptExtra(objCreateInstance, string, map$Entry.getValue());
            } else {
                fieldReader.d(objCreateInstance, value, j);
            }
        }
        Function buildFunction = getBuildFunction();
        return buildFunction != null ? buildFunction.apply(objCreateInstance) : objCreateInstance;
    }

    default Object createInstanceNoneDefaultConstructor(Map map) {
        throw new UnsupportedOperationException();
    }

    default Function getBuildFunction() {
        return null;
    }

    default long getFeatures() {
        return 0L;
    }

    default ri1 getFieldReader(String str) {
        long jA = wq1.a(str);
        ri1 fieldReader = getFieldReader(jA);
        if (fieldReader == null) {
            long jB = wq1.b(str);
            if (jB != jA) {
                return getFieldReaderLCase(jB);
            }
        }
        return fieldReader;
    }

    default ri1 getFieldReaderLCase(long j) {
        return null;
    }

    default Class getObjectClass() {
        return null;
    }

    default String getTypeKey() {
        return "@type";
    }

    default long getTypeKeyHash() {
        return a;
    }

    default Object readArrayMappingJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        throw new UnsupportedOperationException();
    }

    default Object readArrayMappingObject(xf2 xf2Var, Type type, Object obj, long j) {
        throw new UnsupportedOperationException();
    }

    default Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.t0() && xf2Var.H0()) {
            return readArrayMappingJSONBObject(xf2Var, type, obj, j);
        }
        xf2Var.c1();
        int i = 0;
        Object objCreateInstance = null;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (jK1 == getTypeKeyHash() && i == 0) {
                long jG2 = xf2Var.G2();
                xf2$c xf2_cB0 = xf2Var.b0();
                w63 w63VarAutoType = autoType(xf2_cB0, jG2);
                if (w63VarAutoType == null) {
                    String strM0 = xf2Var.m0();
                    w63 w63VarL = xf2_cB0.l(strM0, null);
                    if (w63VarL == null) {
                        he2.a(xf2Var.s0("No suitable ObjectReader found for" + strM0));
                        return null;
                    }
                    w63VarAutoType = w63VarL;
                }
                if (w63VarAutoType != this) {
                    return w63VarAutoType.readJSONBObject(xf2Var, type, obj, j);
                }
            } else if (jK1 != 0) {
                ri1 fieldReader = getFieldReader(jK1);
                if (fieldReader == null && xf2Var.K0(getFeatures() | j)) {
                    fieldReader = getFieldReaderLCase(xf2Var.h0());
                }
                if (fieldReader == null) {
                    xf2Var.P2();
                } else {
                    if (objCreateInstance == null) {
                        objCreateInstance = createInstance(xf2Var.b0().h() | j);
                    }
                    fieldReader.z(xf2Var, objCreateInstance);
                }
            }
            i++;
        }
        return objCreateInstance == null ? createInstance(xf2Var.b0().h() | j) : objCreateInstance;
    }

    default Object readObject(xf2 xf2Var) {
        return readObject(xf2Var, null, null, getFeatures());
    }

    Object readObject(xf2 xf2Var, Type type, Object obj, long j);

    default boolean setFieldValue(Object obj, String str, long j, int i) {
        ri1 fieldReader = getFieldReader(j);
        if (fieldReader == null) {
            return false;
        }
        fieldReader.a(obj, i);
        return true;
    }

    default w63 autoType(hd3 hd3Var, long j) {
        return hd3Var.n(j);
    }

    default Object readObject(xf2 xf2Var, long j) {
        return readObject(xf2Var, null, null, j);
    }

    default boolean setFieldValue(Object obj, String str, long j, long j2) {
        ri1 fieldReader = getFieldReader(j);
        if (fieldReader == null) {
            return false;
        }
        fieldReader.b(obj, j2);
        return true;
    }

    default ri1 getFieldReader(long j) {
        return null;
    }

    default void acceptExtra(Object obj, String str, Object obj2) {
    }

    default Object createInstance(long j) {
        throw new UnsupportedOperationException();
    }

    default Object createInstance(Collection collection) {
        throw new UnsupportedOperationException(getClass().getName());
    }

    default Object createInstance(Map map, xf2$d... xf2_dArr) {
        long j = 0;
        for (xf2$d xf2_d : xf2_dArr) {
            j |= xf2_d.mask;
        }
        return createInstance(map, j);
    }

    default Object createInstance() {
        return createInstance(0L);
    }
}
