package com.alibaba.fastjson;

import cn.jpush.android.service.WakedResultReceiver;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.be3;
import defpackage.c55;
import defpackage.ce2;
import defpackage.ce3;
import defpackage.fe2;
import defpackage.ge2;
import defpackage.hd3;
import defpackage.he2;
import defpackage.ig2$b;
import defpackage.ph5;
import defpackage.td2;
import defpackage.w63;
import defpackage.xf2;
import defpackage.xf2$d;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JSONObject extends JSON implements Map<String, Object>, Cloneable, Serializable, InvocationHandler, ph5 {
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    static w63 arrayReader = null;
    static w63 objectReader = null;
    private static final long serialVersionUID = 1;
    private final Map<String, Object> map;

    public JSONObject(int i, boolean z) {
        if (z) {
            this.map = new LinkedHashMap(i);
        } else {
            this.map = new HashMap(i);
        }
    }

    @Override // java.util.Map
    public void clear() {
        this.map.clear();
    }

    public Object clone() {
        return new JSONObject((Map<String, Object>) (this.map instanceof LinkedHashMap ? new LinkedHashMap(this.map) : new HashMap(this.map)));
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        boolean zContainsKey = this.map.containsKey(obj);
        return (zContainsKey || !((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID))) ? zContainsKey : this.map.containsKey(obj.toString());
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map$Entry<String, Object>> entrySet() {
        return this.map.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.map.equals(obj);
    }

    public JSONObject fluentClear() {
        this.map.clear();
        return this;
    }

    public JSONObject fluentPut(String str, Object obj) {
        this.map.put(str, obj);
        return this;
    }

    public JSONObject fluentPutAll(Map<? extends String, ? extends Object> map) {
        this.map.putAll(map);
        return this;
    }

    public JSONObject fluentRemove(Object obj) {
        this.map.remove(obj);
        return this;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        Object obj2 = this.map.get(obj);
        return (obj2 == null && ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof Character))) ? this.map.get(obj.toString()) : obj2;
    }

    public BigDecimal getBigDecimal(String str) {
        Object obj = this.map.get(str);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Number)) {
            if (obj instanceof String) {
                return c55.M((String) obj);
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
        Object obj = this.map.get(str);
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
        Object obj = this.map.get(str);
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
        Boolean boolO = c55.O(get(str));
        if (boolO == null) {
            return false;
        }
        return boolO.booleanValue();
    }

    public Byte getByte(String str) {
        Object obj = this.map.get(str);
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
        Object obj = this.map.get(str);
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
            return IOUtils.decodeBase64((String) obj);
        }
        fe2.a("can not cast to byte[], value : ", obj);
        return null;
    }

    public Date getDate(String str) {
        return c55.S(get(str));
    }

    public Double getDouble(String str) {
        Object obj = this.map.get(str);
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
        Object obj = this.map.get(str);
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
        Object obj = this.map.get(str);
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
        Object obj = this.map.get(str);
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

    public Map<String, Object> getInnerMap() {
        return this.map;
    }

    public int getIntValue(String str) {
        Object obj = this.map.get(str);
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
        Object obj = this.map.get(str);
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

    public JSONArray getJSONArray(String str) {
        Object obj = this.map.get(str);
        if (obj == null || (obj instanceof JSONArray)) {
            return (JSONArray) obj;
        }
        if (!(obj instanceof String)) {
            return obj instanceof List ? new JSONArray((List) obj) : JSON.parseArray(JSON.toJSONString(obj));
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        xf2 xf2VarG1 = xf2.g1(str2);
        w63 w63VarJ0 = arrayReader;
        if (w63VarJ0 == null) {
            w63VarJ0 = xf2VarG1.j0(JSONArray.class);
            arrayReader = w63VarJ0;
        }
        return (JSONArray) w63VarJ0.readObject(xf2VarG1, null, null, 0L);
    }

    public JSONObject getJSONObject(String str) {
        Object obj = this.map.get(str);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Map) {
                return new JSONObject((Map<String, Object>) obj);
            }
            if (obj == null) {
                return null;
            }
            be3 be3VarH = ce2.j().h(obj.getClass());
            if (be3VarH instanceof ce3) {
                return new JSONObject(((ce3) be3VarH).b(obj));
            }
            return null;
        }
        String str2 = (String) obj;
        if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
            return null;
        }
        xf2 xf2VarG1 = xf2.g1(str2);
        w63 w63VarJ0 = objectReader;
        if (w63VarJ0 == null) {
            w63VarJ0 = xf2VarG1.j0(JSONObject.class);
            objectReader = w63VarJ0;
        }
        return (JSONObject) w63VarJ0.readObject(xf2VarG1, null, null, 0L);
    }

    public Long getLong(String str) {
        Object obj = this.map.get(str);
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
        Object obj = this.map.get(str);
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

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, Class<T> cls, Feature... featureArr) {
        T t = (T) this.map.get(str);
        if (t == 0) {
            return null;
        }
        if (cls == Object.class && (t instanceof JSONObject)) {
            return t;
        }
        if (cls != Object.class && cls.isInstance(t)) {
            return t;
        }
        hd3 hd3VarI = ce2.i();
        Function functionT = hd3VarI.t(t.getClass(), cls);
        if (functionT != null) {
            return (T) functionT.apply(t);
        }
        if (t instanceof String) {
            String str2 = (String) t;
            if (str2.isEmpty() || "null".equals(str2)) {
                return null;
            }
        }
        xf2 xf2VarH1 = xf2.h1(JSON.toJSONString(t), JSON.createReadContext(ce2.i(), JSON.DEFAULT_PARSER_FEATURE, featureArr));
        w63 w63VarQ = hd3VarI.q(cls, xf2VarH1.b0().r(xf2$d.FieldBased));
        String str3 = JSON.DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str3)) {
            xf2VarH1.b0().u(str3);
        }
        return (T) w63VarQ.readObject(xf2VarH1, null, null, 0L);
    }

    public Short getShort(String str) {
        Object obj = this.map.get(str);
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
        Object obj = this.map.get(str);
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

    public java.sql.Date getSqlDate(String str) {
        return (java.sql.Date) c55.b(get(str), java.sql.Date.class, ce2.i());
    }

    public String getString(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public Timestamp getTimestamp(String str) {
        return (Timestamp) c55.b(get(str), Timestamp.class, ce2.i());
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.map.hashCode();
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Class<?>[] parameterTypes = method.getParameterTypes();
        int length = parameterTypes.length;
        Class<?> cls = Void.TYPE;
        if (length == 1) {
            if ("equals".equals(method.getName())) {
                return Boolean.valueOf(equals(objArr[0]));
            }
            if (method.getReturnType() != cls) {
                he2.a("illegal setter");
                return null;
            }
            JSONField jSONField = (JSONField) method.getAnnotation(JSONField.class);
            String strName = (jSONField == null || jSONField.name().length() == 0) ? null : jSONField.name();
            if (strName == null) {
                String name = method.getName();
                if (!name.startsWith("set")) {
                    he2.a("illegal setter");
                    return null;
                }
                String strSubstring = name.substring(3);
                if (strSubstring.length() == 0) {
                    he2.a("illegal setter");
                    return null;
                }
                strName = Character.toLowerCase(strSubstring.charAt(0)) + strSubstring.substring(1);
            }
            this.map.put(strName, objArr[0]);
            return null;
        }
        if (parameterTypes.length != 0) {
            zu.a(method.toGenericString());
            return null;
        }
        if (method.getReturnType() == cls) {
            he2.a("illegal getter");
            return null;
        }
        JSONField jSONField2 = (JSONField) method.getAnnotation(JSONField.class);
        String strName2 = (jSONField2 == null || jSONField2.name().length() == 0) ? null : jSONField2.name();
        if (strName2 == null) {
            String name2 = method.getName();
            if (name2.startsWith("get")) {
                String strSubstring2 = name2.substring(3);
                if (strSubstring2.length() == 0) {
                    he2.a("illegal getter");
                    return null;
                }
                strName2 = Character.toLowerCase(strSubstring2.charAt(0)) + strSubstring2.substring(1);
            } else {
                if (!name2.startsWith("is")) {
                    if (name2.startsWith("hashCode")) {
                        return Integer.valueOf(hashCode());
                    }
                    if (name2.startsWith("toString")) {
                        return toString();
                    }
                    he2.a("illegal getter");
                    return null;
                }
                String strSubstring3 = name2.substring(2);
                if (strSubstring3.length() == 0) {
                    he2.a("illegal getter");
                    return null;
                }
                strName2 = Character.toLowerCase(strSubstring3.charAt(0)) + strSubstring3.substring(1);
            }
        }
        return TypeUtils.cast(this.map.get(strName2), method.getGenericReturnType(), ParserConfig.getGlobalInstance());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.map.keySet();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(String str, Object obj) {
        return put2(str, obj);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        this.map.putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return this.map.remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.map.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson.JSON
    public <T> T toJavaObject(Class<T> cls) {
        return (cls != Map.class && (cls != Object.class || containsKey(JSON.DEFAULT_TYPE_KEY)) && !cls.isInstance(this)) ? (T) ce2.i().p(cls).createInstance(this, xf2$d.SupportSmartMatch.mask) : this;
    }

    public String toString() {
        return td2.u(this, ig2$b.ReferenceDetection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ph5
    public <T> T unwrap(Class<T> cls) {
        return cls == Map.class ? (T) this.map : this;
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return this.map.values();
    }

    /* JADX INFO: renamed from: put, reason: avoid collision after fix types in other method */
    public Object put2(String str, Object obj) {
        return this.map.put(str, obj);
    }

    public JSONObject(Map<String, Object> map) {
        if (map != null) {
            this.map = map;
        } else {
            xm5.a("map is null.");
            throw null;
        }
    }

    public JSONObject(boolean z) {
        this(16, z);
    }

    public JSONObject(int i) {
        this(i, false);
    }

    public JSONObject() {
        this(16, false);
    }

    @Override // com.alibaba.fastjson.JSON
    public <T> T toJavaObject(Type type) {
        if (type instanceof Class) {
            return (T) ce2.i().p(type).createInstance(this, 0L);
        }
        return (T) td2.d(td2.s(this), type);
    }

    public static <T> T toJavaObject(JSON json, Class<T> cls) {
        return (T) c55.b(json, cls, ce2.i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T toJavaObject(Class<T> cls, ParserConfig parserConfig, int i) {
        return (cls != Map.class && (cls != Object.class || containsKey(JSON.DEFAULT_TYPE_KEY))) ? (T) TypeUtils.castToJavaBean(this, cls, parserConfig) : this;
    }

    public <T> T getObject(String str, Class<T> cls) {
        return (T) getObject(str, (Class) cls, new Feature[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, TypeReference typeReference) {
        Class cls;
        T t = (T) this.map.get(str);
        if (typeReference != null) {
            Type type = typeReference.getType();
            if (!(type instanceof Class) || (cls = (Class) type) == Object.class || !cls.isInstance(t)) {
                hd3 hd3VarI = ce2.i();
                Function functionT = hd3VarI.t(t.getClass(), type);
                if (functionT != null) {
                    return (T) functionT.apply(t);
                }
                if (t instanceof String) {
                    String str2 = (String) t;
                    if (str2.isEmpty() || "null".equals(str2)) {
                        return null;
                    }
                }
                String jSONString = JSON.toJSONString(t);
                w63 w63VarP = hd3VarI.p(type);
                xf2 xf2VarG1 = xf2.g1(jSONString);
                String str3 = JSON.DEFFAULT_DATE_FORMAT;
                if (!"yyyy-MM-dd HH:mm:ss".equals(str3)) {
                    xf2VarG1.b0().u(str3);
                }
                return (T) w63VarP.readObject(xf2VarG1, null, null, 0L);
            }
        }
        return t;
    }

    public <T> T getObject(String str, Type type) {
        return (T) getObject(str, type, new Feature[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, Type type, Feature... featureArr) {
        Class cls;
        T t = (T) this.map.get(str);
        if (t == 0) {
            return null;
        }
        if ((type instanceof Class) && (cls = (Class) type) != Object.class && cls.isInstance(t)) {
            return t;
        }
        hd3 hd3VarI = ce2.i();
        Function functionT = hd3VarI.t(t.getClass(), type);
        if (functionT != null) {
            return (T) functionT.apply(t);
        }
        if ((t instanceof String) && ((String) t).isEmpty()) {
            return null;
        }
        xf2 xf2VarH1 = xf2.h1(JSON.toJSONString(t), JSON.createReadContext(ce2.i(), JSON.DEFAULT_PARSER_FEATURE, featureArr));
        w63 w63VarQ = hd3VarI.q(type, xf2VarH1.b0().r(xf2$d.FieldBased));
        String str2 = JSON.DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str2)) {
            xf2VarH1.b0().u(str2);
        }
        return (T) w63VarQ.readObject(xf2VarH1, null, null, 0L);
    }
}
