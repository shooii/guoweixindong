package defpackage;

import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.lang.annotation.Annotation;
import java.lang.invoke.MethodType;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.time.temporal.TemporalAccessor;
import java.util.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.UUID;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ie2 extends LinkedHashMap implements InvocationHandler {
    static final long NONE_DIRECT_FEATURES = ((ig2$b.ReferenceDetection.mask | ig2$b.PrettyFormat.mask) | ig2$b.NotWriteEmptyArray.mask) | ig2$b.NotWriteDefaultValue.mask;
    static w63 arrayReader = null;
    private static final long serialVersionUID = 1;

    public ie2() {
    }

    public static ie2 from(Object obj) {
        return (ie2) td2.g(obj);
    }

    private String getJSONFieldName(Method method) {
        String strName = null;
        for (Annotation annotation : xp.H(method)) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            de2 de2Var = (de2) xp.D(annotation, de2.class);
            if (de2Var != null) {
                strName = de2Var.name();
                if (strName.isEmpty()) {
                    strName = null;
                }
            } else if ("com.alibaba.fastjson.annotation.JSONField".equals(clsAnnotationType.getName())) {
                ie2$a ie2_a = new ie2$a(annotation);
                xp.o(clsAnnotationType, ie2_a);
                String str = ie2_a.b;
                if (str != null) {
                    strName = str;
                }
            }
        }
        return strName;
    }

    public static void nameFilter(Map map, s33 s33Var) {
        String str;
        String strProcess;
        Iterator it = map.entrySet().iterator();
        ie2 ie2Var = null;
        while (it.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            Object key = map$Entry.getKey();
            Object value = map$Entry.getValue();
            if (value instanceof ie2) {
                ((ie2) value).nameFilter(s33Var);
            } else if (value instanceof Iterable) {
                nameFilter((Iterable<?>) value, s33Var);
            }
            if ((key instanceof String) && (strProcess = s33Var.process(map, (str = (String) key), value)) != null && !strProcess.equals(str)) {
                if (ie2Var == null) {
                    ie2Var = new ie2();
                }
                ie2Var.put(strProcess, value);
                it.remove();
            }
        }
        if (ie2Var != null) {
            map.putAll(ie2Var);
        }
    }

    public static ie2 of(String str, Object obj, String str2, Object obj2, String str3, Object obj3, String str4, Object obj4, String str5, Object obj5) {
        ie2 ie2Var = new ie2(5);
        ie2Var.put(str, obj);
        ie2Var.put(str2, obj2);
        ie2Var.put(str3, obj3);
        ie2Var.put(str4, obj4);
        ie2Var.put(str5, obj5);
        return ie2Var;
    }

    public static ie2 parse(String str, xf2$d... xf2_dArr) {
        return td2.m(str, xf2_dArr);
    }

    public static <T> T parseObject(String str, Class<T> cls) {
        return (T) td2.e(str, cls);
    }

    public static void valueFilter(Map map, m85 m85Var) {
        Object objApply;
        for (Map$Entry map$Entry : map.entrySet()) {
            Object key = map$Entry.getKey();
            Object value = map$Entry.getValue();
            if (value instanceof Map) {
                valueFilter((Map) value, m85Var);
            } else if (value instanceof Iterable) {
                valueFilter((Iterable<?>) value, m85Var);
            }
            if ((key instanceof String) && (objApply = m85Var.apply(map, (String) key, value)) != value) {
                map$Entry.setValue(objApply);
            }
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap
    public ie2 clone() {
        return new ie2(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if ((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID)) {
            return super.containsKey(obj) || super.containsKey((Object) obj.toString());
        }
        return super.containsKey(obj);
    }

    public Object eval(oe2 oe2Var) {
        return oe2Var.c(this);
    }

    public ie2 fluentPut(String str, Object obj) {
        put(str, obj);
        return this;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Object obj2;
        return (((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID)) && (obj2 = super.get((Object) obj.toString())) != null) ? obj2 : super.get(obj);
    }

    public BigDecimal getBigDecimal(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Number)) {
            if (obj instanceof String) {
                return c55.M((String) obj);
            }
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue() ? BigDecimal.ONE : BigDecimal.ZERO;
            }
            ge2.a("Can not cast '", obj.getClass(), "' to BigDecimal");
            return null;
        }
        if (obj instanceof BigDecimal) {
            return (BigDecimal) obj;
        }
        if (obj instanceof BigInteger) {
            return new BigDecimal((BigInteger) obj);
        }
        if (obj instanceof Float) {
            return c55.K(((Float) obj).floatValue());
        }
        return obj instanceof Double ? c55.J(((Double) obj).doubleValue()) : BigDecimal.valueOf(((Number) obj).longValue());
    }

    public BigInteger getBigInteger(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if (obj instanceof Number) {
            return obj instanceof BigDecimal ? ((BigDecimal) obj).toBigInteger() : BigInteger.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to BigInteger");
            return null;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        return new BigInteger(str2);
    }

    public Boolean getBoolean(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).intValue() == 1);
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to Boolean");
            return null;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        return Boolean.valueOf("true".equalsIgnoreCase(str2) || WakedResultReceiver.CONTEXT_KEY.equals(str2));
    }

    public boolean getBooleanValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue() == 1;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            return "true".equalsIgnoreCase(str2) || WakedResultReceiver.CONTEXT_KEY.equals(str2);
        }
        ge2.a("Can not cast '", obj.getClass(), "' to boolean value");
        return false;
    }

    public Object getByPath(String str) {
        oe2 oe2VarJ = oe2.j(str);
        return oe2VarJ instanceof rf2 ? get(((rf2) oe2VarJ).j) : oe2VarJ.c(this);
    }

    public Byte getByte(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to Byte");
            return null;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        return Byte.valueOf(Byte.parseByte(str2));
    }

    public byte getByteValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to byte value");
            return (byte) 0;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return (byte) 0;
        }
        return Byte.parseByte(str2);
    }

    public byte[] getBytes(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return Base64.getDecoder().decode((String) obj);
        }
        me2.a("can not cast to byte[], value : ", obj);
        return null;
    }

    public Date getDate(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof String) {
            return bo0.u((String) obj);
        }
        return obj instanceof Number ? new Date(((Number) obj).longValue()) : c55.S(obj);
    }

    public Double getDouble(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to Double");
            return null;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(str2));
    }

    public double getDoubleValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to double value");
            return 0.0d;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return 0.0d;
        }
        return Double.parseDouble(str2);
    }

    public Float getFloat(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Float) {
            return (Float) obj;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to Float");
            return null;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(str2));
    }

    public float getFloatValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            return (str2.isEmpty() || "null".equalsIgnoreCase(str2)) ? BitmapDescriptorFactory.HUE_RED : Float.parseFloat(str2);
        }
        ge2.a("Can not cast '", obj.getClass(), "' to float value");
        return BitmapDescriptorFactory.HUE_RED;
    }

    public Instant getInstant(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Instant) {
            return (Instant) obj;
        }
        if (!(obj instanceof Number)) {
            return c55.X(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return Instant.ofEpochMilli(jLongValue);
    }

    public int getIntValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to int value");
            return 0;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return 0;
        }
        return str2.indexOf(46) != -1 ? (int) Double.parseDouble(str2) : Integer.parseInt(str2);
    }

    public Integer getInteger(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to Integer");
            return null;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        return str2.indexOf(46) != -1 ? Integer.valueOf((int) Double.parseDouble(str2)) : Integer.valueOf(Integer.parseInt(str2));
    }

    public vd2 getJSONArray(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof vd2) {
            return (vd2) obj;
        }
        if (obj instanceof ie2) {
            return vd2.of(obj);
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            xf2 xf2VarG1 = xf2.g1(str2);
            w63 w63VarJ0 = arrayReader;
            if (w63VarJ0 == null) {
                w63VarJ0 = xf2VarG1.j0(vd2.class);
                arrayReader = w63VarJ0;
            }
            return (vd2) w63VarJ0.readObject(xf2VarG1, null, null, 0L);
        }
        if (obj instanceof Collection) {
            vd2 vd2Var = new vd2((Collection<?>) obj);
            put(str, vd2Var);
            return vd2Var;
        }
        if (obj instanceof Object[]) {
            return vd2.of((Object[]) obj);
        }
        if (!obj.getClass().isArray()) {
            return null;
        }
        int length = Array.getLength(obj);
        vd2 vd2Var2 = new vd2(length);
        for (int i = 0; i < length; i++) {
            vd2Var2.add(Array.get(obj, i));
        }
        return vd2Var2;
    }

    public ie2 getJSONObject(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof ie2) {
            return (ie2) obj;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return (ie2) ce2.K.readObject(xf2.g1(str2), null, null, 0L);
        }
        if (obj instanceof Map) {
            ie2 ie2Var = new ie2((Map) obj);
            put(str, ie2Var);
            return ie2Var;
        }
        be3 be3VarH = ce2.j().h(obj.getClass());
        if (be3VarH instanceof ce3) {
            return ((ce3) be3VarH).b(obj);
        }
        return null;
    }

    public <T> List<T> getList(String str, Class<T> cls, xf2$d... xf2_dArr) {
        vd2 jSONArray = getJSONArray(str);
        if (jSONArray == null) {
            return null;
        }
        return jSONArray.toList(cls, xf2_dArr);
    }

    public Long getLong(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to Long");
            return null;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        return str2.indexOf(46) != -1 ? Long.valueOf((long) Double.parseDouble(str2)) : Long.valueOf(Long.parseLong(str2));
    }

    public long getLongValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to long value");
            return 0L;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return 0L;
        }
        return str2.indexOf(46) != -1 ? (long) Double.parseDouble(str2) : Long.parseLong(str2);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, Class<T> cls, xf2$d... xf2_dArr) {
        w63 w63VarQ;
        T t = (T) super.get((Object) str);
        if (t == 0) {
            return null;
        }
        if (cls != Object.class || xf2_dArr.length != 0) {
            boolean z = false;
            for (xf2$d xf2_d : xf2_dArr) {
                if (xf2_d == xf2$d.FieldBased) {
                    z = true;
                    break;
                }
            }
            Type type = t.getClass();
            hd3 hd3VarI = ce2.i();
            Function functionT = hd3VarI.t(type, cls);
            if (functionT != null) {
                return (T) functionT.apply(t);
            }
            if (t instanceof Map) {
                return (T) hd3VarI.q(cls, z).createInstance((Map) t, xf2_dArr);
            }
            if (t instanceof Collection) {
                return (T) hd3VarI.q(cls, z).createInstance((Collection) t);
            }
            Class clsN = c55.n(cls);
            if (!clsN.isInstance(t)) {
                if (t instanceof String) {
                    String str2 = (String) t;
                    if (str2.isEmpty() || "null".equals(str2)) {
                        return null;
                    }
                    if (clsN.isEnum()) {
                        w63VarQ = hd3VarI.q(clsN, z);
                        if (w63VarQ instanceof x93) {
                            return (T) ((x93) w63VarQ).b(wq1.a(str2));
                        }
                    } else {
                        w63VarQ = null;
                    }
                } else {
                    w63VarQ = null;
                }
                String strS = td2.s(t);
                xf2 xf2VarG1 = xf2.g1(strS);
                xf2VarG1.a.c(xf2_dArr);
                if (w63VarQ == null) {
                    w63VarQ = hd3VarI.q(clsN, z);
                }
                T t2 = (T) w63VarQ.readObject(xf2VarG1, null, null, 0L);
                if (xf2VarG1.w0()) {
                    return t2;
                }
                me2.a("not support input ", strS);
                return null;
            }
        }
        return t;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public Object getOrDefault(Object obj, Object obj2) {
        return ((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID)) ? super.getOrDefault((Object) obj.toString(), obj2) : super.getOrDefault(obj, obj2);
    }

    public Short getShort(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Short) {
            return (Short) obj;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to Short");
            return null;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        return Short.valueOf(Short.parseShort(str2));
    }

    public short getShortValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).shortValue();
        }
        if (!(obj instanceof String)) {
            ge2.a("Can not cast '", obj.getClass(), "' to short value");
            return (short) 0;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return (short) 0;
        }
        return Short.parseShort(str2);
    }

    public int getSize(String str) {
        Object obj = get(str);
        if (obj instanceof Map) {
            return ((Map) obj).size();
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).size();
        }
        return 0;
    }

    public String getString(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Date) {
            return bo0.O0(((Date) obj).getTime(), false, bo0.a);
        }
        return ((obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Number) || (obj instanceof UUID) || (obj instanceof Enum) || (obj instanceof TemporalAccessor)) ? obj.toString() : td2.s(obj);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    /* JADX WARN: Code duplicated, block: B:69:0x0108  */
    /* JADX WARN: Code duplicated, block: B:71:0x0113  */
    /* JADX WARN: Code duplicated, block: B:73:0x0134  */
    /* JADX WARN: Code duplicated, block: B:75:0x0137  */
    /* JADX WARN: Code duplicated, block: B:77:0x013b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0143  */
    /* JADX WARN: Code duplicated, block: B:81:0x014c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0154  */
    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Code duplicated, block: B:89:0x0166  */
    /* JADX WARN: Code duplicated, block: B:91:0x016e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0177  */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0113, please report this as an issue */
    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Object obj2;
        Function functionT;
        boolean zStartsWith;
        Class<?> declaringClass;
        String strSubstring;
        Object obj3;
        String name = method.getName();
        int parameterCount = method.getParameterCount();
        Class<?> returnType = method.getReturnType();
        Class<?> cls = Void.TYPE;
        if (parameterCount == 1) {
            if ("equals".equals(name)) {
                return Boolean.valueOf(equals(objArr[0]));
            }
            Class<?>[] interfaces = obj.getClass().getInterfaces();
            Class<?> cls2 = interfaces.length == 1 ? interfaces[0] : null;
            if (returnType != cls && returnType != cls2) {
                ee2.a(name, "' is not a setter");
                return null;
            }
            String jSONFieldName = getJSONFieldName(method);
            if (jSONFieldName == null) {
                if (!name.startsWith("set")) {
                    ee2.a(name, "' is not a setter");
                    return null;
                }
                String strSubstring2 = name.substring(3);
                if (strSubstring2.length() == 0) {
                    ee2.a(name, "' is an illegal setter");
                    return null;
                }
                jSONFieldName = Character.toLowerCase(strSubstring2.charAt(0)) + strSubstring2.substring(1);
            }
            put(jSONFieldName, objArr[0]);
            if (returnType != cls) {
                return obj;
            }
            return null;
        }
        if (parameterCount != 0) {
            zu.a(method.toGenericString());
            return null;
        }
        if (returnType == cls) {
            ee2.a(name, "' is not a getter");
            return null;
        }
        String jSONFieldName2 = getJSONFieldName(method);
        if (jSONFieldName2 == null) {
            if (name.startsWith("get")) {
                zStartsWith = false;
            } else {
                zStartsWith = name.startsWith("with");
                if (!zStartsWith) {
                    if (name.startsWith("is")) {
                        if ("hashCode".equals(name)) {
                            return Integer.valueOf(hashCode());
                        }
                        if ("toString".equals(name)) {
                            return toString();
                        }
                        if (name.startsWith("entrySet")) {
                            return entrySet();
                        }
                        if ("size".equals(name)) {
                            return Integer.valueOf(size());
                        }
                        declaringClass = method.getDeclaringClass();
                        if (!declaringClass.isInterface() && !Modifier.isAbstract(method.getModifiers()) && !md2.p && !md2.q) {
                            return (Object) md2.e(declaringClass).findSpecial(declaringClass, method.getName(), MethodType.methodType(returnType), declaringClass).invoke(obj);
                        }
                        ee2.a(name, "' is not a getter");
                        return null;
                    }
                    if ("isEmpty".equals(name)) {
                        obj3 = get("empty");
                        if (obj3 == null) {
                            return Boolean.valueOf(isEmpty());
                        }
                        obj2 = obj3;
                    } else {
                        strSubstring = name.substring(2);
                        if (!strSubstring.isEmpty()) {
                            ee2.a(name, "' is an illegal getter");
                            return null;
                        }
                        obj2 = get(Character.toLowerCase(strSubstring.charAt(0)) + strSubstring.substring(1));
                        if (obj2 == null) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
            int length = name.length();
            int i = zStartsWith ? 4 : 3;
            if (length > i) {
                char[] cArr = new char[name.length() - i];
                name.getChars(i, name.length(), cArr, 0);
                char c = cArr[0];
                if (c >= 'A' && c <= 'Z') {
                    cArr[0] = (char) (c + ' ');
                }
                String str = new String(cArr);
                if (str.isEmpty()) {
                    ee2.a(name, "' is an illegal getter");
                    return null;
                }
                obj2 = get(str);
                if (obj2 == null) {
                    return null;
                }
            } else {
                if (name.startsWith("is")) {
                    if ("hashCode".equals(name)) {
                        return Integer.valueOf(hashCode());
                    }
                    if ("toString".equals(name)) {
                        return toString();
                    }
                    if (name.startsWith("entrySet")) {
                        return entrySet();
                    }
                    if ("size".equals(name)) {
                        return Integer.valueOf(size());
                    }
                    declaringClass = method.getDeclaringClass();
                    if (!declaringClass.isInterface()) {
                    }
                    ee2.a(name, "' is not a getter");
                    return null;
                }
                if ("isEmpty".equals(name)) {
                    obj3 = get("empty");
                    if (obj3 == null) {
                        return Boolean.valueOf(isEmpty());
                    }
                    obj2 = obj3;
                } else {
                    strSubstring = name.substring(2);
                    if (!strSubstring.isEmpty()) {
                        ee2.a(name, "' is an illegal getter");
                        return null;
                    }
                    obj2 = get(Character.toLowerCase(strSubstring.charAt(0)) + strSubstring.substring(1));
                    if (obj2 == null) {
                        return Boolean.FALSE;
                    }
                }
            }
        } else {
            obj2 = get(jSONFieldName2);
            if (obj2 == null) {
                return null;
            }
        }
        return (returnType.isInstance(obj2) || (functionT = ce2.i().t(obj2.getClass(), method.getGenericReturnType())) == null) ? obj2 : functionT.apply(obj2);
    }

    public boolean isValid(eg2 eg2Var) {
        return eg2Var.l(this);
    }

    public vd2 putArray(String str) {
        vd2 vd2Var = new vd2();
        put(str, vd2Var);
        return vd2Var;
    }

    public ie2 putObject(String str) {
        ie2 ie2Var = new ie2();
        put(str, ie2Var);
        return ie2Var;
    }

    public <T> T to(Type type, xf2$d... xf2_dArr) {
        long j = 0;
        boolean z = false;
        for (xf2$d xf2_d : xf2_dArr) {
            if (xf2_d == xf2$d.FieldBased) {
                z = true;
            }
            j |= xf2_d.mask;
        }
        return type == String.class ? (T) toString() : (T) ce2.i().q(type, z).createInstance(this, j);
    }

    public byte[] toJSONBBytes(ig2$b... ig2_bArr) {
        ig2 ig2VarT0 = ig2.t0(ig2_bArr);
        try {
            ig2VarT0.B0(this);
            ig2VarT0.F0(this);
            byte[] bArrL = ig2VarT0.l();
            ig2VarT0.close();
            return bArrL;
        } catch (Throwable th) {
            if (ig2VarT0 != null) {
                try {
                    ig2VarT0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public String toJSONString(ig2$b... ig2_bArr) {
        return toString(ig2_bArr);
    }

    public <T> T toJavaObject(Class<T> cls, xf2$d... xf2_dArr) {
        return (T) to((Class) cls, xf2_dArr);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        ig2 ig2VarQ0 = ig2.q0();
        try {
            ig2VarQ0.B0(this);
            ig2VarQ0.F0(this);
            String string = ig2VarQ0.toString();
            ig2VarQ0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarQ0 != null) {
                try {
                    ig2VarQ0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public ie2(int i) {
        super(i);
    }

    public ie2(int i, float f) {
        super(i, f);
    }

    public static <T> T parseObject(String str, Class<T> cls, xf2$d... xf2_dArr) {
        return (T) td2.q(str, cls, xf2_dArr);
    }

    public static String toJSONString(Object obj, ig2$b... ig2_bArr) {
        return td2.u(obj, ig2_bArr);
    }

    public <T> T toJavaObject(Type type, xf2$d... xf2_dArr) {
        return (T) to(type, xf2_dArr);
    }

    public ie2(int i, float f, boolean z) {
        super(i, f, z);
    }

    public static <T> T parseObject(String str, Type type, xf2$d... xf2_dArr) {
        return (T) td2.f(str, type, xf2_dArr);
    }

    @Override // java.util.HashMap, java.util.AbstractMap
    public /* bridge */ /* synthetic */ Object clone() {
        return clone();
    }

    public <T> T toJavaObject(z45 z45Var, xf2$d... xf2_dArr) {
        return (T) to(z45Var, xf2_dArr);
    }

    public ie2(Map map) {
        super(map);
    }

    public static ie2 from(Object obj, ig2$b... ig2_bArr) {
        return (ie2) td2.h(obj, ig2_bArr);
    }

    public static <T> T parseObject(String str, z45 z45Var, xf2$d... xf2_dArr) {
        return (T) td2.j(str, z45Var, xf2_dArr);
    }

    public static ie2 parseObject(String str) {
        return td2.n(str);
    }

    public static ie2 of(String str, Object obj) {
        ie2 ie2Var = new ie2(1);
        ie2Var.put(str, obj);
        return ie2Var;
    }

    public static ie2 of(String str, Object obj, String str2, Object obj2) {
        ie2 ie2Var = new ie2(2);
        ie2Var.put(str, obj);
        ie2Var.put(str2, obj2);
        return ie2Var;
    }

    public static ie2 of(String str, Object obj, String str2, Object obj2, String str3, Object obj3) {
        ie2 ie2Var = new ie2(3);
        ie2Var.put(str, obj);
        ie2Var.put(str2, obj2);
        ie2Var.put(str3, obj3);
        return ie2Var;
    }

    public String toString(ig2$b... ig2_bArr) {
        ig2 ig2VarS0 = ig2.s0(ig2_bArr);
        try {
            ig2VarS0.B0(this);
            ig2VarS0.F0(this);
            String string = ig2VarS0.toString();
            ig2VarS0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarS0 != null) {
                try {
                    ig2VarS0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static ie2 of(String str, Object obj, String str2, Object obj2, String str3, Object obj3, String str4, Object obj4) {
        ie2 ie2Var = new ie2(4);
        ie2Var.put(str, obj);
        ie2Var.put(str2, obj2);
        ie2Var.put(str3, obj3);
        ie2Var.put(str4, obj4);
        return ie2Var;
    }

    public Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, obj);
    }

    public Object get(String str) {
        return super.get((Object) str);
    }

    public static ie2 of() {
        return new ie2();
    }

    public <T> T to(Function<ie2, T> function) {
        return function.apply(this);
    }

    public boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public <T> T to(z45 z45Var, xf2$d... xf2_dArr) {
        return (T) to(z45Var.d(), xf2_dArr);
    }

    public <T> T to(Class<T> cls, xf2$d... xf2_dArr) {
        long j = 0;
        boolean z = false;
        for (xf2$d xf2_d : xf2_dArr) {
            if (xf2_d == xf2$d.FieldBased) {
                z = true;
            }
            j |= xf2_d.mask;
        }
        if (cls == String.class) {
            return (T) toString();
        }
        return (T) ce2.i().q(cls, z).createInstance(this, j);
    }

    public Date getDate(String str, Date date) {
        Date date2 = getDate(str);
        return date2 == null ? date : date2;
    }

    public static void valueFilter(Iterable<?> iterable, m85 m85Var) {
        for (Object obj : iterable) {
            if (obj instanceof Map) {
                valueFilter((Map) obj, m85Var);
            } else if (obj instanceof Iterable) {
                valueFilter((Iterable<?>) obj, m85Var);
            }
        }
    }

    public boolean getBooleanValue(String str, boolean z) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return z;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue() == 1;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            return "true".equalsIgnoreCase(str2) || WakedResultReceiver.CONTEXT_KEY.equals(str2);
        }
        ge2.a("Can not cast '", obj.getClass(), "' to boolean value");
        return false;
    }

    public void valueFilter(m85 m85Var) {
        valueFilter(this, m85Var);
    }

    public int getIntValue(String str, int i) {
        Object obj = super.get((Object) str);
        if (obj != null) {
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (!str2.isEmpty() && !"null".equalsIgnoreCase(str2)) {
                    if (str2.indexOf(46) != -1) {
                        return (int) Double.parseDouble(str2);
                    }
                    return Integer.parseInt(str2);
                }
            } else {
                ge2.a("Can not cast '", obj.getClass(), "' to int value");
                return 0;
            }
        }
        return i;
    }

    public long getLongValue(String str, long j) {
        Object obj = super.get((Object) str);
        if (obj != null) {
            if (obj instanceof Number) {
                return ((Number) obj).longValue();
            }
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (!str2.isEmpty() && !"null".equalsIgnoreCase(str2)) {
                    if (str2.indexOf(46) != -1) {
                        return (long) Double.parseDouble(str2);
                    }
                    return Long.parseLong(str2);
                }
            } else {
                ge2.a("Can not cast '", obj.getClass(), "' to long value");
                return 0L;
            }
        }
        return j;
    }

    public static void nameFilter(Iterable<?> iterable, s33 s33Var) {
        for (Object obj : iterable) {
            if (obj instanceof ie2) {
                ((ie2) obj).nameFilter(s33Var);
            } else if (obj instanceof Iterable) {
                nameFilter((Iterable<?>) obj, s33Var);
            }
        }
    }

    public void nameFilter(s33 s33Var) {
        nameFilter(this, s33Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, Type type, xf2$d... xf2_dArr) {
        T t = (T) super.get((Object) str);
        if (t == 0) {
            return null;
        }
        if (type != Object.class || xf2_dArr.length != 0) {
            boolean z = false;
            for (xf2$d xf2_d : xf2_dArr) {
                if (xf2_d == xf2$d.FieldBased) {
                    z = true;
                    break;
                }
            }
            Class<?> cls = t.getClass();
            hd3 hd3VarI = ce2.i();
            Function functionT = hd3VarI.t(cls, type);
            if (functionT != null) {
                return (T) functionT.apply(t);
            }
            if (t instanceof Map) {
                return (T) hd3VarI.q(type, z).createInstance((Map) t, xf2_dArr);
            }
            if (t instanceof Collection) {
                return (T) hd3VarI.q(type, z).createInstance((Collection) t);
            }
            if (!(type instanceof Class) || !((Class) type).isInstance(t)) {
                if (t instanceof String) {
                    String str2 = (String) t;
                    if (str2.isEmpty() || "null".equals(str2)) {
                        return null;
                    }
                }
                xf2 xf2VarG1 = xf2.g1(td2.s(t));
                xf2VarG1.a.c(xf2_dArr);
                return (T) hd3VarI.q(type, z).readObject(xf2VarG1, null, null, 0L);
            }
        }
        return t;
    }

    public <T> T getObject(String str, z45 z45Var, xf2$d... xf2_dArr) {
        return (T) getObject(str, z45Var.a, xf2_dArr);
    }

    public <T> T getObject(String str, Function<ie2, T> function) {
        ie2 jSONObject = getJSONObject(str);
        if (jSONObject == null) {
            return null;
        }
        return function.apply(jSONObject);
    }
}
