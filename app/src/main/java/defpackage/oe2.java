package defpackage;

import com.amap.api.location.AMapLocation;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class oe2 {
    public static final xf2$c e = ce2.b();
    public xf2$c a;
    public ig2$a b;
    public final String c;
    public final long d;

    public oe2(String str, oe2$b... oe2_bArr) {
        this.c = str;
        long j = 0;
        for (oe2$b oe2_b : oe2_bArr) {
            j |= oe2_b.mask;
        }
        this.d = j;
    }

    public static Object e(String str, String str2) {
        return j(str2).d(xf2.g1(str));
    }

    public static oe2 j(String str) {
        return "#-1".equals(str) ? oe2$c.f : new hf2(str).a(new oe2$b[0]);
    }

    public static re2$s k(xf2 xf2Var) {
        switch (xf2Var.d) {
            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                xf2Var.N0();
                if (xf2Var.d == '=') {
                    xf2Var.N0();
                    return re2$s.NE;
                }
                ne2.a("not support operator : !", xf2Var.d);
                return null;
            case '<':
                xf2Var.N0();
                char c = xf2Var.d;
                if (c == '=') {
                    xf2Var.N0();
                    return re2$s.LE;
                }
                if (c != '>') {
                    return re2$s.LT;
                }
                xf2Var.N0();
                return re2$s.NE;
            case '=':
                xf2Var.N0();
                char c2 = xf2Var.d;
                if (c2 == '~') {
                    xf2Var.N0();
                    return re2$s.REG_MATCH;
                }
                if (c2 != '=') {
                    return re2$s.EQ;
                }
                xf2Var.N0();
                return re2$s.EQ;
            case '>':
                xf2Var.N0();
                if (xf2Var.d != '=') {
                    return re2$s.GT;
                }
                xf2Var.N0();
                return re2$s.GE;
            case 'B':
            case 'b':
                xf2Var.L1();
                String strC0 = xf2Var.c0();
                if ("between".equalsIgnoreCase(strC0)) {
                    return re2$s.BETWEEN;
                }
                me2.a("not support operator : ", strC0);
                return null;
            case 'E':
            case 'e':
                xf2Var.L1();
                String strC1 = xf2Var.c0();
                if (!"ends".equalsIgnoreCase(strC1)) {
                    me2.a("not support operator : ", strC1);
                    return null;
                }
                xf2Var.L1();
                String strC2 = xf2Var.c0();
                if ("with".equalsIgnoreCase(strC2)) {
                    return re2$s.ENDS_WITH;
                }
                me2.a("not support operator : ", strC2);
                return null;
            case 'I':
            case 'i':
                xf2Var.L1();
                String strC3 = xf2Var.c0();
                if ("in".equalsIgnoreCase(strC3)) {
                    return re2$s.IN;
                }
                me2.a("not support operator : ", strC3);
                return null;
            case 'L':
            case 'l':
                xf2Var.L1();
                String strC4 = xf2Var.c0();
                if ("like".equalsIgnoreCase(strC4)) {
                    return re2$s.LIKE;
                }
                me2.a("not support operator : ", strC4);
                return null;
            case 'N':
            case 'n':
                xf2Var.L1();
                String strC5 = xf2Var.c0();
                if ("nin".equalsIgnoreCase(strC5)) {
                    return re2$s.NOT_IN;
                }
                if (!"not".equalsIgnoreCase(strC5)) {
                    me2.a("not support operator : ", strC5);
                    return null;
                }
                xf2Var.L1();
                String strC6 = xf2Var.c0();
                if ("like".equalsIgnoreCase(strC6)) {
                    return re2$s.NOT_LIKE;
                }
                if ("rlike".equalsIgnoreCase(strC6)) {
                    return re2$s.NOT_RLIKE;
                }
                if ("in".equalsIgnoreCase(strC6)) {
                    return re2$s.NOT_IN;
                }
                if ("between".equalsIgnoreCase(strC6)) {
                    return re2$s.NOT_BETWEEN;
                }
                me2.a("not support operator : ", strC6);
                return null;
            case 'R':
            case 'r':
                xf2Var.L1();
                String strC7 = xf2Var.c0();
                if ("rlike".equalsIgnoreCase(strC7)) {
                    return re2$s.RLIKE;
                }
                me2.a("not support operator : ", strC7);
                return null;
            case 'S':
            case 's':
                xf2Var.L1();
                String strC8 = xf2Var.c0();
                if (!"starts".equalsIgnoreCase(strC8)) {
                    me2.a("not support operator : ", strC8);
                    return null;
                }
                xf2Var.L1();
                String strC9 = xf2Var.c0();
                if ("with".equalsIgnoreCase(strC9)) {
                    return re2$s.STARTS_WITH;
                }
                me2.a("not support operator : ", strC9);
                return null;
            default:
                xf2Var.L1();
                le2.a("not support operator : ", xf2Var.c0());
                return null;
        }
    }

    public static Map l(Object obj) {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        HashMap map = new HashMap();
        oe2$d.f.m(identityHashMap, map, "$", obj);
        return map;
    }

    public void a(Object obj, Object... objArr) {
        Object objC = c(obj);
        if (objC == null) {
            o(obj, vd2.of(objArr));
        } else if (objC instanceof Collection) {
            ((Collection) objC).addAll(Arrays.asList(objArr));
        }
    }

    public abstract boolean b(Object obj);

    public abstract Object c(Object obj);

    public abstract Object d(xf2 xf2Var);

    public xf2$c f() {
        xf2$c xf2_c = this.a;
        if (xf2_c != null) {
            return xf2_c;
        }
        xf2$c xf2_cB = ce2.b();
        this.a = xf2_cB;
        return xf2_cB;
    }

    public ig2$a g() {
        ig2$a ig2_a = this.b;
        if (ig2_a != null) {
            return ig2_a;
        }
        ig2$a ig2_aE = ce2.e();
        this.b = ig2_aE;
        return ig2_aE;
    }

    public boolean h() {
        return false;
    }

    public abstract boolean i();

    public void m(Map map, Map map2, String str, Object obj) {
        Class<?> cls;
        if (obj == null) {
            return;
        }
        if (((String) map.put(obj, str)) == null || (cls = obj.getClass()) == String.class || cls == Boolean.class || cls == Character.class || cls == UUID.class || (obj instanceof Enum) || (obj instanceof Number) || (obj instanceof Date)) {
            map2.put(str, obj);
            if (obj instanceof Map) {
                for (Map$Entry map$Entry : ((Map) obj).entrySet()) {
                    Object key = map$Entry.getKey();
                    if (key instanceof String) {
                        m(map, map2, str + "." + key, map$Entry.getValue());
                    }
                }
                return;
            }
            int i = 0;
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m(map, map2, str + "[" + i + "]", it.next());
                    i++;
                }
                return;
            }
            Class<?> cls2 = obj.getClass();
            if (cls2.isArray()) {
                int length = Array.getLength(obj);
                while (i < length) {
                    m(map, map2, str + "[" + i + "]", Array.get(obj, i));
                    i++;
                }
                return;
            }
            if (yh3.o(cls2)) {
                return;
            }
            be3 be3VarL = g().l(cls2);
            if (be3VarL instanceof ce3) {
                try {
                    for (Map$Entry map$Entry2 : ((ce3) be3VarL).c(obj).entrySet()) {
                        String str2 = (String) map$Entry2.getKey();
                        if (str2 != null) {
                            m(map, map2, str + "." + str2, map$Entry2.getValue());
                        }
                    }
                } catch (Exception e2) {
                    od2.a("toJSON error", e2);
                }
            }
        }
    }

    public abstract boolean n(Object obj);

    public abstract void o(Object obj, Object obj2);

    public oe2 p(xf2$c xf2_c) {
        this.a = xf2_c;
        return this;
    }

    public oe2 q(ig2$a ig2_a) {
        this.b = ig2_a;
        return this;
    }

    public final String toString() {
        return this.c;
    }
}
