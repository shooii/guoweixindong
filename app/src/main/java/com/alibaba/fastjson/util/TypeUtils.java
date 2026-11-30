package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.amap.api.services.district.DistrictSearchQuery;
import defpackage.bo0;
import defpackage.c55;
import defpackage.ce2;
import defpackage.fe2;
import defpackage.nc0;
import defpackage.oc0;
import defpackage.pd2;
import defpackage.xx2;
import java.io.InputStream;
import java.io.Reader;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class TypeUtils {
    static final long FNV1A_64_MAGIC_HASHCODE = -3750763034362895579L;
    static final long FNV1A_64_MAGIC_PRIME = 1099511628211L;
    private static boolean PATH_CLASS_ERROR = false;
    public static boolean compatibleWithFieldName = false;
    public static boolean compatibleWithJavaBean = false;
    private static volatile Map<Class, String[]> kotlinIgnores = null;
    private static volatile boolean kotlinIgnores_error = false;
    private static volatile boolean kotlin_class_klass_error = false;
    private static volatile boolean kotlin_error = false;
    private static volatile Constructor kotlin_kclass_constructor = null;
    private static volatile Method kotlin_kclass_getConstructors = null;
    private static volatile Method kotlin_kfunction_getParameters = null;
    private static volatile Method kotlin_kparameter_getName = null;
    private static volatile Class kotlin_metadata = null;
    private static volatile boolean kotlin_metadata_error = false;
    private static ConcurrentMap<String, Class<?>> mappings = new ConcurrentHashMap(256, 0.75f, 1);
    private static Class<?> pathClass = null;
    private static boolean setAccessibleEnable = true;
    private static Class<? extends Annotation> transientClass;
    private static boolean transientClassInited;

    public static byte byteValue(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (byte) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.byteValueExact() : bigDecimal.byteValue();
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6, types: [T, java.util.HashMap, java.util.Map] */
    public static <T> T cast(Object obj, ParameterizedType parameterizedType, ParserConfig parserConfig) {
        Type rawType = parameterizedType.getRawType();
        if (rawType == List.class || rawType == ArrayList.class) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof List) {
                List list = (List) obj;
                ?? r10 = (T) new ArrayList(list.size());
                for (int i = 0; i < list.size(); i++) {
                    Object obj2 = list.get(i);
                    r10.add(type instanceof Class ? (obj2 == null || obj2.getClass() != JSONObject.class) ? cast(obj2, (Class) type, parserConfig) : ((JSONObject) obj2).toJavaObject((Class) type, parserConfig, 0) : cast(obj2, type, parserConfig));
                }
                return r10;
            }
        }
        if (rawType == Set.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == Collection.class || rawType == List.class || rawType == ArrayList.class) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof Iterable) {
                T t = (rawType == Set.class || rawType == HashSet.class) ? (T) new HashSet() : rawType == TreeSet.class ? (T) new TreeSet() : (T) new ArrayList();
                Iterator<T> it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    T next = it.next();
                    ((Collection) t).add(type2 instanceof Class ? (next == null || next.getClass() != JSONObject.class) ? cast((Object) next, (Class) type2, parserConfig) : ((JSONObject) next).toJavaObject((Class) type2, parserConfig, 0) : cast(next, type2, parserConfig));
                }
                return t;
            }
        }
        if (rawType == Map.class || rawType == HashMap.class) {
            Type type3 = parameterizedType.getActualTypeArguments()[0];
            Type type4 = parameterizedType.getActualTypeArguments()[1];
            if (obj instanceof Map) {
                ?? r11 = (T) new HashMap();
                for (Map$Entry map$Entry : ((Map) obj).entrySet()) {
                    r11.put(cast(map$Entry.getKey(), type3, parserConfig), cast(map$Entry.getValue(), type4, parserConfig));
                }
                return r11;
            }
        }
        if ((obj instanceof String) && ((String) obj).length() == 0) {
            return null;
        }
        if (parameterizedType.getActualTypeArguments().length == 1 && (parameterizedType.getActualTypeArguments()[0] instanceof WildcardType)) {
            return (T) cast(obj, rawType, parserConfig);
        }
        if (rawType == Map$Entry.class && (obj instanceof Map)) {
            Map map = (Map) obj;
            if (map.size() == 1) {
                return (T) ((Map$Entry) map.entrySet().iterator().next());
            }
        }
        if (!(rawType instanceof Class)) {
            fe2.a("can not cast to : ", parameterizedType);
            return null;
        }
        if (parserConfig == null) {
            String str = ParserConfig.DENY_PROPERTY;
        }
        fe2.a("TODO : ", parameterizedType);
        return null;
    }

    public static BigDecimal castToBigDecimal(Object obj) {
        return c55.L(obj);
    }

    public static BigInteger castToBigInteger(Object obj) {
        return c55.N(obj);
    }

    public static Boolean castToBoolean(Object obj) {
        return c55.O(obj);
    }

    public static Byte castToByte(Object obj) {
        return c55.Q(obj);
    }

    public static byte[] castToBytes(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return IOUtils.decodeBase64((String) obj);
        }
        fe2.a("can not cast to byte[], value : ", obj);
        return null;
    }

    public static Character castToChar(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (!(obj instanceof String)) {
            fe2.a("can not cast to char, value : ", obj);
            return null;
        }
        String str = (String) obj;
        if (str.length() == 0) {
            return null;
        }
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        fe2.a("can not cast to char, value : ", obj);
        return null;
    }

    public static Date castToDate(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        return obj instanceof String ? bo0.v((String) obj, str, null) : c55.S(obj);
    }

    public static Double castToDouble(Object obj) {
        return c55.T(obj);
    }

    public static Float castToFloat(Object obj) {
        return c55.V(obj);
    }

    public static Integer castToInt(Object obj) {
        return c55.Z(obj);
    }

    public static <T> T castToJavaBean(Map<String, Object> map, Class<T> cls, ParserConfig parserConfig) {
        int iIntValueExact;
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get("className");
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get("fileName");
                Number number = (Number) map.get("lineNumber");
                if (number == null) {
                    iIntValueExact = 0;
                } else {
                    iIntValueExact = number instanceof BigDecimal ? ((BigDecimal) number).intValueExact() : number.intValue();
                }
                return (T) new StackTraceElement(str, str2, str3, iIntValueExact);
            }
            if (map.get(JSON.DEFAULT_TYPE_KEY) instanceof String) {
                if (parserConfig == null) {
                    String str4 = ParserConfig.DENY_PROPERTY;
                }
                throw new JSONException("TODO");
            }
            if (cls.isInterface()) {
                if (map instanceof JSONObject) {
                } else {
                    new JSONObject(map);
                }
                if (parserConfig == null) {
                    ParserConfig.getGlobalInstance();
                }
                throw new JSONException("TODO");
            }
            if (cls == Locale.class) {
                Object obj = map.get("language");
                Object obj2 = map.get(DistrictSearchQuery.KEYWORDS_COUNTRY);
                if (obj instanceof String) {
                    String str5 = (String) obj;
                    if (obj2 instanceof String) {
                        return (T) new Locale(str5, (String) obj2);
                    }
                    if (obj2 == null) {
                        return (T) new Locale(str5);
                    }
                }
            }
            if (cls == String.class && (map instanceof JSONObject)) {
                return (T) map.toString();
            }
            if (cls == LinkedHashMap.class && (map instanceof JSONObject)) {
                T t = (T) ((JSONObject) map).getInnerMap();
                if (t instanceof LinkedHashMap) {
                    return t;
                }
                new LinkedHashMap().putAll(t);
            }
            return (T) ce2.i().p(cls).createInstance(map, 0L);
        } catch (Exception e) {
            pd2.a(e.getMessage(), e);
            return null;
        }
    }

    public static Long castToLong(Object obj) {
        return c55.a0(obj);
    }

    public static Short castToShort(Object obj) {
        return c55.c0(obj);
    }

    public static java.sql.Date castToSqlDate(Object obj) {
        return (java.sql.Date) c55.a(obj, java.sql.Date.class);
    }

    public static String castToString(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public static Timestamp castToTimestamp(Object obj) {
        return (Timestamp) c55.a(obj, Timestamp.class);
    }

    public static Type checkPrimitiveArray(GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        String strConcat = "[";
        while (genericComponentType instanceof GenericArrayType) {
            genericComponentType = ((GenericArrayType) genericComponentType).getGenericComponentType();
            strConcat = strConcat.concat(strConcat);
        }
        if (!(genericComponentType instanceof Class)) {
            return genericArrayType;
        }
        Class cls = (Class) genericComponentType;
        if (!cls.isPrimitive()) {
            return genericArrayType;
        }
        try {
            if (cls == Boolean.TYPE) {
                return Class.forName(strConcat + "Z");
            }
            if (cls == Character.TYPE) {
                return Class.forName(strConcat + "C");
            }
            if (cls == Byte.TYPE) {
                return Class.forName(strConcat + "B");
            }
            if (cls == Short.TYPE) {
                return Class.forName(strConcat + "S");
            }
            if (cls == Integer.TYPE) {
                return Class.forName(strConcat + "I");
            }
            if (cls == Long.TYPE) {
                return Class.forName(strConcat + "J");
            }
            if (cls == Float.TYPE) {
                return Class.forName(strConcat + "F");
            }
            if (cls != Double.TYPE) {
                return genericArrayType;
            }
            return Class.forName(strConcat + "D");
        } catch (ClassNotFoundException unused) {
            return genericArrayType;
        }
    }

    private static void computeFields(Class<?> cls, Map<String, String> map, PropertyNamingStrategy propertyNamingStrategy, Map<String, FieldInfo> map2, Field[] fieldArr) {
        int i;
        int i2;
        int i3;
        String strLabel;
        for (Field field : fieldArr) {
            if (!Modifier.isStatic(field.getModifiers())) {
                JSONField jSONField = (JSONField) getAnnotation(field, JSONField.class);
                String name = field.getName();
                if (jSONField == null) {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    strLabel = null;
                } else if (jSONField.serialize()) {
                    int iOrdinal = jSONField.ordinal();
                    int iOf = SerializerFeature.of(jSONField.serialzeFeatures());
                    int iOf2 = Feature.of(jSONField.parseFeatures());
                    if (jSONField.name().length() != 0) {
                        name = jSONField.name();
                    }
                    strLabel = jSONField.label().length() != 0 ? jSONField.label() : null;
                    i = iOrdinal;
                    i2 = iOf;
                    i3 = iOf2;
                }
                if (map == null || (name = map.get(name)) != null) {
                    if (propertyNamingStrategy != null) {
                        name = propertyNamingStrategy.translate(name);
                    }
                    String str = name;
                    if (!map2.containsKey(str)) {
                        map2.put(str, new FieldInfo(str, null, field, cls, null, i, i2, i3, null, jSONField, strLabel));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x029f  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:170:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:175:0x031d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0325  */
    /* JADX WARN: Code duplicated, block: B:181:0x0335  */
    /* JADX WARN: Code duplicated, block: B:184:0x0341  */
    /* JADX WARN: Code duplicated, block: B:186:0x0349  */
    /* JADX WARN: Code duplicated, block: B:188:0x034e  */
    /* JADX WARN: Code duplicated, block: B:192:0x035a  */
    /* JADX WARN: Code duplicated, block: B:229:0x040d A[PHI: r12
  0x040d: PHI (r12v7 java.util.Map<java.lang.String, java.lang.reflect.Field>) = 
  (r12v6 java.util.Map<java.lang.String, java.lang.reflect.Field>)
  (r12v8 java.util.Map<java.lang.String, java.lang.reflect.Field>)
  (r12v8 java.util.Map<java.lang.String, java.lang.reflect.Field>)
 binds: [B:228:0x040b, B:231:0x0414, B:241:0x0433] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:233:0x0417 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0419  */
    /* JADX WARN: Code duplicated, block: B:236:0x041f  */
    /* JADX WARN: Code duplicated, block: B:238:0x0425  */
    /* JADX WARN: Code duplicated, block: B:240:0x042f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0436  */
    /* JADX WARN: Code duplicated, block: B:245:0x0454  */
    /* JADX WARN: Code duplicated, block: B:247:0x045a  */
    /* JADX WARN: Code duplicated, block: B:250:0x0466 A[PHI: r0
  0x0466: PHI (r0v29 java.lang.String) = (r0v19 java.lang.String), (r0v31 java.lang.String) binds: [B:244:0x0452, B:246:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:253:0x0472  */
    /* JADX WARN: Code duplicated, block: B:255:0x0478  */
    /* JADX WARN: Code duplicated, block: B:256:0x047b  */
    /* JADX WARN: Code duplicated, block: B:263:0x048e  */
    /* JADX WARN: Code duplicated, block: B:267:0x049a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101 A[PHI: r6 r8 r21
  0x0101: PHI (r6v14 java.lang.String[]) = (r6v1 java.lang.String[]), (r6v1 java.lang.String[]), (r6v16 java.lang.String[]) binds: [B:44:0x00c5, B:46:0x00cf, B:48:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r8v14 java.lang.annotation.Annotation[][]) = 
  (r8v1 java.lang.annotation.Annotation[][])
  (r8v1 java.lang.annotation.Annotation[][])
  (r8v16 java.lang.annotation.Annotation[][])
 binds: [B:44:0x00c5, B:46:0x00cf, B:48:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r21v2 java.lang.reflect.Constructor<?>[]) = 
  (r21v0 java.lang.reflect.Constructor<?>[])
  (r21v7 java.lang.reflect.Constructor<?>[])
  (r21v7 java.lang.reflect.Constructor<?>[])
 binds: [B:44:0x00c5, B:46:0x00cf, B:48:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    public static List<FieldInfo> computeGetters(Class<?> cls, JSONType jSONType, Map<String, String> map, Map<String, Field> map2, boolean z, PropertyNamingStrategy propertyNamingStrategy) {
        Method[] methodArr;
        Method[] methodArr2;
        int iOrdinal;
        int iOf;
        int iOf2;
        Class cls2;
        int i;
        Map<String, Field> map3;
        String strSubstring;
        Field fieldFromCache;
        JSONField jSONField;
        String str;
        JSONField jSONField2;
        String propertyNameByMethodName;
        String propertyNameByCompatibleFieldName;
        Field fieldFromCache2;
        Method method;
        Field fieldFromCache3;
        JSONField jSONField3;
        Boolean bool;
        String strName;
        char cCharAt;
        int i2;
        Field fieldFromCache4;
        Constructor kotlinConstructor;
        Class<?> cls3 = cls;
        Map<String, String> map4 = map;
        Map<String, Field> map5 = map2;
        PropertyNamingStrategy propertyNamingStrategy2 = propertyNamingStrategy;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zIsKotlin = isKotlin(cls3);
        Method[] methods = cls3.getMethods();
        try {
            Arrays.sort(methods, new TypeUtils$MethodInheritanceComparator());
        } catch (Throwable unused) {
        }
        int length = methods.length;
        Constructor<?>[] declaredConstructors = null;
        String[] koltinConstructorParameters = null;
        short[] sArr = null;
        Annotation[][] parameterAnnotations = null;
        int i3 = 0;
        while (i3 < length) {
            Method method2 = methods[i3];
            String name = method2.getName();
            if (Modifier.isStatic(method2.getModifiers())) {
                map3 = map5;
                methodArr2 = methods;
            } else {
                Class<?> returnType = method2.getReturnType();
                if (returnType.equals(Void.TYPE) || method2.getParameterTypes().length != 0 || returnType == ClassLoader.class || returnType == InputStream.class || returnType == Reader.class) {
                    map3 = map5;
                    methodArr2 = methods;
                } else {
                    if (name.equals("getMetaClass")) {
                        methodArr = methods;
                        if (!returnType.getName().equals("groovy.lang.MetaClass")) {
                        }
                        map3 = map5;
                        methodArr2 = methodArr;
                    } else {
                        methodArr = methods;
                    }
                    if ((name.equals("getSuppressed") && method2.getDeclaringClass() == Throwable.class) || (zIsKotlin && isKotlinIgnore(cls3, name))) {
                        map3 = map5;
                        methodArr2 = methodArr;
                    } else {
                        Boolean bool2 = Boolean.FALSE;
                        JSONField superMethodAnnotation = (JSONField) getAnnotation(method2, JSONField.class);
                        if (superMethodAnnotation == null) {
                            superMethodAnnotation = getSuperMethodAnnotation(cls3, method2);
                        }
                        declaredConstructors = declaredConstructors;
                        if (superMethodAnnotation == null && zIsKotlin) {
                            if (declaredConstructors == null && (kotlinConstructor = getKotlinConstructor((declaredConstructors = cls3.getDeclaredConstructors()))) != null) {
                                parameterAnnotations = getParameterAnnotations(kotlinConstructor);
                                koltinConstructorParameters = getKoltinConstructorParameters(cls3);
                                if (koltinConstructorParameters != null) {
                                    String[] strArr = new String[koltinConstructorParameters.length];
                                    System.arraycopy(koltinConstructorParameters, 0, strArr, 0, koltinConstructorParameters.length);
                                    Arrays.sort(strArr);
                                    short[] sArr2 = new short[koltinConstructorParameters.length];
                                    for (short s = 0; s < koltinConstructorParameters.length; s = (short) (s + 1)) {
                                        sArr2[Arrays.binarySearch(strArr, koltinConstructorParameters[s])] = s;
                                    }
                                    koltinConstructorParameters = strArr;
                                    sArr = sArr2;
                                }
                            }
                            Constructor<?>[] constructorArr = declaredConstructors;
                            if (koltinConstructorParameters != null && sArr != null && name.startsWith("get")) {
                                String strDecapitalize = decapitalize(name.substring(3));
                                int iBinarySearch = Arrays.binarySearch(koltinConstructorParameters, strDecapitalize);
                                if (iBinarySearch >= 0) {
                                    i2 = iBinarySearch;
                                    break;
                                }
                                i2 = 0;
                                while (true) {
                                    if (i2 >= koltinConstructorParameters.length) {
                                        i2 = iBinarySearch;
                                        break;
                                    }
                                    if (strDecapitalize.equalsIgnoreCase(koltinConstructorParameters[i2])) {
                                        break;
                                    }
                                    i2++;
                                }
                                if (i2 >= 0) {
                                    Annotation[] annotationArr = parameterAnnotations[sArr[i2]];
                                    if (annotationArr != null) {
                                        int length2 = annotationArr.length;
                                        int i4 = 0;
                                        while (i4 < length2) {
                                            int i5 = i4;
                                            Annotation annotation = annotationArr[i5];
                                            int i6 = length2;
                                            if (annotation instanceof JSONField) {
                                                superMethodAnnotation = (JSONField) annotation;
                                                break;
                                            }
                                            i4 = i5 + 1;
                                            length2 = i6;
                                        }
                                    }
                                    if (superMethodAnnotation == null && (fieldFromCache4 = ParserConfig.getFieldFromCache(strDecapitalize, map5)) != null) {
                                        superMethodAnnotation = (JSONField) getAnnotation(fieldFromCache4, JSONField.class);
                                    }
                                }
                            }
                            declaredConstructors = constructorArr;
                        } else {
                            length = length;
                            i3 = i3;
                        }
                        short[] sArr3 = sArr;
                        Annotation[][] annotationArr2 = parameterAnnotations;
                        Method method3 = method2;
                        JSONField jSONField4 = superMethodAnnotation;
                        String[] strArr2 = koltinConstructorParameters;
                        String strLabel = null;
                        if (jSONField4 != null) {
                            if (jSONField4.serialize()) {
                                iOrdinal = jSONField4.ordinal();
                                iOf = SerializerFeature.of(jSONField4.serialzeFeatures());
                                iOf2 = Feature.of(jSONField4.parseFeatures());
                                if (jSONField4.name().length() != 0) {
                                    String strName2 = jSONField4.name();
                                    if (map4 == null || (strName2 = map4.get(strName2)) != null) {
                                        String str2 = strName2;
                                        cls3 = cls;
                                        i3 = i3;
                                        length = length;
                                        methodArr2 = methodArr;
                                        linkedHashMap.put(str2, new FieldInfo(str2, method3, null, cls3, null, iOrdinal, iOf, iOf2, jSONField4, null, null));
                                    }
                                    koltinConstructorParameters = strArr2;
                                    sArr = sArr3;
                                    parameterAnnotations = annotationArr2;
                                } else {
                                    cls3 = cls;
                                    i3 = i3;
                                    length = length;
                                    methodArr2 = methodArr;
                                    if (jSONField4.label().length() != 0) {
                                        strLabel = jSONField4.label();
                                    }
                                }
                                Map<String, Field> map6 = map5;
                                map4 = map4;
                                map3 = map6;
                                koltinConstructorParameters = strArr2;
                                sArr = sArr3;
                                parameterAnnotations = annotationArr2;
                            }
                            Map<String, Field> map7 = map5;
                            map4 = map4;
                            map3 = map7;
                            cls3 = cls;
                            i3 = i3;
                            length = length;
                            methodArr2 = methodArr;
                            koltinConstructorParameters = strArr2;
                            sArr = sArr3;
                            parameterAnnotations = annotationArr2;
                        } else {
                            cls3 = cls;
                            i3 = i3;
                            length = length;
                            methodArr2 = methodArr;
                            iOrdinal = 0;
                            iOf = 0;
                            iOf2 = 0;
                        }
                        if (name.startsWith("get")) {
                            if (name.length() >= 4 && !name.equals("getClass") && (!name.equals("getDeclaringClass") || !cls3.isEnum())) {
                                int i7 = 3;
                                char cCharAt2 = name.charAt(3);
                                if (Character.isUpperCase(cCharAt2)) {
                                    if (compatibleWithJavaBean) {
                                        propertyNameByMethodName = decapitalize(name.substring(i7));
                                    } else {
                                        propertyNameByMethodName = getPropertyNameByMethodName(name);
                                    }
                                    propertyNameByCompatibleFieldName = getPropertyNameByCompatibleFieldName(map5, name, propertyNameByMethodName, i7);
                                    fieldFromCache2 = null;
                                    if (!isJSONTypeIgnore(cls3, propertyNameByCompatibleFieldName)) {
                                        if (fieldFromCache2 == null) {
                                            fieldFromCache2 = ParserConfig.getFieldFromCache(propertyNameByCompatibleFieldName, map5);
                                        }
                                        Field field = fieldFromCache2;
                                        if (fieldFromCache2 == null) {
                                            method = method3;
                                            if (propertyNameByCompatibleFieldName.length() <= 1 && (cCharAt = propertyNameByCompatibleFieldName.charAt(1)) >= 'A' && cCharAt <= 'Z') {
                                                fieldFromCache3 = ParserConfig.getFieldFromCache(decapitalize(name.substring(3)), map5);
                                            }
                                            if (fieldFromCache3 != null) {
                                                jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                                if (jSONField3 != null) {
                                                    if (jSONField3.serialize()) {
                                                        iOrdinal = jSONField3.ordinal();
                                                        iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                        iOf2 = Feature.of(jSONField3.parseFeatures());
                                                        if (jSONField3.name().length() != 0) {
                                                            Boolean bool3 = Boolean.TRUE;
                                                            strName = jSONField3.name();
                                                            if (map4 != null || (strName = map4.get(strName)) != null) {
                                                                propertyNameByCompatibleFieldName = strName;
                                                                bool = bool3;
                                                            }
                                                            koltinConstructorParameters = strArr2;
                                                            sArr = sArr3;
                                                            parameterAnnotations = annotationArr2;
                                                        } else {
                                                            bool = bool2;
                                                        }
                                                        if (jSONField3.label().length() != 0) {
                                                            strLabel = jSONField3.label();
                                                        }
                                                    }
                                                }
                                                if (map4 != null || (propertyNameByCompatibleFieldName = map4.get(propertyNameByCompatibleFieldName)) != null) {
                                                    if (propertyNamingStrategy2 != null && !bool.booleanValue()) {
                                                        propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                                    }
                                                    String str3 = propertyNameByCompatibleFieldName;
                                                    cls2 = JSONField.class;
                                                    i = 3;
                                                    Field field2 = fieldFromCache3;
                                                    method3 = method;
                                                    linkedHashMap.put(str3, new FieldInfo(str3, method3, field2, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                                }
                                                koltinConstructorParameters = strArr2;
                                                sArr = sArr3;
                                                parameterAnnotations = annotationArr2;
                                            } else {
                                                jSONField3 = null;
                                            }
                                            bool = bool2;
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str4 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i = 3;
                                            Field field3 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str4, new FieldInfo(str4, method3, field3, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            method = method3;
                                        }
                                        fieldFromCache3 = field;
                                        if (fieldFromCache3 != null) {
                                            jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                            if (jSONField3 != null) {
                                                if (jSONField3.serialize()) {
                                                    iOrdinal = jSONField3.ordinal();
                                                    iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                    iOf2 = Feature.of(jSONField3.parseFeatures());
                                                    if (jSONField3.name().length() != 0) {
                                                        Boolean bool4 = Boolean.TRUE;
                                                        strName = jSONField3.name();
                                                        if (map4 != null) {
                                                        }
                                                        propertyNameByCompatibleFieldName = strName;
                                                        bool = bool4;
                                                    } else {
                                                        bool = bool2;
                                                    }
                                                    if (jSONField3.label().length() != 0) {
                                                        strLabel = jSONField3.label();
                                                    }
                                                }
                                            }
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str5 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i = 3;
                                            Field field4 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str5, new FieldInfo(str5, method3, field4, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            jSONField3 = null;
                                        }
                                        bool = bool2;
                                        if (map4 != null) {
                                        }
                                        if (propertyNamingStrategy2 != null) {
                                            propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                        }
                                        String str6 = propertyNameByCompatibleFieldName;
                                        cls2 = JSONField.class;
                                        i = 3;
                                        Field field5 = fieldFromCache3;
                                        method3 = method;
                                        linkedHashMap.put(str6, new FieldInfo(str6, method3, field5, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                    }
                                } else if (cCharAt2 > 512) {
                                    i7 = 3;
                                    if (compatibleWithJavaBean) {
                                        propertyNameByMethodName = decapitalize(name.substring(i7));
                                    } else {
                                        propertyNameByMethodName = getPropertyNameByMethodName(name);
                                    }
                                    propertyNameByCompatibleFieldName = getPropertyNameByCompatibleFieldName(map5, name, propertyNameByMethodName, i7);
                                    fieldFromCache2 = null;
                                    if (!isJSONTypeIgnore(cls3, propertyNameByCompatibleFieldName)) {
                                        if (fieldFromCache2 == null) {
                                            fieldFromCache2 = ParserConfig.getFieldFromCache(propertyNameByCompatibleFieldName, map5);
                                        }
                                        Field field6 = fieldFromCache2;
                                        if (fieldFromCache2 == null) {
                                            method = method3;
                                            if (propertyNameByCompatibleFieldName.length() <= 1) {
                                            }
                                            if (fieldFromCache3 != null) {
                                                jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                                if (jSONField3 != null) {
                                                    if (jSONField3.serialize()) {
                                                        iOrdinal = jSONField3.ordinal();
                                                        iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                        iOf2 = Feature.of(jSONField3.parseFeatures());
                                                        if (jSONField3.name().length() != 0) {
                                                            Boolean bool5 = Boolean.TRUE;
                                                            strName = jSONField3.name();
                                                            if (map4 != null) {
                                                            }
                                                            propertyNameByCompatibleFieldName = strName;
                                                            bool = bool5;
                                                        } else {
                                                            bool = bool2;
                                                        }
                                                        if (jSONField3.label().length() != 0) {
                                                            strLabel = jSONField3.label();
                                                        }
                                                    }
                                                }
                                                if (map4 != null) {
                                                }
                                                if (propertyNamingStrategy2 != null) {
                                                    propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                                }
                                                String str7 = propertyNameByCompatibleFieldName;
                                                cls2 = JSONField.class;
                                                i = 3;
                                                Field field7 = fieldFromCache3;
                                                method3 = method;
                                                linkedHashMap.put(str7, new FieldInfo(str7, method3, field7, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                            } else {
                                                jSONField3 = null;
                                            }
                                            bool = bool2;
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str8 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i = 3;
                                            Field field8 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str8, new FieldInfo(str8, method3, field8, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            method = method3;
                                        }
                                        fieldFromCache3 = field6;
                                        if (fieldFromCache3 != null) {
                                            jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                            if (jSONField3 != null) {
                                                if (jSONField3.serialize()) {
                                                    iOrdinal = jSONField3.ordinal();
                                                    iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                    iOf2 = Feature.of(jSONField3.parseFeatures());
                                                    if (jSONField3.name().length() != 0) {
                                                        Boolean bool6 = Boolean.TRUE;
                                                        strName = jSONField3.name();
                                                        if (map4 != null) {
                                                        }
                                                        propertyNameByCompatibleFieldName = strName;
                                                        bool = bool6;
                                                    } else {
                                                        bool = bool2;
                                                    }
                                                    if (jSONField3.label().length() != 0) {
                                                        strLabel = jSONField3.label();
                                                    }
                                                }
                                            }
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str9 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i = 3;
                                            Field field9 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str9, new FieldInfo(str9, method3, field9, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            jSONField3 = null;
                                        }
                                        bool = bool2;
                                        if (map4 != null) {
                                        }
                                        if (propertyNamingStrategy2 != null) {
                                            propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                        }
                                        String str10 = propertyNameByCompatibleFieldName;
                                        cls2 = JSONField.class;
                                        i = 3;
                                        Field field10 = fieldFromCache3;
                                        method3 = method;
                                        linkedHashMap.put(str10, new FieldInfo(str10, method3, field10, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                    }
                                } else {
                                    if (cCharAt2 == '_') {
                                        propertyNameByCompatibleFieldName = name.substring(3);
                                        fieldFromCache2 = map5.get(propertyNameByCompatibleFieldName);
                                        if (fieldFromCache2 == null) {
                                            String strSubstring2 = name.substring(4);
                                            Field fieldFromCache5 = ParserConfig.getFieldFromCache(strSubstring2, map5);
                                            if (fieldFromCache5 != null) {
                                                propertyNameByCompatibleFieldName = strSubstring2;
                                            }
                                            fieldFromCache2 = fieldFromCache5;
                                        }
                                    } else if (cCharAt2 == 'f') {
                                        fieldFromCache2 = null;
                                        propertyNameByCompatibleFieldName = name.substring(3);
                                    } else if (name.length() < 5 || !Character.isUpperCase(name.charAt(4))) {
                                        propertyNameByCompatibleFieldName = name.substring(3);
                                        Field fieldFromCache6 = ParserConfig.getFieldFromCache(propertyNameByCompatibleFieldName, map5);
                                        if (fieldFromCache6 != null) {
                                            fieldFromCache2 = fieldFromCache6;
                                        }
                                        koltinConstructorParameters = strArr2;
                                        sArr = sArr3;
                                        parameterAnnotations = annotationArr2;
                                    } else {
                                        propertyNameByCompatibleFieldName = decapitalize(name.substring(3));
                                        fieldFromCache2 = null;
                                    }
                                    if (!isJSONTypeIgnore(cls3, propertyNameByCompatibleFieldName)) {
                                        if (fieldFromCache2 == null) {
                                            fieldFromCache2 = ParserConfig.getFieldFromCache(propertyNameByCompatibleFieldName, map5);
                                        }
                                        Field field11 = fieldFromCache2;
                                        if (fieldFromCache2 == null) {
                                            method = method3;
                                            if (propertyNameByCompatibleFieldName.length() <= 1) {
                                            }
                                            if (fieldFromCache3 != null) {
                                                jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                                if (jSONField3 != null) {
                                                    if (jSONField3.serialize()) {
                                                        iOrdinal = jSONField3.ordinal();
                                                        iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                        iOf2 = Feature.of(jSONField3.parseFeatures());
                                                        if (jSONField3.name().length() != 0) {
                                                            Boolean bool7 = Boolean.TRUE;
                                                            strName = jSONField3.name();
                                                            if (map4 != null) {
                                                            }
                                                            propertyNameByCompatibleFieldName = strName;
                                                            bool = bool7;
                                                        } else {
                                                            bool = bool2;
                                                        }
                                                        if (jSONField3.label().length() != 0) {
                                                            strLabel = jSONField3.label();
                                                        }
                                                    }
                                                }
                                                if (map4 != null) {
                                                }
                                                if (propertyNamingStrategy2 != null) {
                                                    propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                                }
                                                String str11 = propertyNameByCompatibleFieldName;
                                                cls2 = JSONField.class;
                                                i = 3;
                                                Field field12 = fieldFromCache3;
                                                method3 = method;
                                                linkedHashMap.put(str11, new FieldInfo(str11, method3, field12, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                            } else {
                                                jSONField3 = null;
                                            }
                                            bool = bool2;
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str12 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i = 3;
                                            Field field13 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str12, new FieldInfo(str12, method3, field13, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            method = method3;
                                        }
                                        fieldFromCache3 = field11;
                                        if (fieldFromCache3 != null) {
                                            jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                            if (jSONField3 != null) {
                                                if (jSONField3.serialize()) {
                                                    iOrdinal = jSONField3.ordinal();
                                                    iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                    iOf2 = Feature.of(jSONField3.parseFeatures());
                                                    if (jSONField3.name().length() != 0) {
                                                        Boolean bool8 = Boolean.TRUE;
                                                        strName = jSONField3.name();
                                                        if (map4 != null) {
                                                        }
                                                        propertyNameByCompatibleFieldName = strName;
                                                        bool = bool8;
                                                    } else {
                                                        bool = bool2;
                                                    }
                                                    if (jSONField3.label().length() != 0) {
                                                        strLabel = jSONField3.label();
                                                    }
                                                }
                                            }
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str13 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i = 3;
                                            Field field14 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str13, new FieldInfo(str13, method3, field14, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            jSONField3 = null;
                                        }
                                        bool = bool2;
                                        if (map4 != null) {
                                        }
                                        if (propertyNamingStrategy2 != null) {
                                            propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                        }
                                        String str14 = propertyNameByCompatibleFieldName;
                                        cls2 = JSONField.class;
                                        i = 3;
                                        Field field15 = fieldFromCache3;
                                        method3 = method;
                                        linkedHashMap.put(str14, new FieldInfo(str14, method3, field15, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                    }
                                }
                            }
                            Map<String, Field> map8 = map5;
                            map4 = map4;
                            map3 = map8;
                            koltinConstructorParameters = strArr2;
                            sArr = sArr3;
                            parameterAnnotations = annotationArr2;
                        } else {
                            cls2 = r2;
                            i = 3;
                        }
                        if (name.startsWith("is") && name.length() >= i && (r3 == Boolean.TYPE || returnType == Boolean.class)) {
                            char cCharAt3 = name.charAt(2);
                            if (Character.isUpperCase(cCharAt3)) {
                                map3 = map2;
                                strSubstring = getPropertyNameByCompatibleFieldName(map3, name, compatibleWithJavaBean ? decapitalize(name.substring(2)) : Character.toLowerCase(name.charAt(2)) + name.substring(i), 2);
                            } else {
                                map3 = map2;
                                if (cCharAt3 == '_') {
                                    String strSubstring3 = name.substring(i);
                                    fieldFromCache = map3.get(strSubstring3);
                                    if (fieldFromCache != null || (fieldFromCache = ParserConfig.getFieldFromCache((strSubstring = name.substring(2)), map3)) == null) {
                                        strSubstring = strSubstring3;
                                    }
                                } else {
                                    if (cCharAt3 == 'f') {
                                        strSubstring = name.substring(2);
                                    } else {
                                        strSubstring = name.substring(2);
                                        fieldFromCache = ParserConfig.getFieldFromCache(strSubstring, map3);
                                        if (fieldFromCache == null) {
                                        }
                                        koltinConstructorParameters = strArr2;
                                        sArr = sArr3;
                                        parameterAnnotations = annotationArr2;
                                    }
                                    map4 = map;
                                }
                                if (isJSONTypeIgnore(cls3, strSubstring)) {
                                    map4 = map;
                                } else {
                                    if (fieldFromCache == null) {
                                        fieldFromCache = ParserConfig.getFieldFromCache(strSubstring, map3);
                                    }
                                    if (fieldFromCache == null) {
                                        fieldFromCache = ParserConfig.getFieldFromCache(name, map3);
                                    }
                                    if (fieldFromCache != null) {
                                        jSONField2 = (JSONField) getAnnotation(fieldFromCache, cls2);
                                        if (jSONField2 != null) {
                                            map4 = map;
                                        } else if (jSONField2.serialize()) {
                                            iOrdinal = jSONField2.ordinal();
                                            iOf = SerializerFeature.of(jSONField2.serialzeFeatures());
                                            iOf2 = Feature.of(jSONField2.parseFeatures());
                                            if (jSONField2.name().length() != 0) {
                                                strSubstring = jSONField2.name();
                                                if (map != null) {
                                                    map4 = map;
                                                    strSubstring = map4.get(strSubstring);
                                                    if (strSubstring == null) {
                                                    }
                                                } else {
                                                    map4 = map;
                                                }
                                                if (jSONField2.label().length() != 0) {
                                                    strLabel = jSONField2.label();
                                                }
                                            } else {
                                                map4 = map;
                                                if (jSONField2.label().length() != 0) {
                                                    strLabel = jSONField2.label();
                                                }
                                            }
                                        } else {
                                            map4 = map;
                                        }
                                        jSONField = jSONField2;
                                    } else {
                                        map4 = map;
                                        jSONField = null;
                                    }
                                    if (map4 != null || (strSubstring = map4.get(strSubstring)) != null) {
                                        propertyNamingStrategy2 = propertyNamingStrategy;
                                        if (propertyNamingStrategy != null) {
                                            strSubstring = propertyNamingStrategy2.translate(strSubstring);
                                        }
                                        str = strSubstring;
                                        if (!linkedHashMap.containsKey(str)) {
                                            linkedHashMap.put(str, new FieldInfo(str, method3, fieldFromCache, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField, strLabel));
                                        }
                                    }
                                }
                                koltinConstructorParameters = strArr2;
                                sArr = sArr3;
                                parameterAnnotations = annotationArr2;
                            }
                            fieldFromCache = null;
                            if (isJSONTypeIgnore(cls3, strSubstring)) {
                                if (fieldFromCache == null) {
                                    fieldFromCache = ParserConfig.getFieldFromCache(strSubstring, map3);
                                }
                                if (fieldFromCache == null) {
                                    fieldFromCache = ParserConfig.getFieldFromCache(name, map3);
                                }
                                if (fieldFromCache != null) {
                                    jSONField2 = (JSONField) getAnnotation(fieldFromCache, cls2);
                                    if (jSONField2 != null) {
                                        map4 = map;
                                    } else if (jSONField2.serialize()) {
                                        map4 = map;
                                    } else {
                                        iOrdinal = jSONField2.ordinal();
                                        iOf = SerializerFeature.of(jSONField2.serialzeFeatures());
                                        iOf2 = Feature.of(jSONField2.parseFeatures());
                                        if (jSONField2.name().length() != 0) {
                                            strSubstring = jSONField2.name();
                                            if (map != null) {
                                                map4 = map;
                                                strSubstring = map4.get(strSubstring);
                                                if (strSubstring == null) {
                                                }
                                            } else {
                                                map4 = map;
                                            }
                                            if (jSONField2.label().length() != 0) {
                                                strLabel = jSONField2.label();
                                            }
                                        } else {
                                            map4 = map;
                                            if (jSONField2.label().length() != 0) {
                                                strLabel = jSONField2.label();
                                            }
                                        }
                                    }
                                    jSONField = jSONField2;
                                } else {
                                    map4 = map;
                                    jSONField = null;
                                }
                                if (map4 != null) {
                                }
                                propertyNamingStrategy2 = propertyNamingStrategy;
                                if (propertyNamingStrategy != null) {
                                    strSubstring = propertyNamingStrategy2.translate(strSubstring);
                                }
                                str = strSubstring;
                                if (!linkedHashMap.containsKey(str)) {
                                    linkedHashMap.put(str, new FieldInfo(str, method3, fieldFromCache, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField, strLabel));
                                }
                            } else {
                                map4 = map;
                            }
                            koltinConstructorParameters = strArr2;
                            sArr = sArr3;
                            parameterAnnotations = annotationArr2;
                        } else {
                            map4 = map;
                            map3 = map2;
                        }
                        propertyNamingStrategy2 = propertyNamingStrategy;
                        koltinConstructorParameters = strArr2;
                        sArr = sArr3;
                        parameterAnnotations = annotationArr2;
                    }
                }
            }
            declaredConstructors = declaredConstructors;
            i3++;
            Map<String, String> map9 = map4;
            map5 = map3;
            map4 = map9;
            methods = methodArr2;
            length = length;
        }
        computeFields(cls3, map4, propertyNamingStrategy2, linkedHashMap, cls3.getFields());
        return getFieldInfos(cls3, z, linkedHashMap);
    }

    public static String decapitalize(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    public static long fnv1a_64(String str) {
        long jCharAt = FNV1A_64_MAGIC_HASHCODE;
        for (int i = 0; i < str.length(); i++) {
            jCharAt = (jCharAt ^ ((long) str.charAt(i))) * FNV1A_64_MAGIC_PRIME;
        }
        return jCharAt;
    }

    public static long fnv1a_64_extract(String str) {
        long j = FNV1A_64_MAGIC_HASHCODE;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '_' && cCharAt != '-' && cCharAt != ' ') {
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    cCharAt = (char) (cCharAt + ' ');
                }
                j = (j ^ ((long) cCharAt)) * FNV1A_64_MAGIC_PRIME;
            }
        }
        return j;
    }

    public static long fnv1a_64_lower(String str) {
        long j = FNV1A_64_MAGIC_HASHCODE;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = (char) (cCharAt + ' ');
            }
            j = (j ^ ((long) cCharAt)) * FNV1A_64_MAGIC_PRIME;
        }
        return j;
    }

    public static <A extends Annotation> A getAnnotation(Class<?> cls, Class<A> cls2) {
        A a = (A) cls.getAnnotation(cls2);
        Type mixInAnnotations = JSON.getMixInAnnotations(cls);
        Class cls3 = mixInAnnotations instanceof Class ? (Class) mixInAnnotations : null;
        if (cls3 != null) {
            A a2 = (A) cls3.getAnnotation(cls2);
            Annotation[] annotations = cls3.getAnnotations();
            if (a2 == null && annotations.length > 0) {
                for (Annotation annotation : annotations) {
                    a2 = (A) annotation.annotationType().getAnnotation(cls2);
                    if (a2 != null) {
                        break;
                    }
                }
            }
            if (a2 != null) {
                return a2;
            }
        }
        Annotation[] annotations2 = cls.getAnnotations();
        if (a == null && annotations2.length > 0) {
            for (Annotation annotation2 : annotations2) {
                a = (A) annotation2.annotationType().getAnnotation(cls2);
                if (a != null) {
                    return a;
                }
            }
        }
        return a;
    }

    public static Class<?> getClass(Type type) {
        return c55.j(type);
    }

    private static List<FieldInfo> getFieldInfos(Class<?> cls, boolean z, Map<String, FieldInfo> map) {
        ArrayList arrayList = new ArrayList();
        JSONType jSONType = (JSONType) getAnnotation(cls, JSONType.class);
        String[] strArrOrders = jSONType != null ? jSONType.orders() : null;
        if (strArrOrders == null || strArrOrders.length <= 0) {
            arrayList.addAll(map.values());
            if (z) {
                Collections.sort(arrayList);
            }
            return arrayList;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (FieldInfo fieldInfo : map.values()) {
            linkedHashMap.put(fieldInfo.name, fieldInfo);
        }
        for (String str : strArrOrders) {
            FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
            if (fieldInfo2 != null) {
                arrayList.add(fieldInfo2);
                linkedHashMap.remove(str);
            }
        }
        arrayList.addAll(linkedHashMap.values());
        return arrayList;
    }

    public static Type getGenericParamType(Type type) {
        return (!(type instanceof ParameterizedType) && (type instanceof Class)) ? getGenericParamType(((Class) type).getGenericSuperclass()) : type;
    }

    public static String[] getKoltinConstructorParameters(Class cls) {
        if (kotlin_kclass_constructor == null && !kotlin_class_klass_error) {
            try {
                kotlin_kclass_constructor = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getConstructor(Class.class);
            } catch (Throwable unused) {
                kotlin_class_klass_error = true;
            }
        }
        if (kotlin_kclass_constructor == null) {
            return null;
        }
        if (kotlin_kclass_getConstructors == null && !kotlin_class_klass_error) {
            try {
                kotlin_kclass_getConstructors = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getMethod("getConstructors", null);
            } catch (Throwable unused2) {
                kotlin_class_klass_error = true;
            }
        }
        if (kotlin_kfunction_getParameters == null && !kotlin_class_klass_error) {
            try {
                kotlin_kfunction_getParameters = xh2.class.getMethod("getParameters", null);
            } catch (Throwable unused3) {
                kotlin_class_klass_error = true;
            }
        }
        if (kotlin_kparameter_getName == null && !kotlin_class_klass_error) {
            try {
                kotlin_kparameter_getName = bi2.class.getMethod("getName", null);
            } catch (Throwable unused4) {
                kotlin_class_klass_error = true;
            }
        }
        if (kotlin_error) {
            return null;
        }
        try {
            Iterator it = ((Iterable) kotlin_kclass_getConstructors.invoke(kotlin_kclass_constructor.newInstance(cls), null)).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) kotlin_kfunction_getParameters.invoke(next, null);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            if (obj == null) {
                return null;
            }
            List list2 = (List) kotlin_kfunction_getParameters.invoke(obj, null);
            String[] strArr = new String[list2.size()];
            for (int i = 0; i < list2.size(); i++) {
                strArr[i] = (String) kotlin_kparameter_getName.invoke(list2.get(i), null);
            }
            return strArr;
        } catch (Throwable th) {
            th.printStackTrace();
            kotlin_error = true;
            return null;
        }
    }

    public static Constructor getKotlinConstructor(Constructor[] constructorArr, String[] strArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            Class<?>[] parameterTypes = constructor2.getParameterTypes();
            if ((strArr == null || parameterTypes.length == strArr.length) && ((parameterTypes.length <= 0 || !parameterTypes[parameterTypes.length - 1].getName().equals("ts0")) && (constructor == null || constructor.getParameterTypes().length < parameterTypes.length))) {
                constructor = constructor2;
            }
        }
        return constructor;
    }

    public static Annotation[][] getParameterAnnotations(Constructor constructor) {
        Annotation[][] parameterAnnotations;
        Constructor declaredConstructor;
        Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
        Type mixInAnnotations = JSON.getMixInAnnotations(constructor.getDeclaringClass());
        Constructor constructor2 = null;
        Class cls = mixInAnnotations instanceof Class ? (Class) mixInAnnotations : null;
        if (cls != null) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            ArrayList arrayList = new ArrayList(2);
            for (Class<?> enclosingClass = cls.getEnclosingClass(); enclosingClass != null; enclosingClass = enclosingClass.getEnclosingClass()) {
                arrayList.add(enclosingClass);
            }
            int size = arrayList.size();
            for (Class superclass = cls; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                try {
                    if (size != 0) {
                        Class<?>[] clsArr = new Class[parameterTypes.length + size];
                        System.arraycopy(parameterTypes, 0, clsArr, size, parameterTypes.length);
                        for (int i = size; i > 0; i--) {
                            int i2 = i - 1;
                            clsArr[i2] = (Class) arrayList.get(i2);
                        }
                        declaredConstructor = cls.getDeclaredConstructor(clsArr);
                    } else {
                        declaredConstructor = cls.getDeclaredConstructor(parameterTypes);
                    }
                    constructor2 = declaredConstructor;
                    break;
                } catch (NoSuchMethodException unused) {
                    size--;
                }
            }
            if (constructor2 != null && (parameterAnnotations = constructor2.getParameterAnnotations()) != null) {
                return parameterAnnotations;
            }
        }
        return parameterAnnotations2;
    }

    private static String getPropertyNameByCompatibleFieldName(Map<String, Field> map, String str, String str2, int i) {
        if (compatibleWithFieldName && !map.containsKey(str2)) {
            String strSubstring = str.substring(i);
            if (map.containsKey(strSubstring)) {
                return strSubstring;
            }
        }
        return str2;
    }

    public static String getPropertyNameByMethodName(String str) {
        return Character.toLowerCase(str.charAt(3)) + str.substring(4);
    }

    public static JSONField getSuperMethodAnnotation(Class<?> cls, Method method) {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length > 0) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            for (Class<?> cls2 : interfaces) {
                for (Method method2 : cls2.getMethods()) {
                    Class<?>[] parameterTypes2 = method2.getParameterTypes();
                    if (parameterTypes2.length == parameterTypes.length && method2.getName().equals(method.getName())) {
                        int i = 0;
                        while (true) {
                            if (i >= parameterTypes.length) {
                                JSONField jSONField = (JSONField) getAnnotation(method2, JSONField.class);
                                if (jSONField == null) {
                                    break;
                                }
                                return jSONField;
                            }
                            if (!parameterTypes2[i].equals(parameterTypes[i])) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && Modifier.isAbstract(superclass.getModifiers())) {
            Class<?>[] parameterTypes3 = method.getParameterTypes();
            for (Method method3 : superclass.getMethods()) {
                Class<?>[] parameterTypes4 = method3.getParameterTypes();
                if (parameterTypes4.length == parameterTypes3.length && method3.getName().equals(method.getName())) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= parameterTypes3.length) {
                            JSONField jSONField2 = (JSONField) getAnnotation(method3, JSONField.class);
                            if (jSONField2 == null) {
                                break;
                            }
                            return jSONField2;
                        }
                        if (!parameterTypes4[i2].equals(parameterTypes3[i2])) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return null;
    }

    public static int intValue(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.intValueExact() : bigDecimal.intValue();
    }

    public static boolean isGenericParamType(Type type) {
        Type genericSuperclass;
        if (type instanceof ParameterizedType) {
            return true;
        }
        return (type instanceof Class) && (genericSuperclass = ((Class) type).getGenericSuperclass()) != Object.class && isGenericParamType(genericSuperclass);
    }

    private static boolean isJSONTypeIgnore(Class<?> cls, String str) {
        JSONType jSONType = (JSONType) getAnnotation(cls, JSONType.class);
        if (jSONType != null) {
            String[] strArrIncludes = jSONType.includes();
            if (strArrIncludes.length > 0) {
                for (String str2 : strArrIncludes) {
                    if (str.equals(str2)) {
                        return false;
                    }
                }
                return true;
            }
            for (String str3 : jSONType.ignores()) {
                if (str.equals(str3)) {
                    return true;
                }
            }
        }
        if (cls.getSuperclass() == Object.class || cls.getSuperclass() == null) {
            return false;
        }
        return isJSONTypeIgnore(cls.getSuperclass(), str);
    }

    public static boolean isKotlin(Class cls) {
        if (kotlin_metadata == null && !kotlin_metadata_error) {
            try {
                kotlin_metadata = xx2.class;
            } catch (Throwable unused) {
                kotlin_metadata_error = true;
            }
        }
        return kotlin_metadata != null && cls.isAnnotationPresent(kotlin_metadata);
    }

    public static boolean isKotlinIgnore(Class cls, String str) {
        if (kotlinIgnores == null && !kotlinIgnores_error) {
            try {
                HashMap map = new HashMap();
                y90$a y90_a = y90.e;
                map.put(y90.class, new String[]{"getEndInclusive", "isEmpty"});
                ba2$a ba2_a = ba2.e;
                map.put(ba2.class, new String[]{"getEndInclusive", "isEmpty"});
                fp2$a fp2_a = fp2.e;
                map.put(fp2.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(oc0.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(nc0.class, new String[]{"getEndInclusive", "isEmpty"});
                kotlinIgnores = map;
            } catch (Throwable unused) {
                kotlinIgnores_error = true;
            }
        }
        if (kotlinIgnores == null) {
            return false;
        }
        String[] strArr = kotlinIgnores.get(cls);
        return strArr != null && Arrays.binarySearch(strArr, str) >= 0;
    }

    public static boolean isProxy(Class<?> cls) {
        return c55.w(cls);
    }

    public static boolean isTransient(Method method) {
        if (method == null) {
            return false;
        }
        if (!transientClassInited) {
            try {
                transientClass = Class.forName("java.beans.Transient");
            } catch (Exception unused) {
            } finally {
                transientClassInited = true;
            }
        }
        Class<? extends Annotation> cls = transientClass;
        return (cls == null || getAnnotation(method, cls) == null) ? false : true;
    }

    public static long longExtractValue(Number number) {
        if (number == null) {
            return 0L;
        }
        return number instanceof BigDecimal ? ((BigDecimal) number).longValueExact() : number.longValue();
    }

    public static long longValue(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0L;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.longValueExact() : bigDecimal.longValue();
    }

    public static void setAccessible(AccessibleObject accessibleObject) {
        if (setAccessibleEnable && !accessibleObject.isAccessible()) {
            try {
                accessibleObject.setAccessible(true);
            } catch (Throwable unused) {
                setAccessibleEnable = false;
            }
        }
    }

    public static short shortValue(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (short) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.shortValueExact() : bigDecimal.shortValue();
    }

    public static Date castToDate(Object obj) {
        return c55.S(obj);
    }

    public static Constructor getKotlinConstructor(Constructor[] constructorArr) {
        return getKotlinConstructor(constructorArr, null);
    }

    public static <A extends Annotation> A getAnnotation(Field field, Class<A> cls) {
        A a;
        A a2 = (A) field.getAnnotation(cls);
        Type mixInAnnotations = JSON.getMixInAnnotations(field.getDeclaringClass());
        Field declaredField = null;
        Class superclass = mixInAnnotations instanceof Class ? (Class) mixInAnnotations : null;
        if (superclass != null) {
            String name = field.getName();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredField = superclass.getDeclaredField(name);
                    break;
                } catch (NoSuchFieldException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredField != null && (a = (A) declaredField.getAnnotation(cls)) != null) {
                return a;
            }
        }
        return a2;
    }

    public static <A extends Annotation> A getAnnotation(Method method, Class<A> cls) {
        A a;
        A a2 = (A) method.getAnnotation(cls);
        Type mixInAnnotations = JSON.getMixInAnnotations(method.getDeclaringClass());
        Method declaredMethod = null;
        Class superclass = mixInAnnotations instanceof Class ? (Class) mixInAnnotations : null;
        if (superclass != null) {
            String name = method.getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredMethod = superclass.getDeclaredMethod(name, parameterTypes);
                    break;
                } catch (NoSuchMethodException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredMethod != null && (a = (A) declaredMethod.getAnnotation(cls)) != null) {
                return a;
            }
        }
        return a2;
    }

    public static List<FieldInfo> computeGetters(Class<?> cls, Map<String, String> map, boolean z) {
        JSONType jSONType = (JSONType) getAnnotation(cls, JSONType.class);
        HashMap map2 = new HashMap();
        ParserConfig.parserAllFieldToCache(cls, map2);
        return computeGetters(cls, jSONType, map, map2, z, PropertyNamingStrategy.CamelCase);
    }

    public static List<FieldInfo> computeGetters(Class<?> cls, Map<String, String> map) {
        return computeGetters(cls, map, true);
    }

    public static <T> T castToJavaBean(Object obj, Class<T> cls) {
        return (T) c55.a(obj, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Object obj, Type type, ParserConfig parserConfig) {
        if (obj == 0) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
        }
        if (type instanceof Class) {
            return (T) cast(obj, (Class) type, parserConfig);
        }
        if (type instanceof ParameterizedType) {
            return (T) cast(obj, (ParameterizedType) type, parserConfig);
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        fe2.a("can not cast to : ", type);
        return null;
    }

    public static <T> T cast(Object obj, Class<T> cls, ParserConfig parserConfig) {
        return (T) c55.b(obj, cls, parserConfig.getProvider());
    }
}
