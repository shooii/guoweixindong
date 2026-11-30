package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class eg2 {
    public static final Map c = new ConcurrentHashMap();
    public static final xf2$c d = ce2.b();
    public static final h85 e = new h85(true, "success", new Object[0]);
    public static final h85 f = new h85(false, "input null", new Object[0]);
    public static final h85 g = new h85(false, "anyOf fail", new Object[0]);
    public static final h85 h = new h85(false, "oneOf fail", new Object[0]);
    public static final h85 i = new h85(false, "not fail", new Object[0]);
    public static final h85 j = new h85(false, "type not match", new Object[0]);
    public static final h85 k = new h85(false, "propertyName not match", new Object[0]);
    public static final h85 l = new h85(false, "contains not match", new Object[0]);
    public static final h85 m = new h85(false, "uniqueItems not match", new Object[0]);
    public static final h85 n = new h85(false, "required", new Object[0]);
    public final String a;
    public final String b;

    public eg2(ie2 ie2Var) {
        this.a = ie2Var.getString("title");
        this.b = ie2Var.getString("description");
    }

    public static a9 a(ie2 ie2Var, Class cls) {
        vd2 jSONArray = ie2Var.getJSONArray("allOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        int size = jSONArray.size();
        eg2[] eg2VarArr = new eg2[size];
        for (int i2 = 0; i2 < size; i2++) {
            eg2VarArr[i2] = o(jSONArray.getJSONObject(i2), cls);
        }
        return new a9(eg2VarArr);
    }

    public static la b(vd2 vd2Var, Class cls) {
        if (vd2Var == null || vd2Var.isEmpty()) {
            return null;
        }
        int size = vd2Var.size();
        eg2[] eg2VarArr = new eg2[size];
        for (int i2 = 0; i2 < size; i2++) {
            eg2VarArr[i2] = o(vd2Var.getJSONObject(i2), cls);
        }
        return new la(eg2VarArr);
    }

    public static la c(ie2 ie2Var, Class cls) {
        vd2 jSONArray = ie2Var.getJSONArray("anyOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        int size = jSONArray.size();
        eg2[] eg2VarArr = new eg2[size];
        for (int i2 = 0; i2 < size; i2++) {
            eg2VarArr[i2] = o(jSONArray.getJSONObject(i2), cls);
        }
        return new la(eg2VarArr);
    }

    public static eg2 m(ie2 ie2Var) {
        return n(ie2Var, null);
    }

    public static eg2 n(ie2 ie2Var, eg2 eg2Var) {
        Map map;
        Map map2;
        Map map3;
        eg2$b eg2_bOf = eg2$b.of(ie2Var.getString("type"));
        if (eg2_bOf != null) {
            switch (eg2$a.a[eg2_bOf.ordinal()]) {
                case 1:
                    return new mo4(ie2Var);
                case 2:
                    return new da2(ie2Var);
                case 3:
                    return new t53(ie2Var);
                case 4:
                    return new ot(ie2Var);
                case 5:
                    return new m53(ie2Var);
                case 6:
                    return new kd3(ie2Var, eg2Var);
                case 7:
                    return new sd(ie2Var, eg2Var);
                default:
                    throw new fg2("not support type : " + eg2_bOf);
            }
        }
        int i2 = 0;
        Object[] objArr = (Object[]) ie2Var.getObject("enum", Object[].class, new xf2$d[0]);
        if (objArr != null) {
            int length = objArr.length;
            while (i2 < length) {
                if (!(objArr[i2] instanceof String)) {
                    return new x81(objArr);
                }
                i2++;
            }
            return new mo4(ie2Var);
        }
        Object obj = ie2Var.get("const");
        if (obj instanceof String) {
            return new mo4(ie2Var);
        }
        if ((obj instanceof Integer) || (obj instanceof Long)) {
            return new da2(ie2Var);
        }
        if (ie2Var.size() == 1) {
            String string = ie2Var.getString("$ref");
            if (string != null && !string.isEmpty()) {
                if ("http://json-schema.org/draft-04/schema#".equals(string)) {
                    Map map4 = c;
                    eg2 eg2VarN = (eg2) map4.get(string);
                    if (eg2VarN == null) {
                        eg2VarN = n(td2.p(eg2.class.getClassLoader().getResource("schema/draft-04.json")), null);
                        eg2 eg2Var2 = (eg2) map4.putIfAbsent(string, eg2VarN);
                        if (eg2Var2 != null) {
                            return eg2Var2;
                        }
                    }
                    return eg2VarN;
                }
                if ("#".equals(string)) {
                    return eg2Var;
                }
                if (eg2Var instanceof kd3) {
                    kd3 kd3Var = (kd3) eg2Var;
                    map2 = kd3Var.p;
                    map3 = kd3Var.q;
                    map = kd3Var.r;
                } else if (eg2Var instanceof sd) {
                    sd sdVar = (sd) eg2Var;
                    map2 = sdVar.o;
                    map3 = sdVar.p;
                    map = null;
                } else {
                    map = null;
                    map2 = null;
                    map3 = null;
                }
                if (map2 != null && string.startsWith("#/definitions/")) {
                    return (eg2) map2.get(string.substring(14));
                }
                if (map3 != null && string.startsWith("#/$defs/")) {
                    eg2 eg2Var3 = (eg2) map3.get(URLDecoder.decode(string.substring(8)));
                    return eg2Var3 == null ? ja.p : eg2Var3;
                }
                if (map != null && string.startsWith("#/properties/")) {
                    return (eg2) map.get(string.substring(13));
                }
                if (string.startsWith("#/prefixItems/") && (eg2Var instanceof sd)) {
                    return ((sd) eg2Var).u[Integer.parseInt(string.substring(14))];
                }
            }
            Object obj2 = ie2Var.get("exclusiveMaximum");
            Object obj3 = ie2Var.get("exclusiveMinimum");
            if ((obj2 instanceof Integer) || (obj3 instanceof Integer) || (obj2 instanceof Long) || (obj3 instanceof Long)) {
                return new da2(ie2Var);
            }
            if ((obj2 instanceof Number) || (obj3 instanceof Number)) {
                return new t53(ie2Var);
            }
        }
        if (ie2Var.containsKey("properties") || ie2Var.containsKey("dependentSchemas") || ie2Var.containsKey("if") || ie2Var.containsKey("required") || ie2Var.containsKey("patternProperties") || ie2Var.containsKey("additionalProperties") || ie2Var.containsKey("minProperties") || ie2Var.containsKey("maxProperties") || ie2Var.containsKey("propertyNames") || ie2Var.containsKey("$ref")) {
            return new kd3(ie2Var, eg2Var);
        }
        if (ie2Var.containsKey("maxItems") || ie2Var.containsKey("minItems") || ie2Var.containsKey("additionalItems") || ie2Var.containsKey("items") || ie2Var.containsKey("prefixItems") || ie2Var.containsKey("uniqueItems") || ie2Var.containsKey("maxContains") || ie2Var.containsKey("minContains")) {
            return new sd(ie2Var, eg2Var);
        }
        if (ie2Var.containsKey("pattern") || ie2Var.containsKey("format") || ie2Var.containsKey("minLength") || ie2Var.containsKey("maxLength")) {
            return new mo4(ie2Var);
        }
        boolean zContainsKey = ie2Var.containsKey("allOf");
        boolean zContainsKey2 = ie2Var.containsKey("anyOf");
        boolean zContainsKey3 = ie2Var.containsKey("oneOf");
        if (zContainsKey || zContainsKey2 || zContainsKey3) {
            int i3 = (zContainsKey ? 1 : 0) + (zContainsKey2 ? 1 : 0) + (zContainsKey3 ? 1 : 0);
            if (i3 == 1) {
                if (zContainsKey) {
                    return new a9(ie2Var, eg2Var);
                }
                return zContainsKey2 ? new la(ie2Var, eg2Var) : new rm3(ie2Var, eg2Var);
            }
            eg2[] eg2VarArr = new eg2[i3];
            if (zContainsKey) {
                eg2VarArr[0] = new a9(ie2Var, eg2Var);
                i2 = 1;
            }
            if (zContainsKey2) {
                eg2VarArr[i2] = new la(ie2Var, eg2Var);
                i2++;
            }
            if (zContainsKey3) {
                eg2VarArr[i2] = new rm3(ie2Var, eg2Var);
            }
            return new a9(eg2VarArr);
        }
        if (ie2Var.containsKey("not")) {
            return p(ie2Var, null);
        }
        if ((ie2Var.get("maximum") instanceof Number) || (ie2Var.get("minimum") instanceof Number) || ie2Var.containsKey("multipleOf")) {
            return new t53(ie2Var);
        }
        if (ie2Var.isEmpty()) {
            return ja.o;
        }
        if (ie2Var.size() == 1) {
            Object obj4 = ie2Var.get("type");
            if (obj4 instanceof vd2) {
                vd2 vd2Var = (vd2) obj4;
                eg2[] eg2VarArr2 = new eg2[vd2Var.size()];
                while (i2 < vd2Var.size()) {
                    eg2$b eg2_bOf2 = eg2$b.of(vd2Var.getString(i2));
                    switch (eg2$a.a[eg2_bOf2.ordinal()]) {
                        case 1:
                            eg2VarArr2[i2] = new mo4(ie2.of("type", (Object) "string"));
                            break;
                        case 2:
                            eg2VarArr2[i2] = new da2(ie2.of("type", (Object) "integer"));
                            break;
                        case 3:
                            eg2VarArr2[i2] = new t53(ie2.of("type", (Object) "number"));
                            break;
                        case 4:
                            eg2VarArr2[i2] = new ot(ie2.of("type", (Object) "boolean"));
                            break;
                        case 5:
                            eg2VarArr2[i2] = new m53(ie2.of("type", (Object) "null"));
                            break;
                        case 6:
                            eg2VarArr2[i2] = new kd3(ie2.of("type", (Object) "object"));
                            break;
                        case 7:
                            eg2VarArr2[i2] = new sd(ie2.of("type", (Object) "array"), null);
                            break;
                        default:
                            throw new fg2("not support type : " + eg2_bOf2);
                    }
                    i2++;
                }
                return new la(eg2VarArr2);
            }
        }
        if (ie2Var.getString("type") == null) {
            throw new fg2("type required");
        }
        throw new fg2("not support type : " + ie2Var.getString("type"));
    }

    public static eg2 o(ie2 ie2Var, Class cls) {
        if (ie2Var == null || ie2Var.isEmpty()) {
            return null;
        }
        if (cls == null || cls == Object.class) {
            return m(ie2Var);
        }
        if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE || cls == Long.TYPE || cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class) {
            if (ie2Var.containsKey("AnyOf") || ie2Var.containsKey("anyOf")) {
                return c(ie2Var, cls);
            }
            if (ie2Var.containsKey("oneOf")) {
                return r(ie2Var, cls);
            }
            return ie2Var.containsKey("not") ? p(ie2Var, cls) : new da2(ie2Var);
        }
        if (cls == BigDecimal.class || cls == Float.TYPE || cls == Double.TYPE || cls == Float.class || cls == Double.class || cls == Number.class) {
            if (ie2Var.containsKey("AnyOf") || ie2Var.containsKey("anyOf")) {
                return c(ie2Var, cls);
            }
            if (ie2Var.containsKey("oneOf")) {
                return r(ie2Var, cls);
            }
            return ie2Var.containsKey("not") ? p(ie2Var, cls) : new t53(ie2Var);
        }
        if (cls == Boolean.TYPE || cls == Boolean.class) {
            return new ot(ie2Var);
        }
        if (cls == String.class) {
            return new mo4(ie2Var);
        }
        if (Collection.class.isAssignableFrom(cls)) {
            return new sd(ie2Var, null);
        }
        return cls.isArray() ? new sd(ie2Var, null) : new kd3(ie2Var, null);
    }

    public static e53 p(ie2 ie2Var, Class cls) {
        Object obj = ie2Var.get("not");
        if (obj instanceof Boolean) {
            return new e53(null, null, (Boolean) obj);
        }
        ie2 ie2Var2 = (ie2) obj;
        if (ie2Var2 == null || ie2Var2.isEmpty()) {
            return new e53(null, new eg2$b[]{eg2$b.Any}, null);
        }
        if (ie2Var2.size() == 1) {
            Object obj2 = ie2Var2.get("type");
            if (obj2 instanceof vd2) {
                vd2 vd2Var = (vd2) obj2;
                eg2$b[] eg2_bArr = new eg2$b[vd2Var.size()];
                for (int i2 = 0; i2 < vd2Var.size(); i2++) {
                    eg2_bArr[i2] = (eg2$b) vd2Var.getObject(i2, eg2$b.class, new xf2$d[0]);
                }
                return new e53(null, eg2_bArr, null);
            }
        }
        return new e53(o(ie2Var2, cls), null, null);
    }

    public static rm3 q(vd2 vd2Var, Class cls) {
        if (vd2Var == null || vd2Var.isEmpty()) {
            return null;
        }
        int size = vd2Var.size();
        eg2[] eg2VarArr = new eg2[size];
        for (int i2 = 0; i2 < size; i2++) {
            eg2VarArr[i2] = o(vd2Var.getJSONObject(i2), cls);
        }
        return new rm3(eg2VarArr);
    }

    public static rm3 r(ie2 ie2Var, Class cls) {
        vd2 jSONArray = ie2Var.getJSONArray("oneOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        int size = jSONArray.size();
        eg2[] eg2VarArr = new eg2[size];
        for (int i2 = 0; i2 < size; i2++) {
            eg2VarArr[i2] = o(jSONArray.getJSONObject(i2), cls);
        }
        return new rm3(eg2VarArr);
    }

    public void d(double d2) {
        h85 h85VarT = t(d2);
        if (!h85VarT.b()) {
            throw new fg2(h85VarT.a());
        }
    }

    public void e(long j2) {
        h85 h85VarU = u(j2);
        if (!h85VarU.b()) {
            throw new fg2(h85VarU.a());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return s().equals(((eg2) obj).s());
    }

    public void f(Double d2) {
        h85 h85VarV = v(d2);
        if (!h85VarV.b()) {
            throw new fg2(h85VarV.a());
        }
    }

    public void g(Float f2) {
        h85 h85VarW = w(f2);
        if (!h85VarW.b()) {
            throw new fg2(h85VarW.a());
        }
    }

    public void h(Integer num) {
        h85 h85VarX = x(num);
        if (!h85VarX.b()) {
            throw new fg2(h85VarX.a());
        }
    }

    public int hashCode() {
        return s().hashCode();
    }

    public void i(Long l2) {
        h85 h85VarY = y(l2);
        if (!h85VarY.b()) {
            throw new fg2(h85VarY.a());
        }
    }

    public void j(Object obj) {
        h85 h85VarZ = z(obj);
        if (!h85VarZ.b()) {
            throw new fg2(h85VarZ.a());
        }
    }

    public abstract eg2$b k();

    public boolean l(Object obj) {
        return z(obj).b();
    }

    public ie2 s() {
        return new ie2();
    }

    public h85 t(double d2) {
        return z(Double.valueOf(d2));
    }

    public String toString() {
        return s().toString();
    }

    public h85 u(long j2) {
        return z(Long.valueOf(j2));
    }

    public h85 v(Double d2) {
        return z(d2);
    }

    public h85 w(Float f2) {
        return z(f2);
    }

    public h85 x(Integer num) {
        return z(num);
    }

    public h85 y(Long l2) {
        return z(l2);
    }

    public abstract h85 z(Object obj);

    public eg2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
