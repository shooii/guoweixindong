package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hc3 implements w63 {
    public static Function j;
    public static final Class k = Collections.singletonMap(1, 1).getClass();
    public static final Class l;
    public static final Class m;
    public static final Class n;
    public static final Class o;
    public static final Class p;
    public static final Class q;
    public static final hc3 r;
    public static final hc3 s;
    public final Type b;
    public final Class c;
    public final long d;
    public final Class e;
    public final long f;
    public final Function g;
    public Object h;
    public volatile boolean i;

    static {
        Map map = Collections.EMPTY_MAP;
        l = map.getClass();
        m = Collections.emptySortedMap().getClass();
        n = Collections.emptyNavigableMap().getClass();
        o = Collections.unmodifiableMap(map).getClass();
        p = Collections.unmodifiableSortedMap(Collections.emptySortedMap()).getClass();
        q = Collections.unmodifiableNavigableMap(Collections.emptyNavigableMap()).getClass();
        r = new hc3(null, HashMap.class, HashMap.class, 0L, null);
        s = new hc3(null, ie2.class, ie2.class, 0L, null);
    }

    public hc3(Type type, Class cls, Class cls2, long j2, Function function) {
        this.b = type;
        this.c = cls;
        this.d = wq1.a(c55.o(cls));
        this.e = cls2;
        this.f = j2;
        this.g = function;
    }

    public static /* synthetic */ Object a(hc3 hc3Var) {
        hc3Var.getClass();
        try {
            return md2.a.allocateInstance(hc3Var.e);
        } catch (InstantiationException unused) {
            le2.a("create map error : ", hc3Var.e);
            return null;
        }
    }

    public static /* synthetic */ Map b(Map map) {
        Map$Entry map$Entry = (Map$Entry) map.entrySet().iterator().next();
        return Collections.singletonMap(map$Entry.getKey(), map$Entry.getValue());
    }

    public static Function c(Class cls) {
        Function function = j;
        if (function != null) {
            return function;
        }
        hc3$a hc3_a = new hc3$a(cls);
        j = hc3_a;
        return hc3_a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0153  */
    /* JADX WARN: Code duplicated, block: B:102:0x0159  */
    /* JADX WARN: Code duplicated, block: B:104:0x015d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0163  */
    /* JADX WARN: Code duplicated, block: B:107:0x0167  */
    /* JADX WARN: Code duplicated, block: B:108:0x016d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0180 A[Catch: IllegalAccessException | NoSuchFieldException -> 0x0184, TryCatch #0 {IllegalAccessException | NoSuchFieldException -> 0x0184, blocks: (B:110:0x0174, B:112:0x0180, B:115:0x0186), top: B:127:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:127:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:82:0x010e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0116  */
    /* JADX WARN: Code duplicated, block: B:86:0x011e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0126  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0134  */
    /* JADX WARN: Code duplicated, block: B:94:0x0138  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:0x0146  */
    /* JADX WARN: Code duplicated, block: B:99:0x014f  */
    public static w63 d(Type type, Class cls, long j2) {
        Type genericSuperclass;
        Class superclass;
        Class cls2;
        Function fc3Var;
        String name;
        Function functionF;
        Function functionC;
        Class cls3;
        Field field;
        Type[] actualTypeArguments;
        Type type2;
        Type type3;
        if ("".equals(cls.getSimpleName())) {
            superclass = cls.getSuperclass();
            genericSuperclass = type == null ? cls.getGenericSuperclass() : type;
        } else {
            genericSuperclass = type;
            superclass = cls;
        }
        if (cls == Map.class || cls == AbstractMap.class || cls == k) {
            cls2 = HashMap.class;
        } else {
            if (cls != o) {
                cls2 = TreeMap.class;
                if (cls != SortedMap.class && cls != p && cls != q) {
                    if (cls == ConcurrentMap.class) {
                        superclass = ConcurrentHashMap.class;
                    } else if (cls == ConcurrentNavigableMap.class) {
                        superclass = ConcurrentSkipListMap.class;
                    } else {
                        String typeName = cls.getTypeName();
                        typeName.getClass();
                        if (typeName.equals("java.util.Collections$SynchronizedSortedMap")) {
                            fc3Var = new bc3();
                        } else {
                            if (typeName.equals("com.google.common.collect.SingletonImmutableBiMap")) {
                                fc3Var = bz1.f();
                            } else if (typeName.equals("java.util.Collections$SynchronizedMap")) {
                                fc3Var = new zb3();
                            } else if (typeName.equals("java.util.Collections$SynchronizedNavigableMap")) {
                                fc3Var = new ac3();
                            } else if (typeName.equals("com.google.common.collect.r") || typeName.equals("com.google.common.collect.j0")) {
                                fc3Var = bz1.d();
                            }
                            cls2 = HashMap.class;
                        }
                    }
                    cls2 = superclass;
                }
                if (genericSuperclass instanceof ParameterizedType) {
                    actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                    if (actualTypeArguments.length == 2 && !"org.springframework.util.LinkedMultiValueMap".equals(cls2.getName())) {
                        type2 = actualTypeArguments[0];
                        type3 = actualTypeArguments[1];
                        if (type2 != String.class && type3 == String.class && fc3Var == null) {
                            return new jc3(cls, cls2, j2);
                        }
                        return new kc3(cls, cls2, type2, type3, 0L, fc3Var);
                    }
                }
                if (genericSuperclass == null && j2 == 0) {
                    if (cls != HashMap.class && cls2 == HashMap.class) {
                        return r;
                    }
                    if (cls == ie2.class && cls2 == ie2.class) {
                        return s;
                    }
                }
                name = cls2.getName();
                if (!name.equals("com.google.common.collect.SingletonImmutableBiMap")) {
                    functionF = bz1.f();
                } else if (!name.equals("com.alibaba.fastjson.JSONObject")) {
                    functionF = c(cls2);
                } else {
                    if (!name.equals("java.util.Collections$EmptyMap")) {
                        return new hc3(cls2, j2, Collections.EMPTY_MAP);
                    }
                    if (!name.equals("com.google.common.collect.ArrayListMultimap")) {
                        if (!name.equals("u71")) {
                            try {
                                field = cls2.getField("INSTANCE");
                                if (!field.isAccessible()) {
                                    field.setAccessible(true);
                                }
                                return new hc3(cls2, j2, field.get(null));
                            } catch (IllegalAccessException | NoSuchFieldException e) {
                                throw new IllegalStateException("Failed to get singleton of " + cls2, e);
                            }
                        }
                        if (!name.equals("com.google.common.collect.j0")) {
                            functionF = bz1.d();
                        } else if (cls2 == je2.class) {
                            functionC = c(c55.a);
                            cls3 = LinkedHashMap.class;
                        } else {
                            if (cls == o) {
                                fc3Var = new cc3();
                            } else if (cls == p) {
                                fc3Var = new dc3();
                            } else if (cls == q) {
                                fc3Var = new ec3();
                            } else if (cls == k) {
                                fc3Var = new fc3();
                            }
                            functionC = fc3Var;
                            cls3 = cls2;
                        }
                        return new hc3(genericSuperclass, cls, cls3, j2, functionC);
                    }
                    functionF = bz1.b(cls2);
                }
                functionC = functionF;
                cls3 = HashMap.class;
                return new hc3(genericSuperclass, cls, cls3, j2, functionC);
            }
            cls2 = LinkedHashMap.class;
        }
        fc3Var = null;
        if (genericSuperclass instanceof ParameterizedType) {
            actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            if (actualTypeArguments.length == 2) {
                type2 = actualTypeArguments[0];
                type3 = actualTypeArguments[1];
                if (type2 != String.class) {
                }
                return new kc3(cls, cls2, type2, type3, 0L, fc3Var);
            }
        }
        if (genericSuperclass == null) {
            if (cls != HashMap.class) {
            }
            if (cls == ie2.class) {
                return s;
            }
        }
        name = cls2.getName();
        if (!name.equals("com.google.common.collect.SingletonImmutableBiMap")) {
            functionF = bz1.f();
        } else if (!name.equals("com.alibaba.fastjson.JSONObject")) {
            functionF = c(cls2);
        } else {
            if (!name.equals("java.util.Collections$EmptyMap")) {
                return new hc3(cls2, j2, Collections.EMPTY_MAP);
            }
            if (!name.equals("com.google.common.collect.ArrayListMultimap")) {
                if (!name.equals("u71")) {
                    field = cls2.getField("INSTANCE");
                    if (!field.isAccessible()) {
                        field.setAccessible(true);
                    }
                    return new hc3(cls2, j2, field.get(null));
                }
                if (!name.equals("com.google.common.collect.j0")) {
                    functionF = bz1.d();
                } else if (cls2 == je2.class) {
                    functionC = c(c55.a);
                    cls3 = LinkedHashMap.class;
                } else {
                    if (cls == o) {
                        fc3Var = new cc3();
                    } else if (cls == p) {
                        fc3Var = new dc3();
                    } else if (cls == q) {
                        fc3Var = new ec3();
                    } else if (cls == k) {
                        fc3Var = new fc3();
                    }
                    functionC = fc3Var;
                    cls3 = cls2;
                }
                return new hc3(genericSuperclass, cls, cls3, j2, functionC);
            }
            functionF = bz1.b(cls2);
        }
        functionC = functionF;
        cls3 = HashMap.class;
        return new hc3(genericSuperclass, cls, cls3, j2, functionC);
    }

    @Override // defpackage.w63
    public Object createInstance(long j2) {
        Class cls = this.e;
        if (cls == HashMap.class) {
            return new HashMap();
        }
        if (cls == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        if (cls == ie2.class) {
            return new ie2();
        }
        Object obj = this.h;
        if (obj != null) {
            return obj;
        }
        if (cls == m) {
            return Collections.emptySortedMap();
        }
        if (cls == n) {
            return Collections.emptyNavigableMap();
        }
        String name = cls.getName();
        if (name.equals("java.util.ImmutableCollections$Map1")) {
            return new HashMap();
        }
        if (name.equals("java.util.ImmutableCollections$MapN")) {
            return new LinkedHashMap();
        }
        if (name.equals("com.ali.com.google.common.collect.EmptyImmutableBiMap")) {
            return new gc3(this).get();
        }
        try {
            return this.e.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            le2.a("create map error : ", this.e);
            return null;
        }
    }

    @Override // defpackage.w63
    public Function getBuildFunction() {
        return this.g;
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00dc A[EDGE_INSN: B:103:0x00dc->B:46:0x00dc BREAK  A[LOOP:0: B:44:0x00d4->B:97:0x01b3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x011a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x0129  */
    /* JADX WARN: Code duplicated, block: B:65:0x0135  */
    /* JADX WARN: Code duplicated, block: B:67:0x013b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0146  */
    /* JADX WARN: Code duplicated, block: B:72:0x014a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x016c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0171  */
    /* JADX WARN: Code duplicated, block: B:80:0x0177  */
    /* JADX WARN: Code duplicated, block: B:82:0x017b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0183  */
    /* JADX WARN: Code duplicated, block: B:86:0x018d  */
    /* JADX WARN: Code duplicated, block: B:87:0x018f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x019a  */
    /* JADX WARN: Code duplicated, block: B:90:0x019f  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ac  */
    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j2) {
        ae2 ae2Var;
        Map map;
        Map map2;
        Map ie2Var;
        int i;
        byte bO0;
        Function function;
        Object objW1;
        Object obj2;
        byte bO1;
        Object obj3;
        Object objW2;
        String strD2;
        w63 w63VarT;
        Object objW3;
        String strD3;
        w63 w63VarT2 = xf2Var.T(this.c, this.d, this.f | j2);
        if (w63VarT2 != null && w63VarT2 != this) {
            return w63VarT2.readJSONBObject(xf2Var, type, obj, j2);
        }
        if (xf2Var.Z0()) {
            return null;
        }
        xf2Var.S0((byte) -90);
        Supplier supplierN = xf2Var.b0().n();
        if (this.c != null || supplierN == null) {
            Class cls = this.e;
            if (cls == HashMap.class) {
                ie2Var = new HashMap();
            } else if (cls == LinkedHashMap.class) {
                ie2Var = new LinkedHashMap();
            } else {
                if (cls != ie2.class) {
                    if (cls == l) {
                        ie2Var = Collections.EMPTY_MAP;
                    } else {
                        if (this.i) {
                            ae2Var = null;
                            map = null;
                        } else {
                            try {
                                map = (Map) this.e.newInstance();
                                ae2Var = null;
                            } catch (IllegalAccessException | InstantiationException unused) {
                                this.i = true;
                                ae2Var = new ae2(xf2Var.s0("create map error " + this.e));
                                map = null;
                            }
                        }
                        if (this.i && Map.class.isAssignableFrom(this.e.getSuperclass())) {
                            try {
                                ae2Var = null;
                                map = (Map) this.e.getSuperclass().newInstance();
                            } catch (IllegalAccessException | InstantiationException unused2) {
                                if (ae2Var == null) {
                                    ae2Var = new ae2(xf2Var.s0("create map error " + this.e));
                                }
                            }
                        }
                        if (ae2Var != null) {
                            throw ae2Var;
                        }
                        map2 = map;
                    }
                    i = 0;
                    while (true) {
                        bO0 = xf2Var.o0();
                        if (bO0 == -91) {
                            break;
                        }
                        if (bO0 >= 73) {
                            objW1 = xf2Var.J1();
                        } else {
                            if (xf2Var.S0((byte) -109)) {
                                String strE2 = xf2Var.E2();
                                q44 q44Var = new q44(i);
                                xf2Var.e(map2, q44Var, oe2.j(strE2));
                                obj2 = q44Var;
                            } else {
                                objW1 = xf2Var.w1();
                            }
                            if (xf2Var.E0()) {
                                strD3 = xf2Var.D2();
                                if ("..".equals(strD3)) {
                                    map2.put(obj2, map2);
                                } else {
                                    xf2Var.e(map2, obj2, oe2.j(strD3));
                                    map2.put(obj2, null);
                                }
                            } else {
                                bO1 = xf2Var.o0();
                                if (bO1 < 73 && bO1 <= 125) {
                                    objW2 = xf2Var.E2();
                                    obj3 = obj2;
                                } else if (bO1 == -110) {
                                    w63VarT = xf2Var.T(Object.class, 0L, this.f | j2);
                                    if (w63VarT != null) {
                                        Object obj4 = obj2;
                                        objW3 = w63VarT.readJSONBObject(xf2Var, null, obj4, j2);
                                        obj3 = obj4;
                                    } else {
                                        obj3 = obj2;
                                        objW3 = xf2Var.w1();
                                    }
                                    objW2 = objW3;
                                } else {
                                    obj3 = obj2;
                                    if (bO1 == -79) {
                                        objW2 = Boolean.TRUE;
                                        xf2Var.N0();
                                    } else if (bO1 == -80) {
                                        objW2 = Boolean.FALSE;
                                        xf2Var.N0();
                                    } else if (bO1 == -109) {
                                        strD2 = xf2Var.D2();
                                        if ("..".equals(strD2)) {
                                            objW2 = map2;
                                        } else {
                                            xf2Var.e(map2, obj3, oe2.j(strD2));
                                            objW2 = null;
                                        }
                                    } else if (bO1 == -90) {
                                        objW2 = xf2Var.y2();
                                    } else if (bO1 >= -108 || bO1 > -92) {
                                        objW2 = xf2Var.w1();
                                    } else {
                                        objW2 = xf2Var.x1();
                                    }
                                }
                                map2.put(obj3, objW2);
                            }
                            i++;
                        }
                        obj2 = objW1;
                        if (xf2Var.E0()) {
                            strD3 = xf2Var.D2();
                            if ("..".equals(strD3)) {
                                map2.put(obj2, map2);
                            } else {
                                xf2Var.e(map2, obj2, oe2.j(strD3));
                                map2.put(obj2, null);
                            }
                        } else {
                            bO1 = xf2Var.o0();
                            if (bO1 < 73) {
                                if (bO1 == -110) {
                                    w63VarT = xf2Var.T(Object.class, 0L, this.f | j2);
                                    if (w63VarT != null) {
                                        Object obj5 = obj2;
                                        objW3 = w63VarT.readJSONBObject(xf2Var, null, obj5, j2);
                                        obj3 = obj5;
                                    } else {
                                        obj3 = obj2;
                                        objW3 = xf2Var.w1();
                                    }
                                    objW2 = objW3;
                                } else {
                                    obj3 = obj2;
                                    if (bO1 == -79) {
                                        objW2 = Boolean.TRUE;
                                        xf2Var.N0();
                                    } else if (bO1 == -80) {
                                        objW2 = Boolean.FALSE;
                                        xf2Var.N0();
                                    } else if (bO1 == -109) {
                                        strD2 = xf2Var.D2();
                                        if ("..".equals(strD2)) {
                                            objW2 = map2;
                                        } else {
                                            xf2Var.e(map2, obj3, oe2.j(strD2));
                                            objW2 = null;
                                        }
                                    } else if (bO1 == -90) {
                                        objW2 = xf2Var.y2();
                                    } else if (bO1 >= -108) {
                                        objW2 = xf2Var.w1();
                                    } else {
                                        objW2 = xf2Var.w1();
                                    }
                                }
                            } else if (bO1 == -110) {
                                w63VarT = xf2Var.T(Object.class, 0L, this.f | j2);
                                if (w63VarT != null) {
                                    Object obj6 = obj2;
                                    objW3 = w63VarT.readJSONBObject(xf2Var, null, obj6, j2);
                                    obj3 = obj6;
                                } else {
                                    obj3 = obj2;
                                    objW3 = xf2Var.w1();
                                }
                                objW2 = objW3;
                            } else {
                                obj3 = obj2;
                                if (bO1 == -79) {
                                    objW2 = Boolean.TRUE;
                                    xf2Var.N0();
                                } else if (bO1 == -80) {
                                    objW2 = Boolean.FALSE;
                                    xf2Var.N0();
                                } else if (bO1 == -109) {
                                    strD2 = xf2Var.D2();
                                    if ("..".equals(strD2)) {
                                        objW2 = map2;
                                    } else {
                                        xf2Var.e(map2, obj3, oe2.j(strD2));
                                        objW2 = null;
                                    }
                                } else if (bO1 == -90) {
                                    objW2 = xf2Var.y2();
                                } else if (bO1 >= -108) {
                                    objW2 = xf2Var.w1();
                                } else {
                                    objW2 = xf2Var.w1();
                                }
                            }
                            map2.put(obj3, objW2);
                        }
                        i++;
                    }
                    xf2Var.N0();
                    function = this.g;
                    if (function != null) {
                        return function.apply(map2);
                    }
                    return map2;
                }
                ie2Var = new ie2();
            }
        } else {
            ie2Var = (Map) supplierN.get();
        }
        map2 = ie2Var;
        i = 0;
        while (true) {
            bO0 = xf2Var.o0();
            if (bO0 == -91) {
                break;
                break;
            }
            if (bO0 >= 73) {
                objW1 = xf2Var.J1();
            } else {
                if (xf2Var.S0((byte) -109)) {
                    String strE3 = xf2Var.E2();
                    q44 q44Var2 = new q44(i);
                    xf2Var.e(map2, q44Var2, oe2.j(strE3));
                    obj2 = q44Var2;
                } else {
                    objW1 = xf2Var.w1();
                }
                if (xf2Var.E0()) {
                    strD3 = xf2Var.D2();
                    if ("..".equals(strD3)) {
                        map2.put(obj2, map2);
                    } else {
                        xf2Var.e(map2, obj2, oe2.j(strD3));
                        map2.put(obj2, null);
                    }
                } else {
                    bO1 = xf2Var.o0();
                    if (bO1 < 73) {
                        if (bO1 == -110) {
                            w63VarT = xf2Var.T(Object.class, 0L, this.f | j2);
                            if (w63VarT != null) {
                                Object obj7 = obj2;
                                objW3 = w63VarT.readJSONBObject(xf2Var, null, obj7, j2);
                                obj3 = obj7;
                            } else {
                                obj3 = obj2;
                                objW3 = xf2Var.w1();
                            }
                            objW2 = objW3;
                        } else {
                            obj3 = obj2;
                            if (bO1 == -79) {
                                objW2 = Boolean.TRUE;
                                xf2Var.N0();
                            } else if (bO1 == -80) {
                                objW2 = Boolean.FALSE;
                                xf2Var.N0();
                            } else if (bO1 == -109) {
                                strD2 = xf2Var.D2();
                                if ("..".equals(strD2)) {
                                    objW2 = map2;
                                } else {
                                    xf2Var.e(map2, obj3, oe2.j(strD2));
                                    objW2 = null;
                                }
                            } else if (bO1 == -90) {
                                objW2 = xf2Var.y2();
                            } else if (bO1 >= -108) {
                                objW2 = xf2Var.w1();
                            } else {
                                objW2 = xf2Var.w1();
                            }
                        }
                    } else if (bO1 == -110) {
                        w63VarT = xf2Var.T(Object.class, 0L, this.f | j2);
                        if (w63VarT != null) {
                            Object obj8 = obj2;
                            objW3 = w63VarT.readJSONBObject(xf2Var, null, obj8, j2);
                            obj3 = obj8;
                        } else {
                            obj3 = obj2;
                            objW3 = xf2Var.w1();
                        }
                        objW2 = objW3;
                    } else {
                        obj3 = obj2;
                        if (bO1 == -79) {
                            objW2 = Boolean.TRUE;
                            xf2Var.N0();
                        } else if (bO1 == -80) {
                            objW2 = Boolean.FALSE;
                            xf2Var.N0();
                        } else if (bO1 == -109) {
                            strD2 = xf2Var.D2();
                            if ("..".equals(strD2)) {
                                objW2 = map2;
                            } else {
                                xf2Var.e(map2, obj3, oe2.j(strD2));
                                objW2 = null;
                            }
                        } else if (bO1 == -90) {
                            objW2 = xf2Var.y2();
                        } else if (bO1 >= -108) {
                            objW2 = xf2Var.w1();
                        } else {
                            objW2 = xf2Var.w1();
                        }
                    }
                    map2.put(obj3, objW2);
                }
                i++;
            }
            obj2 = objW1;
            if (xf2Var.E0()) {
                strD3 = xf2Var.D2();
                if ("..".equals(strD3)) {
                    map2.put(obj2, map2);
                } else {
                    xf2Var.e(map2, obj2, oe2.j(strD3));
                    map2.put(obj2, null);
                }
            } else {
                bO1 = xf2Var.o0();
                if (bO1 < 73) {
                    if (bO1 == -110) {
                        w63VarT = xf2Var.T(Object.class, 0L, this.f | j2);
                        if (w63VarT != null) {
                            Object obj9 = obj2;
                            objW3 = w63VarT.readJSONBObject(xf2Var, null, obj9, j2);
                            obj3 = obj9;
                        } else {
                            obj3 = obj2;
                            objW3 = xf2Var.w1();
                        }
                        objW2 = objW3;
                    } else {
                        obj3 = obj2;
                        if (bO1 == -79) {
                            objW2 = Boolean.TRUE;
                            xf2Var.N0();
                        } else if (bO1 == -80) {
                            objW2 = Boolean.FALSE;
                            xf2Var.N0();
                        } else if (bO1 == -109) {
                            strD2 = xf2Var.D2();
                            if ("..".equals(strD2)) {
                                objW2 = map2;
                            } else {
                                xf2Var.e(map2, obj3, oe2.j(strD2));
                                objW2 = null;
                            }
                        } else if (bO1 == -90) {
                            objW2 = xf2Var.y2();
                        } else if (bO1 >= -108) {
                            objW2 = xf2Var.w1();
                        } else {
                            objW2 = xf2Var.w1();
                        }
                    }
                } else if (bO1 == -110) {
                    w63VarT = xf2Var.T(Object.class, 0L, this.f | j2);
                    if (w63VarT != null) {
                        Object obj10 = obj2;
                        objW3 = w63VarT.readJSONBObject(xf2Var, null, obj10, j2);
                        obj3 = obj10;
                    } else {
                        obj3 = obj2;
                        objW3 = xf2Var.w1();
                    }
                    objW2 = objW3;
                } else {
                    obj3 = obj2;
                    if (bO1 == -79) {
                        objW2 = Boolean.TRUE;
                        xf2Var.N0();
                    } else if (bO1 == -80) {
                        objW2 = Boolean.FALSE;
                        xf2Var.N0();
                    } else if (bO1 == -109) {
                        strD2 = xf2Var.D2();
                        if ("..".equals(strD2)) {
                            objW2 = map2;
                        } else {
                            xf2Var.e(map2, obj3, oe2.j(strD2));
                            objW2 = null;
                        }
                    } else if (bO1 == -90) {
                        objW2 = xf2Var.y2();
                    } else if (bO1 >= -108) {
                        objW2 = xf2Var.w1();
                    } else {
                        objW2 = xf2Var.w1();
                    }
                }
                map2.put(obj3, objW2);
            }
            i++;
        }
        xf2Var.N0();
        function = this.g;
        if (function != null) {
            return function.apply(map2);
        }
        return map2;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j2) {
        Class cls;
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, j2);
        }
        xf2$c xf2_cB0 = xf2Var.b0();
        Supplier supplierN = xf2Var.b0().n();
        Map map = (supplierN == null || !((cls = this.c) == null || cls == ie2.class || "com.alibaba.fastjson.JSONObject".equals(cls.getName()))) ? (Map) createInstance(xf2_cB0.h() | j2) : (Map) supplierN.get();
        xf2Var.u1(map, j2);
        xf2Var.Q0();
        Function function = this.g;
        return function != null ? function.apply(map) : map;
    }

    public hc3(Class cls, long j2, Object obj) {
        this(cls, cls, cls, j2, null);
        this.h = obj;
    }

    @Override // defpackage.w63
    public Object createInstance(Map map, long j2) {
        if (this.c.isInstance(map)) {
            return map;
        }
        if (this.c == ie2.class) {
            return new ie2(map);
        }
        Map map2 = (Map) createInstance(j2);
        map2.putAll(map);
        Function function = this.g;
        return function != null ? function.apply(map2) : map2;
    }
}
