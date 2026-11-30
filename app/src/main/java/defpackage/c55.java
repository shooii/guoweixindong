package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongFunction;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c55 {
    public static final MethodType A;
    public static final MethodType B;
    public static final MethodType C;
    public static final MethodType D;
    public static final MethodType E;
    public static final MethodType F;
    public static final MethodType G;
    public static final BigInteger H;
    public static final BigInteger I;
    public static final BigInteger J;
    public static final BigInteger K;
    public static final double[] L;
    public static final float[] M;
    public static final double[] N;
    public static final double[] O;
    public static volatile boolean P;
    public static volatile MethodHandle Q;
    public static final c55$a R;
    public static final AtomicReferenceFieldUpdater S;
    public static final Map T;
    public static final Map U;
    public static final BigInteger[] V;
    public static final Class a;
    public static final Field b;
    public static final Class c;
    public static final Class d = Collections.singleton(1).getClass();
    public static final Class e = Collections.singletonList(1).getClass();
    public static final Class f = Collections.unmodifiableCollection(new ArrayList()).getClass();
    public static final Class g = Collections.unmodifiableList(new ArrayList()).getClass();
    public static final Class h = Collections.unmodifiableSet(new HashSet()).getClass();
    public static final Class i = Collections.unmodifiableSortedSet(new TreeSet()).getClass();
    public static final Class j = Collections.unmodifiableNavigableSet(new TreeSet()).getClass();
    public static final ParameterizedType k = new kp3(List.class, String.class);
    public static final MethodType l = MethodType.methodType(Supplier.class);
    public static final MethodType m = MethodType.methodType(Function.class);
    public static final MethodType n = MethodType.methodType(ToIntFunction.class);
    public static final MethodType o = MethodType.methodType(ToLongFunction.class);
    public static final MethodType p = MethodType.methodType(ObjIntConsumer.class);
    public static final MethodType q = MethodType.methodType(IntFunction.class);
    public static final MethodType r = MethodType.methodType(LongFunction.class);
    public static final MethodType s = MethodType.methodType(BiFunction.class);
    public static final MethodType t = MethodType.methodType(BiConsumer.class);
    public static final MethodType u;
    public static final MethodType v;
    public static final MethodType w;
    public static final MethodType x;
    public static final MethodType y;
    public static final MethodType z;

    static {
        int i2;
        int i3;
        Class cls = Void.TYPE;
        u = MethodType.methodType(cls, Object.class, Object.class);
        v = MethodType.methodType(Object.class);
        w = MethodType.methodType((Class<?>) Object.class, (Class<?>) Object.class);
        Class cls2 = Integer.TYPE;
        x = MethodType.methodType((Class<?>) cls2, (Class<?>) Object.class);
        Class cls3 = Long.TYPE;
        y = MethodType.methodType((Class<?>) cls3, (Class<?>) Object.class);
        z = MethodType.methodType(cls, Object.class, cls2);
        A = MethodType.methodType((Class<?>) Object.class, (Class<?>) cls3);
        B = MethodType.methodType((Class<?>) cls, (Class<?>) cls3);
        C = MethodType.methodType(Object.class, Object.class, Object.class);
        D = MethodType.methodType(cls);
        E = MethodType.methodType((Class<?>) cls, (Class<?>) cls2);
        F = MethodType.methodType((Class<?>) cls, (Class<?>) String.class);
        G = MethodType.methodType((Class<?>) Object.class, (Class<?>) cls2);
        H = BigInteger.valueOf(-2147483648L);
        I = BigInteger.valueOf(2147483647L);
        J = BigInteger.valueOf(Long.MIN_VALUE);
        K = BigInteger.valueOf(Long.MAX_VALUE);
        L = new double[]{1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};
        M = new float[]{1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
        N = new double[]{1.0E16d, 1.0E32d, 1.0E64d, 1.0E128d, 1.0E256d};
        O = new double[]{1.0E-16d, 1.0E-32d, 1.0E-64d, 1.0E-128d, 1.0E-256d};
        R = new c55$a();
        S = AtomicReferenceFieldUpdater.newUpdater(c55$a.class, char[].class, "a");
        T = new IdentityHashMap();
        U = new ConcurrentHashMap();
        Class clsY = y("com.alibaba.fastjson.JSONObject");
        a = clsY;
        Field declaredField = null;
        if (clsY != null) {
            try {
                declaredField = clsY.getDeclaredField("map");
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
            }
        }
        b = declaredField;
        c = y("com.alibaba.fastjson.JSONArray");
        Map map = T;
        map.put(Byte.TYPE, "B");
        map.put(Short.TYPE, "S");
        map.put(cls2, "I");
        map.put(cls3, "J");
        map.put(Float.TYPE, "F");
        map.put(Double.TYPE, "D");
        map.put(Character.TYPE, "C");
        map.put(Boolean.TYPE, "Z");
        map.put(Object[].class, "[O");
        map.put(Object[][].class, "[[O");
        map.put(byte[].class, "[B");
        map.put(byte[][].class, "[[B");
        map.put(short[].class, "[S");
        map.put(short[][].class, "[[S");
        map.put(int[].class, "[I");
        map.put(int[][].class, "[[I");
        map.put(long[].class, "[J");
        map.put(long[][].class, "[[J");
        map.put(float[].class, "[F");
        map.put(float[][].class, "[[F");
        map.put(double[].class, "[D");
        map.put(double[][].class, "[[D");
        map.put(char[].class, "[C");
        map.put(char[][].class, "[[C");
        map.put(boolean[].class, "[Z");
        map.put(boolean[][].class, "[[Z");
        map.put(Byte[].class, "[Byte");
        map.put(Byte[][].class, "[[Byte");
        map.put(Short[].class, "[Short");
        map.put(Short[][].class, "[[Short");
        map.put(Integer[].class, "[Integer");
        map.put(Integer[][].class, "[[Integer");
        map.put(Long[].class, "[Long");
        map.put(Long[][].class, "[[Long");
        map.put(Float[].class, "[Float");
        map.put(Float[][].class, "[[Float");
        map.put(Double[].class, "[Double");
        map.put(Double[][].class, "[[Double");
        map.put(Character[].class, "[Character");
        map.put(Character[][].class, "[[Character");
        map.put(Boolean[].class, "[Boolean");
        map.put(Boolean[][].class, "[[Boolean");
        map.put(String[].class, "[String");
        map.put(String[][].class, "[[String");
        map.put(BigDecimal[].class, "[BigDecimal");
        map.put(BigDecimal[][].class, "[[BigDecimal");
        map.put(BigInteger[].class, "[BigInteger");
        map.put(BigInteger[][].class, "[[BigInteger");
        map.put(UUID[].class, "[UUID");
        map.put(UUID[][].class, "[[UUID");
        map.put(Object.class, "Object");
        map.put(Object[].class, "[O");
        map.put(HashMap.class, "M");
        Map map2 = U;
        map2.put("HashMap", HashMap.class);
        map2.put("java.util.HashMap", HashMap.class);
        map.put(LinkedHashMap.class, "LM");
        map2.put("LinkedHashMap", LinkedHashMap.class);
        map2.put("java.util.LinkedHashMap", LinkedHashMap.class);
        map.put(TreeMap.class, "TM");
        map2.put("TreeMap", TreeMap.class);
        map.put(ArrayList.class, "A");
        map2.put("ArrayList", ArrayList.class);
        map2.put("java.util.ArrayList", ArrayList.class);
        map.put(LinkedList.class, "LA");
        map2.put("LA", LinkedList.class);
        map2.put("LinkedList", LinkedList.class);
        map2.put("java.util.LinkedList", LinkedList.class);
        map2.put("java.util.concurrent.ConcurrentLinkedQueue", ConcurrentLinkedQueue.class);
        map2.put("java.util.concurrent.ConcurrentLinkedDeque", ConcurrentLinkedDeque.class);
        map.put(HashSet.class, "HashSet");
        map.put(TreeSet.class, "TreeSet");
        map.put(LinkedHashSet.class, "LinkedHashSet");
        map.put(ConcurrentHashMap.class, "ConcurrentHashMap");
        map.put(ConcurrentLinkedQueue.class, "ConcurrentLinkedQueue");
        map.put(ConcurrentLinkedDeque.class, "ConcurrentLinkedDeque");
        map.put(ie2.class, "JSONObject");
        map.put(vd2.class, "JSONArray");
        map.put(Currency.class, "Currency");
        map.put(TimeUnit.class, "TimeUnit");
        Class[] clsArr = {Object.class, Cloneable.class, AutoCloseable.class, Exception.class, RuntimeException.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class, Hashtable.class, TreeMap.class, IdentityHashMap.class, WeakHashMap.class, HashSet.class, LinkedHashSet.class, TreeSet.class, LinkedList.class, TimeUnit.class, ConcurrentHashMap.class, AtomicInteger.class, AtomicLong.class, Collections.EMPTY_MAP.getClass(), Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Number.class, String.class, BigDecimal.class, BigInteger.class, BitSet.class, Calendar.class, Date.class, Locale.class, UUID.class, Currency.class, SimpleDateFormat.class, ie2.class, vd2.class, ConcurrentSkipListMap.class, ConcurrentSkipListSet.class};
        for (int i4 = 0; i4 < 68; i4++) {
            Class cls4 = clsArr[i4];
            Map map3 = U;
            map3.put(cls4.getSimpleName(), cls4);
            map3.put(cls4.getName(), cls4);
            T.put(cls4, cls4.getSimpleName());
        }
        Map map4 = U;
        map4.put("JO10", je2.class);
        map4.put("[O", Object[].class);
        map4.put("[Ljava.lang.Object;", Object[].class);
        map4.put("[java.lang.Object", Object[].class);
        map4.put("[Object", Object[].class);
        map4.put("StackTraceElement", StackTraceElement.class);
        map4.put("[StackTraceElement", StackTraceElement[].class);
        String[] strArr = {"java.util.Collections$UnmodifiableMap", "java.util.Collections$UnmodifiableCollection"};
        int i5 = 0;
        while (true) {
            i2 = 2;
            if (i5 >= 2) {
                break;
            }
            Class clsY2 = y(strArr[i5]);
            U.put(clsY2.getName(), clsY2);
            i5++;
        }
        Class cls5 = a;
        if (cls5 != null) {
            Map map5 = U;
            map5.putIfAbsent("JO1", cls5);
            map5.putIfAbsent(cls5.getName(), cls5);
        }
        Class cls6 = c;
        if (cls6 != null) {
            Map map6 = U;
            map6.putIfAbsent("JA1", cls6);
            map6.putIfAbsent(cls6.getName(), cls6);
        }
        Map map7 = T;
        map7.put(new HashMap().keySet().getClass(), "Set");
        map7.put(new LinkedHashMap().keySet().getClass(), "Set");
        map7.put(new TreeMap().keySet().getClass(), "Set");
        map7.put(new ConcurrentHashMap().keySet().getClass(), "Set");
        map7.put(new ConcurrentSkipListMap().keySet().getClass(), "Set");
        Map map8 = U;
        map8.put("Set", HashSet.class);
        map7.put(new HashMap().values().getClass(), "List");
        map7.put(new LinkedHashMap().values().getClass(), "List");
        map7.put(new TreeMap().values().getClass(), "List");
        map7.put(new ConcurrentHashMap().values().getClass(), "List");
        map7.put(new ConcurrentSkipListMap().values().getClass(), "List");
        map8.put("List", ArrayList.class);
        map8.put("java.util.ImmutableCollections$Map1", HashMap.class);
        map8.put("java.util.ImmutableCollections$MapN", LinkedHashMap.class);
        map8.put("java.util.ImmutableCollections$Set12", LinkedHashSet.class);
        map8.put("java.util.ImmutableCollections$SetN", LinkedHashSet.class);
        map8.put("java.util.ImmutableCollections$List12", ArrayList.class);
        map8.put("java.util.ImmutableCollections$ListN", ArrayList.class);
        map8.put("java.util.ImmutableCollections$SubList", ArrayList.class);
        for (Map$Entry map$Entry : map7.entrySet()) {
            U.putIfAbsent((String) map$Entry.getValue(), (Class) map$Entry.getKey());
        }
        BigInteger[] bigIntegerArr = new BigInteger[128];
        bigIntegerArr[0] = BigInteger.ONE;
        bigIntegerArr[1] = BigInteger.TEN;
        long j2 = 10;
        while (true) {
            if (i2 >= 19) {
                break;
            }
            j2 *= 10;
            bigIntegerArr[i2] = BigInteger.valueOf(j2);
            i2++;
        }
        BigInteger bigIntegerMultiply = bigIntegerArr[18];
        for (i3 = 19; i3 < 128; i3++) {
            bigIntegerMultiply = bigIntegerMultiply.multiply(BigInteger.TEN);
            bigIntegerArr[i3] = bigIntegerMultiply;
        }
        V = bigIntegerArr;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    public static BigDecimal A(byte[] bArr, int i2, int i3) {
        int i4;
        boolean z2;
        long j2;
        char[] cArr;
        if (bArr == null || i3 == 0) {
            return null;
        }
        if (bArr[i2] == 45) {
            i4 = i2 + 1;
            z2 = true;
        } else {
            i4 = i2;
            z2 = false;
        }
        if (i3 <= 20 || (z2 && i3 == 21)) {
            int i5 = i2 + i3;
            int i6 = 0;
            int i7 = -1;
            long j3 = 0;
            while (true) {
                if (i4 < i5) {
                    byte b2 = bArr[i4];
                    if (b2 == 46) {
                        i6++;
                        if (i6 <= 1) {
                            i7 = i4;
                        }
                    } else {
                        j2 = 0;
                        if (b2 >= 48 && b2 <= 57) {
                            long j4 = j3 * 10;
                            if (((j3 | 10) >>> 31) == 0 || j4 / 10 == j3) {
                                j3 = j4 + ((long) (b2 - 48));
                            }
                        }
                        j3 = -1;
                        if (j3 >= j2 && i6 <= 1) {
                            if (z2) {
                                j3 = -j3;
                            }
                            return BigDecimal.valueOf(j3, i7 != -1 ? (i3 - (i7 - i2)) - 1 : 0);
                        }
                    }
                    i4++;
                }
                j2 = 0;
                if (j3 >= j2) {
                    if (z2) {
                        j3 = -j3;
                    }
                    return BigDecimal.valueOf(j3, i7 != -1 ? (i3 - (i7 - i2)) - 1 : 0);
                }
            }
        }
        if (i2 == 0 && i3 == bArr.length) {
            cArr = (char[]) c55$b.a.apply(bArr);
        } else {
            char[] cArr2 = new char[i3];
            for (int i8 = 0; i8 < i3; i8++) {
                cArr2[i8] = (char) bArr[i2 + i8];
            }
            cArr = cArr2;
        }
        return new BigDecimal(cArr, 0, cArr.length);
    }

    public static BigDecimal B(char[] cArr, int i2, int i3) {
        int i4;
        boolean z2;
        if (cArr == null || i3 == 0) {
            return null;
        }
        if (cArr[i2] == '-') {
            i4 = i2 + 1;
            z2 = true;
        } else {
            i4 = i2;
            z2 = false;
        }
        if (i3 <= 20 || (z2 && i3 == 21)) {
            int i5 = i2 + i3;
            int i6 = -1;
            long j2 = 0;
            int i7 = 0;
            while (i4 < i5) {
                char c2 = cArr[i4];
                if (c2 != '.') {
                    if (c2 >= '0' && c2 <= '9') {
                        long j3 = j2 * 10;
                        if (((j2 | 10) >>> 31) == 0 || j3 / 10 == j2) {
                            j2 = j3 + ((long) (c2 - '0'));
                            i4++;
                        }
                    }
                    j2 = -1;
                    break;
                }
                i7++;
                if (i7 > 1) {
                    break;
                }
                i6 = i4;
                i4++;
            }
            if (j2 >= 0 && i7 <= 1) {
                if (z2) {
                    j2 = -j2;
                }
                return BigDecimal.valueOf(j2, i6 != -1 ? (i3 - (i6 - i2)) - 1 : 0);
            }
        }
        return new BigDecimal(cArr, i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x004e A[EDGE_INSN: B:102:0x004e->B:27:0x004e BREAK  A[LOOP:0: B:13:0x0026->B:24:0x0045], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0090 A[EDGE_INSN: B:107:0x0090->B:46:0x0090 BREAK  A[LOOP:1: B:28:0x0051->B:43:0x0085], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0030 A[Catch: StringIndexOutOfBoundsException -> 0x0115, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003b A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003f A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006a A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x007b A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009e A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1 A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5 A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2 A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8 A[PHI: r11 r16
  0x00f8: PHI (r11v4 int) = (r11v3 int), (r11v7 int), (r11v3 int) binds: [B:55:0x00a3, B:84:0x00f7, B:59:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r16v5 int) = (r16v4 int), (r16v7 int), (r16v4 int) binds: [B:55:0x00a3, B:84:0x00f7, B:59:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x0103 A[Catch: StringIndexOutOfBoundsException -> 0x0115, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0115, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0085, B:35:0x006a, B:39:0x007b, B:41:0x007f, B:44:0x008a, B:45:0x008f, B:46:0x0090, B:53:0x009e, B:56:0x00a5, B:60:0x00af, B:73:0x00d6, B:76:0x00de, B:77:0x00e5, B:81:0x00ee, B:82:0x00f2, B:67:0x00c2, B:87:0x00fc, B:91:0x0103, B:54:0x00a1, B:94:0x010b, B:95:0x0114), top: B:99:0x0008 }] */
    public static double C(byte[] bArr, int i2, int i3) {
        double d2;
        boolean z2;
        int i4;
        boolean z3;
        char[] cArr;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        int i10;
        int i11;
        byte b2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z6;
        int i16;
        int i17;
        byte b3;
        int i18;
        byte b4;
        int i19;
        int i20 = i2 + i3;
        try {
            if (i3 == 0) {
                throw new NumberFormatException("empty String");
            }
            try {
                byte b5 = bArr[i2];
                if (b5 != 43) {
                    if (b5 != 45) {
                        i4 = i2;
                        z2 = false;
                        z3 = false;
                    } else {
                        z2 = true;
                    }
                    cArr = new char[i3];
                    i5 = 0;
                    z4 = false;
                    i6 = 0;
                    d2 = 0.0d;
                    while (i4 < i20) {
                        b4 = bArr[i4];
                        if (b4 == 48) {
                            if (b4 == 46) {
                                break;
                            }
                            if (!z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i19 = i4 - i2;
                            if (z3) {
                                i19--;
                            }
                            i6 = i19;
                            z4 = true;
                        } else {
                            i5++;
                        }
                        i4++;
                    }
                    i7 = 0;
                    i8 = 0;
                    while (i4 < i20) {
                        b3 = bArr[i4];
                        if (b3 >= 49 && b3 <= 57) {
                            cArr[i7] = (char) b3;
                            i7++;
                            i8 = 0;
                        } else if (b3 != 48) {
                            if (b3 != 46) {
                                break;
                            }
                            if (z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i18 = i4 - i2;
                            if (z3) {
                                i18--;
                            }
                            i6 = i18;
                            z4 = true;
                        } else {
                            cArr[i7] = (char) b3;
                            i8++;
                            i7++;
                        }
                        i4++;
                    }
                    i9 = i7 - i8;
                    if (i9 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5 || i5 != 0) {
                        if (z4) {
                            i10 = i6 - i5;
                        } else {
                            i10 = i9 + i8;
                        }
                        if (i4 < i20 || !((b2 = bArr[i4]) == 101 || b2 == 69)) {
                            i11 = i10;
                            if (i4 < i20 || i4 == i20 - 1) {
                                if (z5) {
                                    return 0.0d;
                                }
                                return f(z2, i11, cArr, i9);
                            }
                        } else {
                            int i21 = i4 + 1;
                            byte b6 = bArr[i21];
                            if (b6 != 43) {
                                if (b6 != 45) {
                                    i13 = 1;
                                } else {
                                    i12 = -1;
                                }
                                i14 = i21;
                                i15 = 0;
                                z6 = false;
                                while (i14 < i20) {
                                    if (i15 >= 214748364) {
                                        z6 = true;
                                    }
                                    int i22 = i14 + 1;
                                    i17 = bArr[i14];
                                    if (i17 < 48 || i17 > 57) {
                                        break;
                                    }
                                    i15 = (i15 * 10) + (i17 - 48);
                                    i14 = i22;
                                }
                                i16 = i9 + 324 + i8;
                                if (!z6 || i15 > i16) {
                                    i10 = i13 * i16;
                                } else {
                                    i10 += i13 * i15;
                                }
                                if (i14 != i21) {
                                    i4 = i14;
                                    i11 = i10;
                                    if (i4 < i20) {
                                    }
                                    if (z5) {
                                        return 0.0d;
                                    }
                                    return f(z2, i11, cArr, i9);
                                }
                            } else {
                                i12 = 1;
                            }
                            i13 = i12;
                            i21 = i4 + 2;
                            i14 = i21;
                            i15 = 0;
                            z6 = false;
                            while (i14 < i20) {
                                if (i15 >= 214748364) {
                                    z6 = true;
                                }
                                int i23 = i14 + 1;
                                i17 = bArr[i14];
                                if (i17 < 48) {
                                    break;
                                }
                                break;
                                break;
                            }
                            i16 = i9 + 324 + i8;
                            if (z6) {
                                i10 = i13 * i16;
                            } else {
                                i10 = i13 * i16;
                            }
                            if (i14 != i21) {
                                i4 = i14;
                                i11 = i10;
                                if (i4 < i20) {
                                }
                                if (z5) {
                                    return 0.0d;
                                }
                                return f(z2, i11, cArr, i9);
                            }
                        }
                    }
                    wt.a("For input string: \"", new String(bArr, i2, i3), "\"");
                    return d2;
                }
                z2 = false;
                i4 = i2 + 1;
                z3 = true;
                cArr = new char[i3];
                i5 = 0;
                z4 = false;
                i6 = 0;
                d2 = 0.0d;
                while (i4 < i20) {
                    b4 = bArr[i4];
                    if (b4 == 48) {
                        if (b4 == 46) {
                            break;
                            break;
                        }
                        if (!z4) {
                            throw new NumberFormatException("multiple points");
                        }
                        i19 = i4 - i2;
                        if (z3) {
                            i19--;
                        }
                        i6 = i19;
                        z4 = true;
                    } else {
                        i5++;
                    }
                    i4++;
                }
                i7 = 0;
                i8 = 0;
                while (i4 < i20) {
                    b3 = bArr[i4];
                    if (b3 >= 49) {
                        if (b3 != 48) {
                            if (b3 != 46) {
                                break;
                                break;
                            }
                            if (z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i18 = i4 - i2;
                            if (z3) {
                                i18--;
                            }
                            i6 = i18;
                            z4 = true;
                        } else {
                            cArr[i7] = (char) b3;
                            i8++;
                            i7++;
                        }
                    } else if (b3 != 48) {
                        if (b3 != 46) {
                            break;
                            break;
                        }
                        if (z4) {
                            throw new NumberFormatException("multiple points");
                        }
                        i18 = i4 - i2;
                        if (z3) {
                            i18--;
                        }
                        i6 = i18;
                        z4 = true;
                    } else {
                        cArr[i7] = (char) b3;
                        i8++;
                        i7++;
                    }
                    i4++;
                }
                i9 = i7 - i8;
                if (i9 == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    if (z4) {
                        i10 = i6 - i5;
                    } else {
                        i10 = i9 + i8;
                    }
                    if (i4 < i20) {
                        i11 = i10;
                        if (i4 < i20) {
                        }
                        if (z5) {
                            return 0.0d;
                        }
                        return f(z2, i11, cArr, i9);
                    }
                    i11 = i10;
                    if (i4 < i20) {
                    }
                    if (z5) {
                        return 0.0d;
                    }
                    return f(z2, i11, cArr, i9);
                }
                if (z4) {
                    i10 = i6 - i5;
                } else {
                    i10 = i9 + i8;
                }
                if (i4 < i20) {
                    i11 = i10;
                    if (i4 < i20) {
                    }
                    if (z5) {
                        return 0.0d;
                    }
                    return f(z2, i11, cArr, i9);
                }
                i11 = i10;
                if (i4 < i20) {
                }
                if (z5) {
                    return 0.0d;
                }
                return f(z2, i11, cArr, i9);
            } catch (StringIndexOutOfBoundsException unused) {
                d2 = 0.0d;
            }
            wt.a("For input string: \"", new String(bArr, i2, i3), "\"");
            return d2;
        } catch (StringIndexOutOfBoundsException unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x004e A[EDGE_INSN: B:102:0x004e->B:27:0x004e BREAK  A[LOOP:0: B:13:0x0026->B:24:0x0045], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x008e A[EDGE_INSN: B:107:0x008e->B:46:0x008e BREAK  A[LOOP:1: B:28:0x0051->B:43:0x0083], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0030 A[Catch: StringIndexOutOfBoundsException -> 0x0113, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003b A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003f A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0069 A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079 A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x007d A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009c A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x009f A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3 A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0 A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6 A[PHI: r11 r16
  0x00f6: PHI (r11v4 int) = (r11v3 int), (r11v7 int), (r11v3 int) binds: [B:55:0x00a1, B:84:0x00f5, B:59:0x00ab] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r16v5 int) = (r16v4 int), (r16v7 int), (r16v4 int) binds: [B:55:0x00a1, B:84:0x00f5, B:59:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x0101 A[Catch: StringIndexOutOfBoundsException -> 0x0113, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0113, blocks: (B:15:0x0030, B:17:0x0034, B:24:0x0045, B:20:0x003b, B:22:0x003f, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:43:0x0083, B:35:0x0069, B:39:0x0079, B:41:0x007d, B:44:0x0088, B:45:0x008d, B:46:0x008e, B:53:0x009c, B:56:0x00a3, B:60:0x00ad, B:73:0x00d4, B:76:0x00dc, B:77:0x00e3, B:81:0x00ec, B:82:0x00f0, B:67:0x00c0, B:87:0x00fa, B:91:0x0101, B:54:0x009f, B:94:0x0109, B:95:0x0112), top: B:99:0x0008 }] */
    public static double D(char[] cArr, int i2, int i3) {
        double d2;
        boolean z2;
        int i4;
        boolean z3;
        char[] cArr2;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        int i10;
        int i11;
        char c2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z6;
        int i16;
        char c3;
        char c4;
        int i17;
        char c5;
        int i18;
        int i19 = i2 + i3;
        try {
            if (i3 == 0) {
                throw new NumberFormatException("empty String");
            }
            try {
                char c6 = cArr[i2];
                if (c6 != '+') {
                    if (c6 != '-') {
                        i4 = i2;
                        z2 = false;
                        z3 = false;
                    } else {
                        z2 = true;
                    }
                    cArr2 = new char[i3];
                    i5 = 0;
                    z4 = false;
                    i6 = 0;
                    d2 = 0.0d;
                    while (i4 < i19) {
                        c5 = cArr[i4];
                        if (c5 == '0') {
                            if (c5 == '.') {
                                break;
                            }
                            if (!z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i18 = i4 - i2;
                            if (z3) {
                                i18--;
                            }
                            i6 = i18;
                            z4 = true;
                        } else {
                            i5++;
                        }
                        i4++;
                    }
                    i7 = 0;
                    i8 = 0;
                    while (i4 < i19) {
                        c4 = cArr[i4];
                        if (c4 >= '1' && c4 <= '9') {
                            cArr2[i7] = c4;
                            i7++;
                            i8 = 0;
                        } else if (c4 != '0') {
                            if (c4 != '.') {
                                break;
                            }
                            if (z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i17 = i4 - i2;
                            if (z3) {
                                i17--;
                            }
                            i6 = i17;
                            z4 = true;
                        } else {
                            cArr2[i7] = c4;
                            i8++;
                            i7++;
                        }
                        i4++;
                    }
                    i9 = i7 - i8;
                    if (i9 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5 || i5 != 0) {
                        if (z4) {
                            i10 = i6 - i5;
                        } else {
                            i10 = i9 + i8;
                        }
                        if (i4 < i19 || !((c2 = cArr[i4]) == 'e' || c2 == 'E')) {
                            i11 = i10;
                            if (i4 < i19 || i4 == i19 - 1) {
                                if (z5) {
                                    return 0.0d;
                                }
                                return f(z2, i11, cArr2, i9);
                            }
                        } else {
                            int i20 = i4 + 1;
                            char c7 = cArr[i20];
                            if (c7 != '+') {
                                if (c7 != '-') {
                                    i13 = 1;
                                } else {
                                    i12 = -1;
                                }
                                i14 = i20;
                                i15 = 0;
                                z6 = false;
                                while (i14 < i19) {
                                    if (i15 >= 214748364) {
                                        z6 = true;
                                    }
                                    int i21 = i14 + 1;
                                    c3 = cArr[i14];
                                    if (c3 < '0' || c3 > '9') {
                                        break;
                                    }
                                    i15 = (i15 * 10) + (c3 - '0');
                                    i14 = i21;
                                }
                                i16 = i9 + 324 + i8;
                                if (!z6 || i15 > i16) {
                                    i10 = i13 * i16;
                                } else {
                                    i10 += i13 * i15;
                                }
                                if (i14 != i20) {
                                    i4 = i14;
                                    i11 = i10;
                                    if (i4 < i19) {
                                    }
                                    if (z5) {
                                        return 0.0d;
                                    }
                                    return f(z2, i11, cArr2, i9);
                                }
                            } else {
                                i12 = 1;
                            }
                            i13 = i12;
                            i20 = i4 + 2;
                            i14 = i20;
                            i15 = 0;
                            z6 = false;
                            while (i14 < i19) {
                                if (i15 >= 214748364) {
                                    z6 = true;
                                }
                                int i22 = i14 + 1;
                                c3 = cArr[i14];
                                if (c3 < '0') {
                                    break;
                                }
                                break;
                                break;
                            }
                            i16 = i9 + 324 + i8;
                            if (z6) {
                                i10 = i13 * i16;
                            } else {
                                i10 = i13 * i16;
                            }
                            if (i14 != i20) {
                                i4 = i14;
                                i11 = i10;
                                if (i4 < i19) {
                                }
                                if (z5) {
                                    return 0.0d;
                                }
                                return f(z2, i11, cArr2, i9);
                            }
                        }
                    }
                    wt.a("For input string: \"", new String(cArr, i2, i3), "\"");
                    return d2;
                }
                z2 = false;
                i4 = i2 + 1;
                z3 = true;
                cArr2 = new char[i3];
                i5 = 0;
                z4 = false;
                i6 = 0;
                d2 = 0.0d;
                while (i4 < i19) {
                    c5 = cArr[i4];
                    if (c5 == '0') {
                        if (c5 == '.') {
                            break;
                            break;
                        }
                        if (!z4) {
                            throw new NumberFormatException("multiple points");
                        }
                        i18 = i4 - i2;
                        if (z3) {
                            i18--;
                        }
                        i6 = i18;
                        z4 = true;
                    } else {
                        i5++;
                    }
                    i4++;
                }
                i7 = 0;
                i8 = 0;
                while (i4 < i19) {
                    c4 = cArr[i4];
                    if (c4 >= '1') {
                        if (c4 != '0') {
                            if (c4 != '.') {
                                break;
                                break;
                            }
                            if (z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i17 = i4 - i2;
                            if (z3) {
                                i17--;
                            }
                            i6 = i17;
                            z4 = true;
                        } else {
                            cArr2[i7] = c4;
                            i8++;
                            i7++;
                        }
                    } else if (c4 != '0') {
                        if (c4 != '.') {
                            break;
                            break;
                        }
                        if (z4) {
                            throw new NumberFormatException("multiple points");
                        }
                        i17 = i4 - i2;
                        if (z3) {
                            i17--;
                        }
                        i6 = i17;
                        z4 = true;
                    } else {
                        cArr2[i7] = c4;
                        i8++;
                        i7++;
                    }
                    i4++;
                }
                i9 = i7 - i8;
                if (i9 == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    if (z4) {
                        i10 = i6 - i5;
                    } else {
                        i10 = i9 + i8;
                    }
                    if (i4 < i19) {
                        i11 = i10;
                        if (i4 < i19) {
                        }
                        if (z5) {
                            return 0.0d;
                        }
                        return f(z2, i11, cArr2, i9);
                    }
                    i11 = i10;
                    if (i4 < i19) {
                    }
                    if (z5) {
                        return 0.0d;
                    }
                    return f(z2, i11, cArr2, i9);
                }
                if (z4) {
                    i10 = i6 - i5;
                } else {
                    i10 = i9 + i8;
                }
                if (i4 < i19) {
                    i11 = i10;
                    if (i4 < i19) {
                    }
                    if (z5) {
                        return 0.0d;
                    }
                    return f(z2, i11, cArr2, i9);
                }
                i11 = i10;
                if (i4 < i19) {
                }
                if (z5) {
                    return 0.0d;
                }
                return f(z2, i11, cArr2, i9);
            } catch (StringIndexOutOfBoundsException unused) {
                d2 = 0.0d;
            }
            wt.a("For input string: \"", new String(cArr, i2, i3), "\"");
            return d2;
        } catch (StringIndexOutOfBoundsException unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x004e A[EDGE_INSN: B:105:0x004e->B:27:0x004e BREAK  A[LOOP:0: B:13:0x0025->B:24:0x0043], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0092 A[EDGE_INSN: B:110:0x0092->B:47:0x0092 BREAK  A[LOOP:1: B:28:0x0051->B:44:0x0086], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x002f A[Catch: StringIndexOutOfBoundsException -> 0x011e, TRY_ENTER, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033 A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0036 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003a A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003e A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0081 A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0 A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6 A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fe A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105 A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x010c A[Catch: StringIndexOutOfBoundsException -> 0x011e, TryCatch #1 {StringIndexOutOfBoundsException -> 0x011e, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0086, B:36:0x006c, B:40:0x007d, B:42:0x0081, B:45:0x008c, B:46:0x0091, B:47:0x0092, B:54:0x00a0, B:57:0x00a6, B:63:0x00b4, B:76:0x00db, B:79:0x00e7, B:81:0x00f2, B:85:0x00fb, B:90:0x0105, B:94:0x010c, B:86:0x00fe, B:70:0x00c7, B:55:0x00a2, B:97:0x0114, B:98:0x011d), top: B:104:0x0008 }] */
    public static float E(byte[] bArr, int i2, int i3) {
        float f2;
        boolean z2;
        int i4;
        boolean z3;
        char[] cArr;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        int i10;
        boolean z6;
        byte b2;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z7;
        int i15;
        int i16;
        int i17;
        byte b3;
        char c2;
        int i18;
        byte b4;
        int i19;
        int i20 = i2 + i3;
        try {
            if (i3 == 0) {
                throw new NumberFormatException("empty String");
            }
            try {
                byte b5 = bArr[i2];
                if (b5 != 43) {
                    if (b5 != 45) {
                        i4 = i2;
                        z2 = false;
                        z3 = false;
                    } else {
                        z2 = true;
                    }
                    cArr = new char[i3];
                    i5 = 0;
                    z4 = false;
                    i6 = 0;
                    f2 = BitmapDescriptorFactory.HUE_RED;
                    while (i4 < i20) {
                        b4 = bArr[i4];
                        if (b4 == 48) {
                            if (b4 == 46) {
                                break;
                            }
                            if (!z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i19 = i4 - i2;
                            if (z3) {
                                i19--;
                            }
                            i6 = i19;
                            z4 = true;
                        } else {
                            i5++;
                        }
                        i4++;
                    }
                    i7 = 0;
                    i8 = 0;
                    while (i4 < i20) {
                        b3 = bArr[i4];
                        if (b3 >= 49 && b3 <= 57) {
                            cArr[i7] = (char) b3;
                            i7++;
                            c2 = '.';
                            i8 = 0;
                        } else if (b3 != 48) {
                            c2 = '.';
                            if (b3 != 46) {
                                break;
                            }
                            if (z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i18 = i4 - i2;
                            if (z3) {
                                i18--;
                            }
                            i6 = i18;
                            z4 = true;
                        } else {
                            cArr[i7] = (char) b3;
                            i8++;
                            i7++;
                            c2 = '.';
                        }
                        i4++;
                    }
                    i9 = i7 - i8;
                    if (i9 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5 || i5 != 0) {
                        if (z4) {
                            i10 = i6 - i5;
                        } else {
                            i10 = i9 + i8;
                        }
                        if (i4 < i20 || !((b2 = bArr[i4]) == 101 || b2 == 69)) {
                            z6 = z5;
                        } else {
                            int i21 = i4 + 1;
                            byte b6 = bArr[i21];
                            if (b6 != 43) {
                                if (b6 != 45) {
                                    i12 = 1;
                                } else {
                                    i11 = -1;
                                }
                                i13 = i21;
                                i14 = 0;
                                z7 = false;
                                while (true) {
                                    if (i13 < i20) {
                                        z6 = z5;
                                        break;
                                    }
                                    if (i14 >= 214748364) {
                                        z7 = true;
                                    }
                                    i16 = i13 + 1;
                                    i17 = bArr[i13];
                                    z6 = z5;
                                    if (i17 < 48 || i17 > 57) {
                                        break;
                                    }
                                    i14 = (i14 * 10) + (i17 - 48);
                                    i13 = i16;
                                    z5 = z6;
                                }
                                i15 = i9 + 324 + i8;
                                if (!z7 || i14 > i15) {
                                    i10 = i12 * i15;
                                } else {
                                    i10 += i12 * i14;
                                }
                                if (i13 != i21) {
                                    i4 = i13;
                                }
                            } else {
                                i11 = 1;
                            }
                            i12 = i11;
                            i21 = i4 + 2;
                            i13 = i21;
                            i14 = 0;
                            z7 = false;
                            while (true) {
                                if (i13 < i20) {
                                    z6 = z5;
                                    break;
                                }
                                if (i14 >= 214748364) {
                                    z7 = true;
                                }
                                i16 = i13 + 1;
                                i17 = bArr[i13];
                                z6 = z5;
                                if (i17 < 48) {
                                    break;
                                }
                                break;
                                break;
                                i14 = (i14 * 10) + (i17 - 48);
                                i13 = i16;
                                z5 = z6;
                            }
                            i15 = i9 + 324 + i8;
                            if (z7) {
                                i10 = i12 * i15;
                            } else {
                                i10 = i12 * i15;
                            }
                            if (i13 != i21) {
                                i4 = i13;
                            }
                        }
                        if (i4 < i20 || i4 == i20 - 1) {
                            if (z6) {
                                return BitmapDescriptorFactory.HUE_RED;
                            }
                            return h(z2, i10, cArr, i9);
                        }
                    }
                    wt.a("For input string: \"", new String(bArr, i2, i3), "\"");
                    return f2;
                }
                z2 = false;
                i4 = i2 + 1;
                z3 = true;
                cArr = new char[i3];
                i5 = 0;
                z4 = false;
                i6 = 0;
                f2 = BitmapDescriptorFactory.HUE_RED;
                while (i4 < i20) {
                    b4 = bArr[i4];
                    if (b4 == 48) {
                        if (b4 == 46) {
                            break;
                            break;
                        }
                        if (!z4) {
                            throw new NumberFormatException("multiple points");
                        }
                        i19 = i4 - i2;
                        if (z3) {
                            i19--;
                        }
                        i6 = i19;
                        z4 = true;
                    } else {
                        i5++;
                    }
                    i4++;
                }
                i7 = 0;
                i8 = 0;
                while (i4 < i20) {
                    b3 = bArr[i4];
                    if (b3 >= 49) {
                        if (b3 != 48) {
                            c2 = '.';
                            if (b3 != 46) {
                                break;
                                break;
                            }
                            if (z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i18 = i4 - i2;
                            if (z3) {
                                i18--;
                            }
                            i6 = i18;
                            z4 = true;
                        } else {
                            cArr[i7] = (char) b3;
                            i8++;
                            i7++;
                            c2 = '.';
                        }
                    } else if (b3 != 48) {
                        c2 = '.';
                        if (b3 != 46) {
                            break;
                            break;
                        }
                        if (z4) {
                            throw new NumberFormatException("multiple points");
                        }
                        i18 = i4 - i2;
                        if (z3) {
                            i18--;
                        }
                        i6 = i18;
                        z4 = true;
                    } else {
                        cArr[i7] = (char) b3;
                        i8++;
                        i7++;
                        c2 = '.';
                    }
                    i4++;
                }
                i9 = i7 - i8;
                if (i9 == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    if (z4) {
                        i10 = i6 - i5;
                    } else {
                        i10 = i9 + i8;
                    }
                    if (i4 < i20) {
                        z6 = z5;
                        if (i4 < i20) {
                        }
                        if (z6) {
                            return BitmapDescriptorFactory.HUE_RED;
                        }
                        return h(z2, i10, cArr, i9);
                    }
                    z6 = z5;
                    if (i4 < i20) {
                    }
                    if (z6) {
                        return BitmapDescriptorFactory.HUE_RED;
                    }
                    return h(z2, i10, cArr, i9);
                }
                if (z4) {
                    i10 = i6 - i5;
                } else {
                    i10 = i9 + i8;
                }
                if (i4 < i20) {
                    z6 = z5;
                    if (i4 < i20) {
                    }
                    if (z6) {
                        return BitmapDescriptorFactory.HUE_RED;
                    }
                    return h(z2, i10, cArr, i9);
                }
                z6 = z5;
                if (i4 < i20) {
                }
                if (z6) {
                    return BitmapDescriptorFactory.HUE_RED;
                }
                return h(z2, i10, cArr, i9);
            } catch (StringIndexOutOfBoundsException unused) {
                f2 = BitmapDescriptorFactory.HUE_RED;
            }
            wt.a("For input string: \"", new String(bArr, i2, i3), "\"");
            return f2;
        } catch (StringIndexOutOfBoundsException unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x004e A[EDGE_INSN: B:105:0x004e->B:27:0x004e BREAK  A[LOOP:0: B:13:0x0025->B:24:0x0043], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0090 A[EDGE_INSN: B:110:0x0090->B:47:0x0090 BREAK  A[LOOP:1: B:28:0x0051->B:44:0x0084], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x002f A[Catch: StringIndexOutOfBoundsException -> 0x011c, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033 A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0036 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003a A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003e A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007b A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x007f A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009e A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4 A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x0103 A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x010a A[Catch: StringIndexOutOfBoundsException -> 0x011c, TryCatch #0 {StringIndexOutOfBoundsException -> 0x011c, blocks: (B:15:0x002f, B:17:0x0033, B:24:0x0043, B:20:0x003a, B:22:0x003e, B:25:0x0048, B:26:0x004d, B:30:0x0055, B:33:0x005d, B:44:0x0084, B:36:0x006b, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009e, B:57:0x00a4, B:63:0x00b2, B:76:0x00d9, B:79:0x00e5, B:81:0x00f0, B:85:0x00f9, B:90:0x0103, B:94:0x010a, B:86:0x00fc, B:70:0x00c5, B:55:0x00a0, B:97:0x0112, B:98:0x011b), top: B:102:0x0008 }] */
    public static float F(char[] cArr, int i2, int i3) {
        float f2;
        boolean z2;
        int i4;
        boolean z3;
        char[] cArr2;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        int i10;
        boolean z6;
        char c2;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z7;
        int i15;
        int i16;
        char c3;
        char c4;
        char c5;
        int i17;
        char c6;
        int i18;
        int i19 = i2 + i3;
        try {
            if (i3 == 0) {
                throw new NumberFormatException("empty String");
            }
            try {
                char c7 = cArr[i2];
                if (c7 != '+') {
                    if (c7 != '-') {
                        i4 = i2;
                        z2 = false;
                        z3 = false;
                    } else {
                        z2 = true;
                    }
                    cArr2 = new char[i3];
                    i5 = 0;
                    z4 = false;
                    i6 = 0;
                    f2 = BitmapDescriptorFactory.HUE_RED;
                    while (i4 < i19) {
                        c6 = cArr[i4];
                        if (c6 == '0') {
                            if (c6 == '.') {
                                break;
                            }
                            if (!z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i18 = i4 - i2;
                            if (z3) {
                                i18--;
                            }
                            i6 = i18;
                            z4 = true;
                        } else {
                            i5++;
                        }
                        i4++;
                    }
                    i7 = 0;
                    i8 = 0;
                    while (i4 < i19) {
                        c4 = cArr[i4];
                        if (c4 >= '1' && c4 <= '9') {
                            cArr2[i7] = c4;
                            i7++;
                            c5 = '.';
                            i8 = 0;
                        } else if (c4 != '0') {
                            c5 = '.';
                            if (c4 != '.') {
                                break;
                            }
                            if (z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i17 = i4 - i2;
                            if (z3) {
                                i17--;
                            }
                            i6 = i17;
                            z4 = true;
                        } else {
                            cArr2[i7] = c4;
                            i8++;
                            i7++;
                            c5 = '.';
                        }
                        i4++;
                    }
                    i9 = i7 - i8;
                    if (i9 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5 || i5 != 0) {
                        if (z4) {
                            i10 = i6 - i5;
                        } else {
                            i10 = i9 + i8;
                        }
                        if (i4 < i19 || !((c2 = cArr[i4]) == 'e' || c2 == 'E')) {
                            z6 = z5;
                        } else {
                            int i20 = i4 + 1;
                            char c8 = cArr[i20];
                            if (c8 != '+') {
                                if (c8 != '-') {
                                    i12 = 1;
                                } else {
                                    i11 = -1;
                                }
                                i13 = i20;
                                i14 = 0;
                                z7 = false;
                                while (true) {
                                    if (i13 < i19) {
                                        z6 = z5;
                                        break;
                                    }
                                    if (i14 >= 214748364) {
                                        z7 = true;
                                    }
                                    i16 = i13 + 1;
                                    c3 = cArr[i13];
                                    z6 = z5;
                                    if (c3 < '0' || c3 > '9') {
                                        break;
                                    }
                                    i14 = (i14 * 10) + (c3 - '0');
                                    i13 = i16;
                                    z5 = z6;
                                }
                                i15 = i9 + 324 + i8;
                                if (!z7 || i14 > i15) {
                                    i10 = i12 * i15;
                                } else {
                                    i10 += i12 * i14;
                                }
                                if (i13 != i20) {
                                    i4 = i13;
                                }
                            } else {
                                i11 = 1;
                            }
                            i12 = i11;
                            i20 = i4 + 2;
                            i13 = i20;
                            i14 = 0;
                            z7 = false;
                            while (true) {
                                if (i13 < i19) {
                                    z6 = z5;
                                    break;
                                }
                                if (i14 >= 214748364) {
                                    z7 = true;
                                }
                                i16 = i13 + 1;
                                c3 = cArr[i13];
                                z6 = z5;
                                if (c3 < '0') {
                                    break;
                                }
                                break;
                                break;
                                i14 = (i14 * 10) + (c3 - '0');
                                i13 = i16;
                                z5 = z6;
                            }
                            i15 = i9 + 324 + i8;
                            if (z7) {
                                i10 = i12 * i15;
                            } else {
                                i10 = i12 * i15;
                            }
                            if (i13 != i20) {
                                i4 = i13;
                            }
                        }
                        if (i4 < i19 || i4 == i19 - 1) {
                            if (z6) {
                                return BitmapDescriptorFactory.HUE_RED;
                            }
                            return h(z2, i10, cArr2, i9);
                        }
                    }
                    wt.a("For input string: \"", new String(cArr, i2, i3), "\"");
                    return f2;
                }
                z2 = false;
                i4 = i2 + 1;
                z3 = true;
                cArr2 = new char[i3];
                i5 = 0;
                z4 = false;
                i6 = 0;
                f2 = BitmapDescriptorFactory.HUE_RED;
                while (i4 < i19) {
                    c6 = cArr[i4];
                    if (c6 == '0') {
                        if (c6 == '.') {
                            break;
                            break;
                        }
                        if (!z4) {
                            throw new NumberFormatException("multiple points");
                        }
                        i18 = i4 - i2;
                        if (z3) {
                            i18--;
                        }
                        i6 = i18;
                        z4 = true;
                    } else {
                        i5++;
                    }
                    i4++;
                }
                i7 = 0;
                i8 = 0;
                while (i4 < i19) {
                    c4 = cArr[i4];
                    if (c4 >= '1') {
                        if (c4 != '0') {
                            c5 = '.';
                            if (c4 != '.') {
                                break;
                                break;
                            }
                            if (z4) {
                                throw new NumberFormatException("multiple points");
                            }
                            i17 = i4 - i2;
                            if (z3) {
                                i17--;
                            }
                            i6 = i17;
                            z4 = true;
                        } else {
                            cArr2[i7] = c4;
                            i8++;
                            i7++;
                            c5 = '.';
                        }
                    } else if (c4 != '0') {
                        c5 = '.';
                        if (c4 != '.') {
                            break;
                            break;
                        }
                        if (z4) {
                            throw new NumberFormatException("multiple points");
                        }
                        i17 = i4 - i2;
                        if (z3) {
                            i17--;
                        }
                        i6 = i17;
                        z4 = true;
                    } else {
                        cArr2[i7] = c4;
                        i8++;
                        i7++;
                        c5 = '.';
                    }
                    i4++;
                }
                i9 = i7 - i8;
                if (i9 == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    if (z4) {
                        i10 = i6 - i5;
                    } else {
                        i10 = i9 + i8;
                    }
                    if (i4 < i19) {
                        z6 = z5;
                        if (i4 < i19) {
                        }
                        if (z6) {
                            return BitmapDescriptorFactory.HUE_RED;
                        }
                        return h(z2, i10, cArr2, i9);
                    }
                    z6 = z5;
                    if (i4 < i19) {
                    }
                    if (z6) {
                        return BitmapDescriptorFactory.HUE_RED;
                    }
                    return h(z2, i10, cArr2, i9);
                }
                if (z4) {
                    i10 = i6 - i5;
                } else {
                    i10 = i9 + i8;
                }
                if (i4 < i19) {
                    z6 = z5;
                    if (i4 < i19) {
                    }
                    if (z6) {
                        return BitmapDescriptorFactory.HUE_RED;
                    }
                    return h(z2, i10, cArr2, i9);
                }
                z6 = z5;
                if (i4 < i19) {
                }
                if (z6) {
                    return BitmapDescriptorFactory.HUE_RED;
                }
                return h(z2, i10, cArr2, i9);
            } catch (StringIndexOutOfBoundsException unused) {
                f2 = BitmapDescriptorFactory.HUE_RED;
            }
            wt.a("For input string: \"", new String(cArr, i2, i3), "\"");
            return f2;
        } catch (StringIndexOutOfBoundsException unused2) {
        }
    }

    public static long G(byte[] bArr, int i2, int i3) {
        switch (i3) {
            case 1:
                byte b2 = bArr[i2];
                if (b2 >= 48 && b2 <= 57) {
                    return b2 - Command.COMMAND_ANC_GAIN;
                }
                break;
            case 2:
                byte b3 = bArr[i2];
                byte b4 = bArr[i2 + 1];
                if (b3 >= 48 && b3 <= 57 && b4 >= 48 && b4 <= 57) {
                    return (((long) (b3 - Command.COMMAND_ANC_GAIN)) * 10) + ((long) (b4 - Command.COMMAND_ANC_GAIN));
                }
                break;
            case 3:
                byte b5 = bArr[i2];
                byte b6 = bArr[i2 + 1];
                byte b7 = bArr[i2 + 2];
                if (b5 >= 48 && b5 <= 57 && b6 >= 48 && b6 <= 57 && b7 >= 48 && b7 <= 57) {
                    return (((long) (b5 - Command.COMMAND_ANC_GAIN)) * 100) + ((long) ((b6 - Command.COMMAND_ANC_GAIN) * 10)) + ((long) (b7 - Command.COMMAND_ANC_GAIN));
                }
                break;
            case 4:
                byte b8 = bArr[i2];
                byte b9 = bArr[i2 + 1];
                byte b10 = bArr[i2 + 2];
                byte b11 = bArr[i2 + 3];
                if (b8 >= 48 && b8 <= 57 && b9 >= 48 && b9 <= 57 && b10 >= 48 && b10 <= 57 && b11 >= 48 && b11 <= 57) {
                    return (((long) (b8 - Command.COMMAND_ANC_GAIN)) * 1000) + ((long) ((b9 - Command.COMMAND_ANC_GAIN) * 100)) + ((long) ((b10 - Command.COMMAND_ANC_GAIN) * 10)) + ((long) (b11 - Command.COMMAND_ANC_GAIN));
                }
                break;
            case 5:
                byte b12 = bArr[i2];
                byte b13 = bArr[i2 + 1];
                byte b14 = bArr[i2 + 2];
                byte b15 = bArr[i2 + 3];
                byte b16 = bArr[i2 + 4];
                if (b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57 && b14 >= 48 && b14 <= 57 && b15 >= 48 && b15 <= 57 && b16 >= 48 && b16 <= 57) {
                    return (((long) (b12 - Command.COMMAND_ANC_GAIN)) * 10000) + ((long) ((b13 - Command.COMMAND_ANC_GAIN) * 1000)) + ((long) ((b14 - Command.COMMAND_ANC_GAIN) * 100)) + ((long) ((b15 - Command.COMMAND_ANC_GAIN) * 10)) + ((long) (b16 - Command.COMMAND_ANC_GAIN));
                }
                break;
            case 6:
                byte b17 = bArr[i2];
                byte b18 = bArr[i2 + 1];
                byte b19 = bArr[i2 + 2];
                byte b20 = bArr[i2 + 3];
                byte b21 = bArr[i2 + 4];
                byte b22 = bArr[i2 + 5];
                if (b17 >= 48 && b17 <= 57 && b18 >= 48 && b18 <= 57 && b19 >= 48 && b19 <= 57 && b20 >= 48 && b20 <= 57 && b21 >= 48 && b21 <= 57 && b22 >= 48 && b22 <= 57) {
                    return (((long) (b17 - Command.COMMAND_ANC_GAIN)) * 100000) + ((long) ((b18 - Command.COMMAND_ANC_GAIN) * 10000)) + ((long) ((b19 - Command.COMMAND_ANC_GAIN) * 1000)) + ((long) ((b20 - Command.COMMAND_ANC_GAIN) * 100)) + ((long) ((b21 - Command.COMMAND_ANC_GAIN) * 10)) + ((long) (b22 - Command.COMMAND_ANC_GAIN));
                }
                break;
            case 7:
                byte b23 = bArr[i2];
                byte b24 = bArr[i2 + 1];
                byte b25 = bArr[i2 + 2];
                byte b26 = bArr[i2 + 3];
                byte b27 = bArr[i2 + 4];
                byte b28 = bArr[i2 + 5];
                byte b29 = bArr[i2 + 6];
                if (b23 >= 48 && b23 <= 57 && b24 >= 48 && b24 <= 57 && b25 >= 48 && b25 <= 57 && b26 >= 48 && b26 <= 57 && b27 >= 48 && b27 <= 57 && b28 >= 48 && b28 <= 57 && b29 >= 48 && b29 <= 57) {
                    return (((long) (b23 - Command.COMMAND_ANC_GAIN)) * 1000000) + ((long) ((b24 - Command.COMMAND_ANC_GAIN) * 100000)) + ((long) ((b25 - Command.COMMAND_ANC_GAIN) * 10000)) + ((long) ((b26 - Command.COMMAND_ANC_GAIN) * 1000)) + ((long) ((b27 - Command.COMMAND_ANC_GAIN) * 100)) + ((long) ((b28 - Command.COMMAND_ANC_GAIN) * 10)) + ((long) (b29 - Command.COMMAND_ANC_GAIN));
                }
                break;
            case 8:
                byte b30 = bArr[i2];
                byte b31 = bArr[i2 + 1];
                byte b32 = bArr[i2 + 2];
                byte b33 = bArr[i2 + 3];
                byte b34 = bArr[i2 + 4];
                byte b35 = bArr[i2 + 5];
                byte b36 = bArr[i2 + 6];
                byte b37 = bArr[i2 + 7];
                if (b30 >= 48 && b30 <= 57 && b31 >= 48 && b31 <= 57 && b32 >= 48 && b32 <= 57 && b33 >= 48 && b33 <= 57 && b34 >= 48 && b34 <= 57 && b35 >= 48 && b35 <= 57 && b36 >= 48 && b36 <= 57 && b37 >= 48 && b37 <= 57) {
                    return (((long) (b30 - Command.COMMAND_ANC_GAIN)) * 10000000) + ((long) ((b31 - Command.COMMAND_ANC_GAIN) * wt3.CUSTOM_ERROR_CODE_BASE)) + ((long) ((b32 - Command.COMMAND_ANC_GAIN) * 100000)) + ((long) ((b33 - Command.COMMAND_ANC_GAIN) * 10000)) + ((long) ((b34 - Command.COMMAND_ANC_GAIN) * 1000)) + ((long) ((b35 - Command.COMMAND_ANC_GAIN) * 100)) + ((long) ((b36 - Command.COMMAND_ANC_GAIN) * 10)) + ((long) (b37 - Command.COMMAND_ANC_GAIN));
                }
                break;
        }
        return Long.parseLong(new String(bArr, i2, i3));
    }

    public static long H(char[] cArr, int i2, int i3) {
        switch (i3) {
            case 1:
                char c2 = cArr[i2];
                if (c2 >= '0' && c2 <= '9') {
                    return c2 - '0';
                }
                break;
            case 2:
                char c3 = cArr[i2];
                char c4 = cArr[i2 + 1];
                if (c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
                    return (((long) (c3 - '0')) * 10) + ((long) (c4 - '0'));
                }
                break;
            case 3:
                char c5 = cArr[i2];
                char c6 = cArr[i2 + 1];
                char c7 = cArr[i2 + 2];
                if (c5 >= '0' && c5 <= '9' && c6 >= '0' && c6 <= '9' && c7 >= '0' && c7 <= '9') {
                    return (((long) (c5 - '0')) * 100) + ((long) ((c6 - '0') * 10)) + ((long) (c7 - '0'));
                }
                break;
            case 4:
                char c8 = cArr[i2];
                char c9 = cArr[i2 + 1];
                char c10 = cArr[i2 + 2];
                char c11 = cArr[i2 + 3];
                if (c8 >= '0' && c8 <= '9' && c9 >= '0' && c9 <= '9' && c10 >= '0' && c10 <= '9' && c11 >= '0' && c11 <= '9') {
                    return (((long) (c8 - '0')) * 1000) + ((long) ((c9 - '0') * 100)) + ((long) ((c10 - '0') * 10)) + ((long) (c11 - '0'));
                }
                break;
            case 5:
                char c12 = cArr[i2];
                char c13 = cArr[i2 + 1];
                char c14 = cArr[i2 + 2];
                char c15 = cArr[i2 + 3];
                char c16 = cArr[i2 + 4];
                if (c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                    return (((long) (c12 - '0')) * 10000) + ((long) ((c13 - '0') * 1000)) + ((long) ((c14 - '0') * 100)) + ((long) ((c15 - '0') * 10)) + ((long) (c16 - '0'));
                }
                break;
            case 6:
                char c17 = cArr[i2];
                char c18 = cArr[i2 + 1];
                char c19 = cArr[i2 + 2];
                char c20 = cArr[i2 + 3];
                char c21 = cArr[i2 + 4];
                char c22 = cArr[i2 + 5];
                if (c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9' && c19 >= '0' && c19 <= '9' && c20 >= '0' && c20 <= '9' && c21 >= '0' && c21 <= '9' && c22 >= '0' && c22 <= '9') {
                    return (((long) (c17 - '0')) * 100000) + ((long) ((c18 - '0') * 10000)) + ((long) ((c19 - '0') * 1000)) + ((long) ((c20 - '0') * 100)) + ((long) ((c21 - '0') * 10)) + ((long) (c22 - '0'));
                }
                break;
            case 7:
                char c23 = cArr[i2];
                char c24 = cArr[i2 + 1];
                char c25 = cArr[i2 + 2];
                char c26 = cArr[i2 + 3];
                char c27 = cArr[i2 + 4];
                char c28 = cArr[i2 + 5];
                char c29 = cArr[i2 + 6];
                if (c23 >= '0' && c23 <= '9' && c24 >= '0' && c24 <= '9' && c25 >= '0' && c25 <= '9' && c26 >= '0' && c26 <= '9' && c27 >= '0' && c27 <= '9' && c28 >= '0' && c28 <= '9' && c29 >= '0' && c29 <= '9') {
                    return (((long) (c23 - '0')) * 1000000) + ((long) ((c24 - '0') * 100000)) + ((long) ((c25 - '0') * 10000)) + ((long) ((c26 - '0') * 1000)) + ((long) ((c27 - '0') * 100)) + ((long) ((c28 - '0') * 10)) + ((long) (c29 - '0'));
                }
                break;
            case 8:
                char c30 = cArr[i2];
                char c31 = cArr[i2 + 1];
                char c32 = cArr[i2 + 2];
                char c33 = cArr[i2 + 3];
                char c34 = cArr[i2 + 4];
                char c35 = cArr[i2 + 5];
                char c36 = cArr[i2 + 6];
                char c37 = cArr[i2 + 7];
                if (c30 >= '0' && c30 <= '9' && c31 >= '0' && c31 <= '9' && c32 >= '0' && c32 <= '9' && c33 >= '0' && c33 <= '9' && c34 >= '0' && c34 <= '9' && c35 >= '0' && c35 <= '9' && c36 >= '0' && c36 <= '9' && c37 >= '0' && c37 <= '9') {
                    return (((long) (c30 - '0')) * 10000000) + ((long) ((c31 - '0') * wt3.CUSTOM_ERROR_CODE_BASE)) + ((long) ((c32 - '0') * 100000)) + ((long) ((c33 - '0') * 10000)) + ((long) ((c34 - '0') * 1000)) + ((long) ((c35 - '0') * 100)) + ((long) ((c36 - '0') * 10)) + ((long) (c37 - '0'));
                }
                break;
        }
        return Long.parseLong(new String(cArr, i2, i3));
    }

    public static char[] I(byte[] bArr) {
        char[] cArr = new char[bArr.length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            cArr[i2] = (char) bArr[i2];
        }
        return cArr;
    }

    public static BigDecimal J(double d2) {
        byte[] bArr = new byte[24];
        return A(bArr, 0, d31.b(d2, bArr, 0, true));
    }

    public static BigDecimal K(float f2) {
        byte[] bArr = new byte[15];
        return A(bArr, 0, d31.d(f2, bArr, 0, true));
    }

    public static BigDecimal L(Object obj) {
        if (obj == null || (obj instanceof BigDecimal)) {
            return (BigDecimal) obj;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return BigDecimal.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            return (BigDecimal) a(obj, BigDecimal.class);
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return new BigDecimal(str);
    }

    public static BigDecimal M(String str) {
        Function function;
        if (str == null || str.isEmpty() || "null".equals(str)) {
            return null;
        }
        ToIntFunction toIntFunction = md2.y;
        if (toIntFunction == null || toIntFunction.applyAsInt(str) != md2.d.byteValue() || (function = md2.z) == null) {
            char[] cArrB = md2.b(str);
            return B(cArrB, 0, cArrB.length);
        }
        byte[] bArr = (byte[]) function.apply(str);
        return A(bArr, 0, bArr.length);
    }

    public static BigInteger N(Object obj) {
        if (obj == null || (obj instanceof BigInteger)) {
            return (BigInteger) obj;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            he2.a("can not cast to bigint");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return new BigInteger(str);
    }

    public static Boolean O(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Boolean.valueOf(Boolean.parseBoolean(str));
        }
        if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 1) {
                return Boolean.TRUE;
            }
            if (iIntValue == 0) {
                return Boolean.FALSE;
            }
        }
        he2.a("can not cast to boolean");
        return null;
    }

    public static boolean P(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return false;
            }
            return Boolean.parseBoolean(str);
        }
        if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 1) {
                return true;
            }
            if (iIntValue == 0) {
                return false;
            }
        }
        he2.a("can not cast to boolean");
        return false;
    }

    public static Byte Q(Object obj) {
        if (obj == null || (obj instanceof Byte)) {
            return (Byte) obj;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (!(obj instanceof String)) {
            he2.a("can not cast to byte");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Byte.valueOf(Byte.parseByte(str));
    }

    public static byte R(Object obj) {
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Byte) {
            return ((Byte) obj).byteValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        if (!(obj instanceof String)) {
            he2.a("can not cast to byte");
            return (byte) 0;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return (byte) 0;
        }
        return Byte.parseByte(str);
    }

    public static Date S(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Instant) {
            return new Date(((Instant) obj).toEpochMilli());
        }
        if (obj instanceof ZonedDateTime) {
            return new Date(((ZonedDateTime) obj).toInstant().toEpochMilli());
        }
        if (obj instanceof LocalDate) {
            return new Date(((LocalDate) obj).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
        }
        if (obj instanceof LocalDateTime) {
            return new Date(((LocalDateTime) obj).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        }
        if (obj instanceof String) {
            return bo0.u((String) obj);
        }
        if ((obj instanceof Long) || (obj instanceof Integer)) {
            return new Date(((Number) obj).longValue());
        }
        le2.a("can not cast to Date from ", obj.getClass());
        return null;
    }

    public static Double T(Object obj) {
        if (obj == null || (obj instanceof Double)) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            he2.a("can not cast to decimal");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(str));
    }

    public static double U(Object obj) {
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (!(obj instanceof String)) {
            he2.a("can not cast to decimal");
            return 0.0d;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return 0.0d;
        }
        return Double.parseDouble(str);
    }

    public static Float V(Object obj) {
        if (obj == null || (obj instanceof Float)) {
            return (Float) obj;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            he2.a("can not cast to decimal");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(str));
    }

    public static float W(Object obj) {
        if (obj == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return (str.isEmpty() || "null".equals(str)) ? BitmapDescriptorFactory.HUE_RED : Float.parseFloat(str);
        }
        he2.a("can not cast to decimal");
        return BitmapDescriptorFactory.HUE_RED;
    }

    public static Instant X(Object obj) {
        xf2 xf2VarG1;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Instant) {
            return (Instant) obj;
        }
        if (obj instanceof Date) {
            return ((Date) obj).toInstant();
        }
        if (obj instanceof ZonedDateTime) {
            return ((ZonedDateTime) obj).toInstant();
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Map) {
                return (Instant) ha3.p.createInstance((Map) obj, 0L);
            }
            le2.a("can not cast to Date from ", obj.getClass());
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        if (str.charAt(0) != '\"') {
            xf2VarG1 = xf2.g1("\"" + str + '\"');
        } else {
            xf2VarG1 = xf2.g1(str);
        }
        return (Instant) xf2VarG1.q1(Instant.class);
    }

    public static int Y(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String)) {
            he2.a("can not cast to decimal");
            return 0;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return 0;
        }
        return str.indexOf(46) != -1 ? new BigDecimal(str).intValueExact() : Integer.parseInt(str);
    }

    public static Integer Z(Object obj) {
        if (obj == null || (obj instanceof Integer)) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(str));
        }
        if ((obj instanceof Map) && ((Map) obj).isEmpty()) {
            return null;
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        he2.a("can not cast to integer");
        return null;
    }

    public static Object a(Object obj, Class cls) {
        return b(obj, cls, ce2.i());
    }

    public static Long a0(Object obj) {
        if (obj == null || (obj instanceof Long)) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            le2.a("can not cast to long, class ", obj.getClass());
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Long.valueOf(Long.parseLong(str));
    }

    public static Object b(Object obj, Class cls, hd3 hd3Var) {
        Function functionA;
        if (obj == null) {
            return null;
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        if (cls == Date.class) {
            return S(obj);
        }
        if (cls == Instant.class) {
            return X(obj);
        }
        if (cls == String.class) {
            return obj instanceof Character ? obj.toString() : td2.s(obj);
        }
        if (cls == AtomicInteger.class) {
            return new AtomicInteger(Y(obj));
        }
        if (cls == AtomicLong.class) {
            return new AtomicLong(b0(obj));
        }
        if (cls == AtomicBoolean.class) {
            return new AtomicBoolean(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Map) {
            return hd3Var.p(cls).createInstance((Map) obj, 0L);
        }
        Function functionT = hd3Var.t(obj.getClass(), cls);
        if (functionT != null) {
            return functionT.apply(obj);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            char cCharAt = str.trim().charAt(0);
            return ce2.i().p(cls).readObject((cCharAt == '\"' || cCharAt == '{' || cCharAt == '[') ? xf2.g1(str) : xf2.g1(td2.s(str)), null, null, 0L);
        }
        if (cls.isEnum() && (obj instanceof Integer)) {
            int iIntValue = ((Integer) obj).intValue();
            w63 w63VarP = ce2.i().p(cls);
            if (w63VarP instanceof x93) {
                return ((x93) w63VarP).d(iIntValue);
            }
            if (w63VarP instanceof w93) {
                return ((w93) w63VarP).c(iIntValue);
            }
        }
        if (obj instanceof Collection) {
            return hd3Var.p(cls).createInstance((Collection) obj);
        }
        String name = cls.getName();
        if ((obj instanceof Integer) || (obj instanceof Long)) {
            long jLongValue = ((Number) obj).longValue();
            if (name.equals("java.sql.Date")) {
                return rg2.b(jLongValue);
            }
            if (name.equals("java.sql.Time")) {
                return rg2.e(jLongValue);
            }
            if (name.equals("java.sql.Timestamp")) {
                return rg2.h(jLongValue);
            }
        }
        be3 be3VarH = ce2.j().h(obj.getClass());
        if ((be3VarH instanceof xh3) && (functionA = ((xh3) be3VarH).a()) != null) {
            Object objApply = functionA.apply(obj);
            if (cls.isInstance(objApply)) {
                return objApply;
            }
        }
        uf2.a("can not cast to ", name, ", from ", obj.getClass());
        return null;
    }

    public static long b0(Object obj) {
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (!(obj instanceof String)) {
            le2.a("can not cast to long from ", obj.getClass());
            return 0L;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return 0L;
        }
        return Long.parseLong(str);
    }

    public static Object c(Object obj, Type type) {
        hd3 hd3VarI = ce2.i();
        if (type instanceof Class) {
            return b(obj, (Class) type, hd3VarI);
        }
        if (obj instanceof Collection) {
            return hd3VarI.p(type).createInstance((Collection) obj);
        }
        return obj instanceof Map ? hd3VarI.p(type).createInstance((Map) obj, 0L) : td2.d(td2.s(obj), type);
    }

    public static Short c0(Object obj) {
        if (obj == null || (obj instanceof Short)) {
            return (Short) obj;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (!(obj instanceof String)) {
            he2.a("can not cast to byte");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Short.valueOf(Short.parseShort(str));
    }

    public static int d(Object obj, Object obj2) {
        Object bigDecimal;
        Object d2;
        if (obj.getClass() == obj2.getClass()) {
            return ((Comparable) obj).compareTo(obj2);
        }
        Class<?> cls = obj.getClass();
        Class<?> cls2 = obj2.getClass();
        if (cls == BigDecimal.class) {
            if (cls2 == Integer.class) {
                bigDecimal = new BigDecimal(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                bigDecimal = new BigDecimal(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                obj2 = BigDecimal.valueOf(((Float) obj2).floatValue());
            } else if (cls2 == Double.class) {
                obj2 = BigDecimal.valueOf(((Double) obj2).doubleValue());
            } else if (cls2 == BigInteger.class) {
                bigDecimal = new BigDecimal((BigInteger) obj2);
            }
            obj2 = bigDecimal;
        } else if (cls == BigInteger.class) {
            if (cls2 == Integer.class) {
                obj2 = BigInteger.valueOf(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                obj2 = BigInteger.valueOf(((Long) obj2).longValue());
            } else {
                if (cls2 == Float.class) {
                    obj2 = BigDecimal.valueOf(((Float) obj2).floatValue());
                    d2 = new BigDecimal((BigInteger) obj);
                } else if (cls2 == Double.class) {
                    obj2 = BigDecimal.valueOf(((Double) obj2).doubleValue());
                    d2 = new BigDecimal((BigInteger) obj);
                } else if (cls2 == BigDecimal.class) {
                    d2 = new BigDecimal((BigInteger) obj);
                }
                obj = d2;
            }
        } else if (cls == Long.class) {
            if (cls2 == Integer.class) {
                bigDecimal = new Long(((Integer) obj2).intValue());
            } else {
                if (cls2 == BigDecimal.class) {
                    d2 = new BigDecimal(((Long) obj).longValue());
                } else if (cls2 == Float.class) {
                    d2 = new Float(((Long) obj).longValue());
                } else if (cls2 == Double.class) {
                    d2 = new Double(((Long) obj).longValue());
                } else if (cls2 == BigInteger.class) {
                    obj = BigInteger.valueOf(((Long) obj).longValue());
                } else if (cls2 == String.class) {
                    obj = BigDecimal.valueOf(((Long) obj).longValue());
                    bigDecimal = new BigDecimal((String) obj2);
                }
                obj = d2;
            }
            obj2 = bigDecimal;
        } else if (cls == Integer.class) {
            if (cls2 == Long.class) {
                d2 = new Long(((Integer) obj).intValue());
            } else if (cls2 == BigDecimal.class) {
                d2 = new BigDecimal(((Integer) obj).intValue());
            } else if (cls2 == BigInteger.class) {
                obj = BigInteger.valueOf(((Integer) obj).intValue());
            } else if (cls2 == Float.class) {
                d2 = new Float(((Integer) obj).intValue());
            } else if (cls2 == Double.class) {
                d2 = new Double(((Integer) obj).intValue());
            } else if (cls2 == String.class) {
                obj = BigDecimal.valueOf(((Integer) obj).intValue());
                bigDecimal = new BigDecimal((String) obj2);
                obj2 = bigDecimal;
            }
            obj = d2;
        } else if (cls == Double.class) {
            if (cls2 == Integer.class) {
                bigDecimal = new Double(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                bigDecimal = new Double(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                bigDecimal = new Double(((Float) obj2).floatValue());
            } else if (cls2 == BigDecimal.class) {
                obj = BigDecimal.valueOf(((Double) obj).doubleValue());
            } else if (cls2 == String.class) {
                obj = BigDecimal.valueOf(((Double) obj).doubleValue());
                bigDecimal = new BigDecimal((String) obj2);
            } else if (cls2 == BigInteger.class) {
                obj = BigDecimal.valueOf(((Double) obj).doubleValue());
                bigDecimal = new BigDecimal((BigInteger) obj2);
            }
            obj2 = bigDecimal;
        } else if (cls == Float.class) {
            if (cls2 == Integer.class) {
                bigDecimal = new Float(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                bigDecimal = new Float(((Long) obj2).longValue());
            } else if (cls2 == Double.class) {
                d2 = new Double(((Float) obj).floatValue());
                obj = d2;
            } else if (cls2 == BigDecimal.class) {
                obj = BigDecimal.valueOf(((Float) obj).floatValue());
            } else if (cls2 == String.class) {
                obj = BigDecimal.valueOf(((Float) obj).floatValue());
                bigDecimal = new BigDecimal((String) obj2);
            } else if (cls2 == BigInteger.class) {
                obj = BigDecimal.valueOf(((Float) obj).floatValue());
                bigDecimal = new BigDecimal((BigInteger) obj2);
            }
            obj2 = bigDecimal;
        } else if (cls == String.class) {
            String str = (String) obj;
            if (cls2 == Integer.class) {
                NumberFormatException e2 = null;
                try {
                    obj = Integer.valueOf(Integer.parseInt(str));
                    e = null;
                } catch (NumberFormatException e3) {
                    e = e3;
                }
                if (e != null) {
                    try {
                        obj = Long.valueOf(Long.parseLong(str));
                        obj2 = Long.valueOf(((Integer) obj2).intValue());
                    } catch (NumberFormatException e4) {
                        e2 = e4;
                    }
                } else {
                    e2 = e;
                }
                if (e2 != null) {
                    obj = new BigDecimal(str);
                    obj2 = BigDecimal.valueOf(((Integer) obj2).intValue());
                }
            } else if (cls2 == Long.class) {
                obj = new BigDecimal(str);
                obj2 = BigDecimal.valueOf(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                obj = Float.valueOf(Float.parseFloat(str));
            } else if (cls2 == Double.class) {
                obj = Double.valueOf(Double.parseDouble(str));
            } else if (cls2 == BigInteger.class) {
                obj = new BigInteger(str);
            } else if (cls2 == BigDecimal.class) {
                obj = new BigDecimal(str);
            }
        }
        return ((Comparable) obj).compareTo(obj2);
    }

    public static short d0(Object obj) {
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Short) {
            return ((Short) obj).shortValue();
        }
        if (obj instanceof Number) {
            return (byte) ((Number) obj).shortValue();
        }
        if (!(obj instanceof String)) {
            he2.a("can not cast to byte");
            return (short) 0;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return (short) 0;
        }
        return Short.parseShort(str);
    }

    public static double e(int i2, long j2, int i3) {
        double d2;
        double dScalb;
        double d3;
        double d4;
        long jNumberOfLeadingZeros = ((long) (64 - Long.numberOfLeadingZeros(j2))) - ((long) Math.ceil(((double) i3) * 3.321928094887362d));
        if (jNumberOfLeadingZeros < -1076) {
            d3 = i2;
            d4 = 0.0d;
        } else {
            if (jNumberOfLeadingZeros <= 1025) {
                if (i3 < 0) {
                    d2 = i2;
                    dScalb = BigInteger.valueOf(j2).multiply(V[-i3]).doubleValue();
                } else if (i3 == 0) {
                    d2 = i2;
                    dScalb = j2;
                } else {
                    BigInteger bigIntegerValueOf = BigInteger.valueOf(j2);
                    int i4 = ((int) jNumberOfLeadingZeros) - 56;
                    BigInteger bigIntegerShiftLeft = V[i3];
                    if (i4 <= 0) {
                        bigIntegerValueOf = bigIntegerValueOf.shiftLeft(-i4);
                    } else {
                        bigIntegerShiftLeft = bigIntegerShiftLeft.shiftLeft(i4);
                    }
                    BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerValueOf.divideAndRemainder(bigIntegerShiftLeft);
                    long jLongValue = bigIntegerArrDivideAndRemainder[0].longValue();
                    int iSignum = bigIntegerArrDivideAndRemainder[1].signum();
                    int i5 = (-1076) - i4;
                    if (9 - Long.numberOfLeadingZeros(jLongValue) >= i5) {
                        return ((double) i2) * Math.scalb(((long) iSignum) | jLongValue, i4);
                    }
                    long jSignum = (jLongValue >> i5) | ((long) Long.signum(jLongValue & ((1 << i5) - 1))) | ((long) iSignum);
                    d2 = i2;
                    dScalb = Math.scalb(jSignum, -1076);
                }
                return d2 * dScalb;
            }
            d3 = i2;
            d4 = Double.POSITIVE_INFINITY;
        }
        return d3 * d4;
    }

    public static String e0(byte b2) {
        if (b2 >= 0) {
            String[] strArr = c55$c.a;
            if (b2 < strArr.length) {
                return strArr[b2];
            }
        }
        return new String(new byte[]{b2}, StandardCharsets.ISO_8859_1);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00cd A[PHI: r18
  0x00cd: PHI (r18v2 double) = (r18v0 double), (r18v4 double) binds: [B:85:0x0105, B:58:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    public static double f(boolean z2, int i2, char[] cArr, int i3) {
        double d2;
        long j2;
        int i4;
        int i5;
        td1 td1VarQ;
        boolean z3;
        int i6 = i3;
        int length = L.length - 1;
        int length2 = M.length;
        int iMin = Math.min(i6, 16);
        int i7 = cArr[0] - '0';
        int iMin2 = Math.min(iMin, 9);
        for (int i8 = 1; i8 < iMin2; i8++) {
            i7 = ((i7 * 10) + cArr[i8]) - 48;
        }
        long j3 = i7;
        while (iMin2 < iMin) {
            j3 = (j3 * 10) + ((long) (cArr[iMin2] - '0'));
            iMin2++;
        }
        double d3 = j3;
        int i9 = i2 - iMin;
        if (i6 <= 15) {
            if (i9 == 0 || d3 == 0.0d) {
                return z2 ? -d3 : d3;
            }
            if (i9 >= 0) {
                if (i9 <= length) {
                    double d4 = d3 * L[i9];
                    return z2 ? -d4 : d4;
                }
                int i10 = 15 - iMin;
                if (i9 <= length + i10) {
                    double[] dArr = L;
                    double d5 = d3 * dArr[i10] * dArr[i9 - i10];
                    return z2 ? -d5 : d5;
                }
            } else if (i9 >= (-length)) {
                double d6 = d3 / L[-i9];
                return z2 ? -d6 : d6;
            }
        }
        if (i9 > 0) {
            if (i2 > 309) {
                return z2 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
            }
            int i11 = i9 & 15;
            if (i11 != 0) {
                d3 *= L[i11];
            }
            int i12 = i9 >> 4;
            if (i12 != 0) {
                int i13 = 0;
                while (i12 > 1) {
                    if ((i12 & 1) != 0) {
                        d3 *= N[i13];
                    }
                    i13++;
                    i12 >>= 1;
                }
                double[] dArr2 = N;
                d2 = dArr2[i13] * d3;
                if (!Double.isInfinite(d2)) {
                    d3 = d2;
                } else {
                    if (Double.isInfinite((d3 / 2.0d) * dArr2[i13])) {
                        return z2 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
                    }
                    d3 = Double.MAX_VALUE;
                }
            }
        } else if (i9 < 0) {
            int i14 = -i9;
            if (i2 < -325) {
                return z2 ? -0.0d : 0.0d;
            }
            int i15 = i14 & 15;
            if (i15 != 0) {
                d3 /= L[i15];
            }
            int i16 = i14 >> 4;
            if (i16 != 0) {
                int i17 = 0;
                while (i16 > 1) {
                    if ((i16 & 1) != 0) {
                        d3 *= O[i17];
                    }
                    i17++;
                    i16 >>= 1;
                }
                double d7 = O[i17];
                d2 = d3 * d7;
                if (d2 != 0.0d) {
                    d3 = d2;
                } else {
                    if (d3 * 2.0d * d7 == 0.0d) {
                        return z2 ? -0.0d : 0.0d;
                    }
                    d3 = Double.MIN_VALUE;
                }
            }
        }
        double d8 = d3;
        if (i6 > 1100) {
            cArr[1100] = '1';
            i6 = AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR;
        }
        int i18 = i6;
        td1 td1Var = new td1(j3, cArr, iMin, i18);
        int i19 = i2 - i18;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d8);
        int iMax = Math.max(0, -i19);
        int iMax2 = Math.max(0, i19);
        td1 td1VarP = td1Var.p(iMax2, 0);
        td1VarP.i();
        td1 td1VarG = null;
        int i20 = 0;
        do {
            int i21 = (int) (jDoubleToRawLongBits >>> 52);
            long j4 = 4503599627370495L & jDoubleToRawLongBits;
            if (i21 > 0) {
                j2 = j4 | 4503599627370496L;
            } else {
                int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j4) - 11;
                j2 = j4 << iNumberOfLeadingZeros;
                i21 = 1 - iNumberOfLeadingZeros;
            }
            int i22 = i21 - 1023;
            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
            long j5 = j2 >>> iNumberOfTrailingZeros;
            int i23 = (i21 - 1075) + iNumberOfTrailingZeros;
            int i24 = 53 - iNumberOfTrailingZeros;
            if (i23 >= 0) {
                i5 = iMax + i23;
                i4 = iMax2;
            } else {
                i4 = iMax2 - i23;
                i5 = iMax;
            }
            int i25 = i22 <= -1023 ? i22 + iNumberOfTrailingZeros + 1023 : iNumberOfTrailingZeros + 1;
            int i26 = i5 + i25;
            int i27 = i4 + i25;
            int iMin3 = Math.min(i26, Math.min(i27, i5));
            int i28 = i27 - iMin3;
            int i29 = i5 - iMin3;
            td1 td1VarT = td1.t(j5, iMax, i26 - iMin3);
            if (td1VarG == null || i20 != i28) {
                td1VarG = td1VarP.g(i28);
                i20 = i28;
            }
            int iD = td1VarT.d(td1VarG);
            if (iD <= 0) {
                if (iD >= 0) {
                    break;
                }
                td1VarQ = td1VarG.q(td1VarT);
                z3 = false;
            } else {
                td1VarQ = td1VarT.f(td1VarG);
                if (i24 != 1 || i23 <= -1022 || (i29 = i29 - 1) >= 0) {
                    z3 = true;
                } else {
                    td1VarQ = td1VarQ.g(1);
                    z3 = true;
                    i29 = 0;
                }
            }
            int iE = td1VarQ.e(iMax, i29);
            if (iE < 0) {
                break;
            }
            if (iE == 0) {
                if ((jDoubleToRawLongBits & 1) == 0) {
                    break;
                }
                jDoubleToRawLongBits += z3 ? -1L : 1L;
                break;
            }
            jDoubleToRawLongBits += z3 ? -1L : 1L;
            if (jDoubleToRawLongBits == 0) {
                break;
            }
        } while (jDoubleToRawLongBits != 9218868437227405312L);
        if (z2) {
            jDoubleToRawLongBits |= Long.MIN_VALUE;
        }
        return Double.longBitsToDouble(jDoubleToRawLongBits);
    }

    public static String f0(byte b2, byte b3) {
        return (b2 < 32 || b2 > 126 || b3 < 32 || b3 > 126) ? new String(new byte[]{b2, b3}, StandardCharsets.ISO_8859_1) : c55$c.b[((b2 - 32) * 95) + (b3 - 32)];
    }

    public static float g(int i2, long j2, int i3) {
        float f2;
        float fScalb;
        long jNumberOfLeadingZeros = ((long) (64 - Long.numberOfLeadingZeros(j2))) - ((long) Math.ceil(((double) i3) * 3.321928094887362d));
        if (jNumberOfLeadingZeros < -151) {
            f2 = i2;
            fScalb = BitmapDescriptorFactory.HUE_RED;
        } else if (jNumberOfLeadingZeros > 129) {
            f2 = i2;
            fScalb = Float.POSITIVE_INFINITY;
        } else if (i3 < 0) {
            f2 = i2;
            fScalb = BigInteger.valueOf(j2).multiply(V[-i3]).floatValue();
        } else {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(j2);
            int i4 = ((int) jNumberOfLeadingZeros) - 27;
            BigInteger bigIntegerShiftLeft = V[i3];
            if (i4 <= 0) {
                bigIntegerValueOf = bigIntegerValueOf.shiftLeft(-i4);
            } else {
                bigIntegerShiftLeft = bigIntegerShiftLeft.shiftLeft(i4);
            }
            BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerValueOf.divideAndRemainder(bigIntegerShiftLeft);
            int iIntValue = bigIntegerArrDivideAndRemainder[0].intValue();
            int iSignum = bigIntegerArrDivideAndRemainder[1].signum();
            int i5 = (-151) - i4;
            if (6 - Integer.numberOfLeadingZeros(iIntValue) >= i5) {
                f2 = i2;
                fScalb = Math.scalb(iSignum | iIntValue, i4);
            } else {
                f2 = i2;
                fScalb = Math.scalb(iSignum | Integer.signum(((1 << i5) - 1) & iIntValue) | (iIntValue >> i5), -151);
            }
        }
        return f2 * fScalb;
    }

    public static String g0(char c2) {
        String[] strArr = c55$c.a;
        return c2 < strArr.length ? strArr[c2] : Character.toString(c2);
    }

    public static float h(boolean z2, int i2, char[] cArr, int i3) {
        int i4;
        int i5;
        int i6;
        td1 td1VarQ;
        boolean z3;
        int i7 = i3;
        int length = M.length - 1;
        int i8 = 8;
        int iMin = Math.min(i7, 8);
        int i9 = cArr[0] - '0';
        for (int i10 = 1; i10 < iMin; i10++) {
            i9 = ((i9 * 10) + cArr[i10]) - 48;
        }
        float f2 = i9;
        int i11 = i2 - iMin;
        if (i7 <= 7) {
            if (i11 == 0 || f2 == BitmapDescriptorFactory.HUE_RED) {
                return z2 ? -f2 : f2;
            }
            if (i11 >= 0) {
                if (i11 <= length) {
                    float f3 = f2 * M[i11];
                    return z2 ? -f3 : f3;
                }
                int i12 = 7 - iMin;
                if (i11 <= length + i12) {
                    float[] fArr = M;
                    float f4 = f2 * fArr[i12] * fArr[i11 - i12];
                    return z2 ? -f4 : f4;
                }
            } else if (i11 >= (-length)) {
                float f5 = f2 / M[-i11];
                return z2 ? -f5 : f5;
            }
        } else if (i2 >= i7 && i7 + i2 <= 15) {
            long j2 = i9;
            while (iMin < i7) {
                j2 = (j2 * 10) + ((long) (cArr[iMin] - '0'));
                iMin++;
            }
            float f6 = (float) (j2 * L[i2 - i7]);
            return z2 ? -f6 : f6;
        }
        double d2 = f2;
        if (i11 > 0) {
            if (i2 > 39) {
                return z2 ? Float.NEGATIVE_INFINITY : Float.POSITIVE_INFINITY;
            }
            int i13 = i11 & 15;
            if (i13 != 0) {
                d2 *= L[i13];
            }
            int i14 = i11 >> 4;
            if (i14 != 0) {
                int i15 = 0;
                while (i14 > 0) {
                    if ((i14 & 1) != 0) {
                        d2 *= N[i15];
                    }
                    i15++;
                    i14 >>= 1;
                }
            }
        } else if (i11 < 0) {
            int i16 = -i11;
            if (i2 < -46) {
                if (z2) {
                    return -0.0f;
                }
                return BitmapDescriptorFactory.HUE_RED;
            }
            int i17 = i16 & 15;
            if (i17 != 0) {
                d2 /= L[i17];
            }
            int i18 = i16 >> 4;
            if (i18 != 0) {
                int i19 = 0;
                while (i18 > 0) {
                    if ((i18 & 1) != 0) {
                        d2 *= O[i19];
                    }
                    i19++;
                    i18 >>= 1;
                }
            }
        }
        float fMax = Math.max(Float.MIN_VALUE, Math.min(Float.MAX_VALUE, (float) d2));
        if (i7 > 200) {
            cArr[200] = '1';
            i7 = 201;
        }
        int i20 = i7;
        td1 td1Var = new td1(i9, cArr, iMin, i20);
        int i21 = i2 - i20;
        int iFloatToRawIntBits = Float.floatToRawIntBits(fMax);
        int iMax = Math.max(0, -i21);
        int iMax2 = Math.max(0, i21);
        td1 td1VarP = td1Var.p(iMax2, 0);
        td1VarP.i();
        td1 td1VarG = null;
        int i22 = 0;
        while (true) {
            int i23 = iFloatToRawIntBits >>> 23;
            int i24 = 8388607 & iFloatToRawIntBits;
            if (i23 > 0) {
                i4 = i24 | 8388608;
            } else {
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i24) - i8;
                i4 = i24 << iNumberOfLeadingZeros;
                i23 = 1 - iNumberOfLeadingZeros;
            }
            int i25 = i23 - 127;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i4);
            int i26 = i4 >>> iNumberOfTrailingZeros;
            int i27 = (i23 - 150) + iNumberOfTrailingZeros;
            int i28 = 24 - iNumberOfTrailingZeros;
            if (i27 >= 0) {
                i6 = iMax + i27;
                i5 = iMax2;
            } else {
                i5 = iMax2 - i27;
                i6 = iMax;
            }
            int i29 = i25 <= -127 ? i25 + iNumberOfTrailingZeros + 127 : iNumberOfTrailingZeros + 1;
            int i30 = i6 + i29;
            int i31 = i5 + i29;
            int iMin2 = Math.min(i30, Math.min(i31, i6));
            int i32 = i31 - iMin2;
            int i33 = i6 - iMin2;
            td1 td1VarT = td1.t(i26, iMax, i30 - iMin2);
            if (td1VarG == null || i22 != i32) {
                td1VarG = td1VarP.g(i32);
                i22 = i32;
            }
            int iD = td1VarT.d(td1VarG);
            if (iD <= 0) {
                if (iD >= 0) {
                    break;
                }
                td1VarQ = td1VarG.q(td1VarT);
                z3 = false;
            } else {
                td1VarQ = td1VarT.f(td1VarG);
                if (i28 != 1 || i27 <= -126 || (i33 = i33 - 1) >= 0) {
                    z3 = true;
                } else {
                    td1VarQ = td1VarQ.g(1);
                    z3 = true;
                    i33 = 0;
                }
            }
            int iE = td1VarQ.e(iMax, i33);
            if (iE < 0) {
                break;
            }
            if (iE == 0) {
                if ((iFloatToRawIntBits & 1) == 0) {
                    break;
                }
                iFloatToRawIntBits += z3 ? -1 : 1;
                break;
            }
            iFloatToRawIntBits += z3 ? -1 : 1;
            if (iFloatToRawIntBits == 0 || iFloatToRawIntBits == 2139095040) {
                break;
            }
            i8 = 8;
        }
        if (z2) {
            iFloatToRawIntBits |= Integer.MIN_VALUE;
        }
        return Float.intBitsToFloat(iFloatToRawIntBits);
    }

    public static String h0(char c2, char c3) {
        return (c2 < ' ' || c2 > '~' || c3 < ' ' || c3 > '~') ? new String(new char[]{c2, c3}) : c55$c.b[((c2 - ' ') * 95) + (c3 - ' ')];
    }

    public static Class i(Class cls) {
        if (cls == Integer.TYPE) {
            return int[].class;
        }
        if (cls == Byte.TYPE) {
            return byte[].class;
        }
        if (cls == Short.TYPE) {
            return short[].class;
        }
        if (cls == Long.TYPE) {
            return long[].class;
        }
        if (cls == String.class) {
            return String[].class;
        }
        return cls == Object.class ? Object[].class : Array.newInstance((Class<?>) cls, 1).getClass();
    }

    public static boolean i0(String str) {
        return j0(str, 0);
    }

    public static Class j(Type type) {
        if (type == null) {
            return null;
        }
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return j(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            return type2 instanceof Class ? (Class) type2 : j(type2);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return j(upperBounds[0]);
            }
        }
        return type instanceof GenericArrayType ? i(j(((GenericArrayType) type).getGenericComponentType())) : Object.class;
    }

    public static boolean j0(String str, int i2) {
        int length;
        int length2;
        if (str != null && (length2 = (length = str.length()) - i2) >= 7 && length2 <= 25) {
            int i3 = i2;
            int i4 = 0;
            while (i2 < length) {
                char cCharAt = str.charAt(i2);
                if (cCharAt == '.' || i2 == length - 1) {
                    int i5 = cCharAt == '.' ? i2 : i2 + 1;
                    int i6 = i5 - i3;
                    if (i6 == 1) {
                        char cCharAt2 = str.charAt(i5 - 1);
                        if (cCharAt2 < '0' || cCharAt2 > '9') {
                            return false;
                        }
                    } else if (i6 == 2) {
                        char cCharAt3 = str.charAt(i5 - 2);
                        char cCharAt4 = str.charAt(i5 - 1);
                        if (cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
                            return false;
                        }
                    } else {
                        if (i6 != 3) {
                            return false;
                        }
                        char cCharAt5 = str.charAt(i5 - 3);
                        char cCharAt6 = str.charAt(i5 - 2);
                        char cCharAt7 = str.charAt(i5 - 1);
                        if (cCharAt5 < '0' || cCharAt5 > '2' || cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9' || ((cCharAt5 - '0') * 100) + ((cCharAt6 - '0') * 10) + (cCharAt7 - '0') > 255) {
                            return false;
                        }
                    }
                    if (cCharAt == '.') {
                        i4++;
                        i3 = i2 + 1;
                    }
                }
                i2++;
            }
            if (i4 == 3) {
                return true;
            }
        }
        return false;
    }

    public static Object k(Type type) {
        if (type == Integer.TYPE) {
            return 0;
        }
        if (type == Long.TYPE) {
            return 0L;
        }
        if (type == Float.TYPE) {
            return Float.valueOf(BitmapDescriptorFactory.HUE_RED);
        }
        if (type == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (type == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (type == Short.TYPE) {
            return (short) 0;
        }
        if (type == Byte.TYPE) {
            return (byte) 0;
        }
        if (type == Character.TYPE) {
            return (char) 0;
        }
        if (type == Optional.class) {
            return Optional.empty();
        }
        if (type == OptionalInt.class) {
            return OptionalInt.empty();
        }
        if (type == OptionalLong.class) {
            return OptionalLong.empty();
        }
        if (type == OptionalDouble.class) {
            return OptionalDouble.empty();
        }
        return null;
    }

    public static boolean k0(String str) {
        boolean z2;
        char c2;
        boolean z3 = false;
        if (str == null) {
            return false;
        }
        int length = str.length();
        int i2 = 2;
        if (length < 2 || length > 39) {
            return false;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '.') {
                if (j0(str, i4)) {
                    break;
                }
                return z3;
            }
            if (cCharAt == ':' || i3 == length - 1) {
                int i6 = cCharAt == ':' ? i3 : i3 + 1;
                int i7 = i6 - i4;
                if (i7 != 0) {
                    z2 = z3;
                    if (i7 == 1) {
                        char cCharAt2 = str.charAt(i6 - 1);
                        if ((cCharAt2 < '0' || cCharAt2 > '9') && ((cCharAt2 < 'A' || cCharAt2 > 'F') && (cCharAt2 < 'a' || cCharAt2 > 'f'))) {
                            return z2;
                        }
                    } else if (i7 == i2) {
                        char cCharAt3 = str.charAt(i6 - 2);
                        char cCharAt4 = str.charAt(i6 - 1);
                        if (((cCharAt3 < '0' || cCharAt3 > '9') && ((cCharAt3 < 'A' || cCharAt3 > 'F') && (cCharAt3 < 'a' || cCharAt3 > 'f'))) || ((cCharAt4 < '0' || cCharAt4 > '9') && ((cCharAt4 < 'A' || cCharAt4 > 'F') && (cCharAt4 < 'a' || cCharAt4 > 'f')))) {
                            return z2;
                        }
                    } else if (i7 == 3) {
                        char cCharAt5 = str.charAt(i6 - 3);
                        char cCharAt6 = str.charAt(i6 - 2);
                        char cCharAt7 = str.charAt(i6 - 1);
                        if (((cCharAt5 < '0' || cCharAt5 > '9') && ((cCharAt5 < 'A' || cCharAt5 > 'F') && (cCharAt5 < 'a' || cCharAt5 > 'f'))) || (((cCharAt6 < '0' || cCharAt6 > '9') && ((cCharAt6 < 'A' || cCharAt6 > 'F') && (cCharAt6 < 'a' || cCharAt6 > 'f'))) || ((cCharAt7 < '0' || cCharAt7 > '9') && ((cCharAt7 < 'A' || cCharAt7 > 'F') && (cCharAt7 < 'a' || cCharAt7 > 'f'))))) {
                            return z2;
                        }
                    } else {
                        if (i7 != 4) {
                            return z2;
                        }
                        char cCharAt8 = str.charAt(i6 - 4);
                        char cCharAt9 = str.charAt(i6 - 3);
                        char cCharAt10 = str.charAt(i6 - 2);
                        char cCharAt11 = str.charAt(i6 - 1);
                        if (((cCharAt8 < '0' || cCharAt8 > '9') && ((cCharAt8 < 'A' || cCharAt8 > 'F') && (cCharAt8 < 'a' || cCharAt8 > 'f'))) || (((cCharAt9 < '0' || cCharAt9 > '9') && ((cCharAt9 < 'A' || cCharAt9 > 'F') && (cCharAt9 < 'a' || cCharAt9 > 'f'))) || (((cCharAt10 < '0' || cCharAt10 > '9') && ((cCharAt10 < 'A' || cCharAt10 > 'F') && (cCharAt10 < 'a' || cCharAt10 > 'f'))) || ((cCharAt11 < '0' || cCharAt11 > '9') && ((cCharAt11 < 'A' || cCharAt11 > 'F') && (cCharAt11 < 'a' || cCharAt11 > 'f')))))) {
                            return z2;
                        }
                    }
                    c2 = ':';
                } else {
                    z2 = z3;
                    c2 = ':';
                }
                if (cCharAt == c2) {
                    i5++;
                    i4 = i3 + 1;
                }
            } else {
                z2 = z3;
            }
            i3++;
            z3 = z2;
            i2 = 2;
        }
        boolean z4 = z3;
        if (i5 <= 0 || i5 >= 8) {
            return z4;
        }
        return true;
    }

    public static Map l(Map map) {
        Field field;
        Class cls = a;
        if (cls != null && cls.isInstance(map) && (field = b) != null) {
            try {
                return (Map) field.get(map);
            } catch (IllegalAccessException unused) {
            }
        }
        return map;
    }

    public static Class m(String str) {
        return (Class) U.get(str);
    }

    public static Class n(Type type) {
        if (type == null) {
            return null;
        }
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return n(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            return type2 instanceof Class ? (Class) type2 : n(type2);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return n(upperBounds[0]);
            }
        }
        return type instanceof GenericArrayType ? i(j(((GenericArrayType) type).getGenericComponentType())) : Object.class;
    }

    public static String o(Class cls) {
        Map map = T;
        String str = (String) map.get(cls);
        if (str != null) {
            return str;
        }
        if (Proxy.isProxyClass(cls)) {
            Class<?>[] interfaces = cls.getInterfaces();
            if (interfaces.length > 0) {
                cls = interfaces[0];
            }
        }
        String typeName = cls.getTypeName();
        typeName.getClass();
        if (typeName.equals("com.alibaba.fastjson.JSONObject")) {
            map.putIfAbsent(cls, "JO1");
            return (String) map.get(cls);
        }
        if (typeName.equals("com.alibaba.fastjson.JSONArray")) {
            map.putIfAbsent(cls, "JA1");
            return (String) map.get(cls);
        }
        int iIndexOf = typeName.indexOf(36);
        if (iIndexOf != -1 && t(typeName.substring(iIndexOf + 1))) {
            Class superclass = cls.getSuperclass();
            if (Map.class.isAssignableFrom(superclass)) {
                return o(superclass);
            }
        }
        return typeName;
    }

    public static Type p(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return type;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        return (rawType == List.class && actualTypeArguments.length == 1 && actualTypeArguments[0] == String.class) ? k : type;
    }

    public static boolean q(Class cls) {
        if (!cls.isInterface()) {
            return false;
        }
        if (cls.getName().startsWith("java.util.function.")) {
            return true;
        }
        return cls.isAnnotationPresent(FunctionalInterface.class);
    }

    public static boolean r(BigInteger bigInteger) {
        return bigInteger.compareTo(H) >= 0 && bigInteger.compareTo(I) <= 0;
    }

    public static boolean s(BigInteger bigInteger) {
        return bigInteger.compareTo(J) >= 0 && bigInteger.compareTo(K) <= 0;
    }

    public static boolean t(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-' || cCharAt == '+') {
            if (str.length() == 1) {
                return false;
            }
        } else if (cCharAt < '0' || cCharAt > '9') {
            return false;
        }
        for (int i2 = 1; i2 < str.length(); i2++) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                return false;
            }
        }
        return true;
    }

    public static boolean u(BigDecimal bigDecimal) {
        int iScale = bigDecimal.scale();
        if (iScale == 0) {
            return true;
        }
        if (bigDecimal.precision() < 20) {
            long j2 = md2.i;
            if (j2 != -1) {
                long j3 = md2.a.getLong(bigDecimal, j2);
                switch (iScale) {
                    case 1:
                        return j3 % 10 == 0;
                    case 2:
                        return j3 % 100 == 0;
                    case 3:
                        return j3 % 1000 == 0;
                    case 4:
                        return j3 % 10000 == 0;
                    case 5:
                        return j3 % 100000 == 0;
                    case 6:
                        return j3 % 1000000 == 0;
                    case 7:
                        return j3 % 10000000 == 0;
                    case 8:
                        return j3 % 100000000 == 0;
                    case 9:
                        return j3 % 1000000000 == 0;
                }
            }
        }
        return bigDecimal.stripTrailingZeros().scale() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x003c  */
    /* JADX WARN: Code duplicated, block: B:37:0x005c  */
    /* JADX WARN: Code duplicated, block: B:39:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0061  */
    /* JADX WARN: Code duplicated, block: B:51:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0081  */
    /* JADX WARN: Code duplicated, block: B:62:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0092  */
    /* JADX WARN: Code duplicated, block: B:66:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x009e  */
    /* JADX WARN: Code duplicated, block: B:69:0x00a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:73:0x00b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x00b8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static boolean v(String str) {
        int i2;
        int length;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        char cCharAt;
        char cCharAt2;
        int i4;
        char cCharAt3;
        if (str != null && !str.isEmpty()) {
            char cCharAt4 = str.charAt(0);
            if (cCharAt4 != '-' && cCharAt4 != '+') {
                if (cCharAt4 != '.') {
                    i2 = 0;
                } else if (str.length() == 1) {
                    return false;
                }
                length = str.length();
                if (cCharAt4 == '.') {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && cCharAt4 >= '0' && cCharAt4 <= '9') {
                    while (i2 < length) {
                        int i5 = i2 + 1;
                        char cCharAt5 = str.charAt(i2);
                        if (cCharAt5 < '0' || cCharAt5 > '9') {
                            i2 = i5;
                            cCharAt4 = cCharAt5;
                            z3 = true;
                        } else {
                            i2 = i5;
                        }
                    }
                    return true;
                }
                z3 = false;
                if (cCharAt4 == '.') {
                    z4 = false;
                } else {
                    if (i2 < length) {
                        return true;
                    }
                    i4 = i2 + 1;
                    cCharAt3 = str.charAt(i2);
                    if (cCharAt3 < '0' && cCharAt3 <= '9') {
                        while (i4 < length) {
                            i2 = i4 + 1;
                            cCharAt4 = str.charAt(i4);
                            if (cCharAt4 >= '0' && cCharAt4 <= '9') {
                                i4 = i2;
                            }
                        }
                        return true;
                    }
                    i2 = i4;
                    cCharAt4 = cCharAt3;
                    z4 = true;
                }
                if (z3 && !z4) {
                    return false;
                }
                if (cCharAt4 != 'e' || cCharAt4 == 'E') {
                    if (i2 == length) {
                        return true;
                    }
                    i3 = i2 + 1;
                    cCharAt = str.charAt(i2);
                    if (cCharAt != '+' || cCharAt == '-') {
                        if (i3 < length) {
                            cCharAt = str.charAt(i3);
                            i3 = i2 + 2;
                        }
                    }
                    if (cCharAt >= '0' && cCharAt <= '9') {
                        while (i3 < length) {
                            int i6 = i3 + 1;
                            cCharAt2 = str.charAt(i3);
                            if (cCharAt2 < '0' && cCharAt2 <= '9') {
                                i3 = i6;
                            }
                        }
                        return true;
                    }
                }
                return false;
            }
            if (str.length() == 1) {
                return false;
            }
            cCharAt4 = str.charAt(1);
            i2 = 1;
            length = str.length();
            if (cCharAt4 == '.') {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (cCharAt4 == '.') {
                z4 = false;
            } else {
                if (i2 < length) {
                    return true;
                }
                i4 = i2 + 1;
                cCharAt3 = str.charAt(i2);
                if (cCharAt3 < '0') {
                    i2 = i4;
                    cCharAt4 = cCharAt3;
                } else {
                    i2 = i4;
                    cCharAt4 = cCharAt3;
                }
                z4 = true;
            }
            if (z3) {
            }
            if (cCharAt4 != 'e') {
            }
            if (i2 == length) {
                return true;
            }
            i3 = i2 + 1;
            cCharAt = str.charAt(i2);
            if (cCharAt != '+') {
                if (i3 < length) {
                    cCharAt = str.charAt(i3);
                    i3 = i2 + 2;
                    if (cCharAt >= '0') {
                        while (i3 < length) {
                            int i7 = i3 + 1;
                            cCharAt2 = str.charAt(i3);
                            if (cCharAt2 < '0') {
                            }
                            return false;
                        }
                        return true;
                    }
                }
            } else if (i3 < length) {
                cCharAt = str.charAt(i3);
                i3 = i2 + 2;
                if (cCharAt >= '0') {
                    while (i3 < length) {
                        int i8 = i3 + 1;
                        cCharAt2 = str.charAt(i3);
                        if (cCharAt2 < '0') {
                        }
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean w(Class cls) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            String name = cls2.getName();
            if (name.equals("javassist.util.proxy.ProxyObject") || name.equals("org.springframework.cglib.proxy.Factory") || name.equals("org.springframework.context.annotation.ConfigurationClassEnhancer$EnhancedConfiguration") || name.equals("org.mockito.cglib.proxy.Factory") || name.equals("org.apache.ibatis.javassist.util.proxy.ProxyObject") || name.equals("net.sf.cglib.proxy.Factory") || name.equals("org.hibernate.proxy.HibernateProxy")) {
                return true;
            }
        }
        return false;
    }

    public static boolean x(String str) {
        if (str == null) {
            return false;
        }
        if (str.length() == 32) {
            for (int i2 = 0; i2 < 32; i2++) {
                char cCharAt = str.charAt(i2);
                if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'A' || cCharAt > 'F') && (cCharAt < 'a' || cCharAt > 'f'))) {
                    return false;
                }
            }
            return true;
        }
        if (str.length() != 36) {
            return false;
        }
        for (int i3 = 0; i3 < 36; i3++) {
            char cCharAt2 = str.charAt(i3);
            if (i3 == 8 || i3 == 13 || i3 == 18 || i3 == 23) {
                if (cCharAt2 != '-') {
                    return false;
                }
            } else if ((cCharAt2 < '0' || cCharAt2 > '9') && ((cCharAt2 < 'A' || cCharAt2 > 'F') && (cCharAt2 < 'a' || cCharAt2 > 'f'))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Class y(String str) {
        if (str.length() >= 192) {
            return null;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2073921873:
                if (str.equals("java.util.OptionalInt")) {
                    b2 = 0;
                }
                break;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    b2 = 1;
                }
                break;
            case -2010664371:
                if (str.equals("java.io.IOException")) {
                    b2 = 2;
                }
                break;
            case -1939501217:
                if (str.equals("Object")) {
                    b2 = 3;
                }
                break;
            case -1932803762:
                if (str.equals("HashMap")) {
                    b2 = 4;
                }
                break;
            case -1932797868:
                if (str.equals("HashSet")) {
                    b2 = 5;
                }
                break;
            case -1899270121:
                if (str.equals("java.util.LinkedList")) {
                    b2 = 6;
                }
                break;
            case -1808118735:
                if (str.equals("String")) {
                    b2 = 7;
                }
                break;
            case -1671476816:
                if (str.equals("ConcurrentLinkedDeque")) {
                    b2 = 8;
                }
                break;
            case -1659005919:
                if (str.equals("ConcurrentLinkedQueue")) {
                    b2 = 9;
                }
                break;
            case -1418007307:
                if (str.equals("LinkedHashMap")) {
                    b2 = 10;
                }
                break;
            case -1418001413:
                if (str.equals("LinkedHashSet")) {
                    b2 = Command.INFO_AUTO_ANSWER;
                }
                break;
            case -1402722386:
                if (str.equals("java.util.HashMap")) {
                    b2 = 12;
                }
                break;
            case -1402716492:
                if (str.equals("java.util.HashSet")) {
                    b2 = Command.INFO_IS_TWS;
                }
                break;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    b2 = 14;
                }
                break;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    b2 = 15;
                }
                break;
            case -1374008726:
                if (str.equals("byte[]")) {
                    b2 = Command.INFO_FW_CHECKSUM;
                }
                break;
            case -1361632968:
                if (str.equals("char[]")) {
                    b2 = 17;
                }
                break;
            case -1325958191:
                if (str.equals("double")) {
                    b2 = 18;
                }
                break;
            case -1114099497:
                if (str.equals("java.util.ArrayList")) {
                    b2 = Command.INFO_ANC_GAIN_NUM;
                }
                break;
            case -1097129250:
                if (str.equals("long[]")) {
                    b2 = Command.INFO_TRANSPARENCY_GAIN_NUM;
                }
                break;
            case -1074506598:
                if (str.equals("java.util.Collections$SingletonList")) {
                    b2 = Command.INFO_ALL_EQ_SETTINGS;
                }
                break;
            case -958795145:
                if (str.equals("LinkedList")) {
                    b2 = 22;
                }
                break;
            case -766441794:
                if (str.equals("float[]")) {
                    b2 = Command.INFO_PRODUCT_COLOR;
                }
                break;
            case -761719520:
                if (str.equals("java.util.Optional")) {
                    b2 = 24;
                }
                break;
            case -530663260:
                if (str.equals("java.lang.Class")) {
                    b2 = 25;
                }
                break;
            case -413661986:
                if (str.equals("java.util.Collections$EmptyMap")) {
                    b2 = 26;
                }
                break;
            case -413656092:
                if (str.equals("java.util.Collections$EmptySet")) {
                    b2 = Command.NOTIFICATION_MULTIPOINT_EVENT;
                }
                break;
            case -113680546:
                if (str.equals("Calendar")) {
                    b2 = 28;
                }
                break;
            case 65:
                if (str.equals("A")) {
                    b2 = Command.INFO_ANC_FADE_STATUS;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    b2 = 30;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    b2 = Command.INFO_BASS_ENGINE_VALUE;
                }
                break;
            case 68:
                if (str.equals("D")) {
                    b2 = 32;
                }
                break;
            case 70:
                if (str.equals("F")) {
                    b2 = 33;
                }
                break;
            case 73:
                if (str.equals("I")) {
                    b2 = 34;
                }
                break;
            case 74:
                if (str.equals("J")) {
                    b2 = Command.COMMAND_AUTO_SHUTDOWN;
                }
                break;
            case 77:
                if (str.equals("M")) {
                    b2 = Command.COMMAND_FACTORY_RESET;
                }
                break;
            case 79:
                if (str.equals("O")) {
                    b2 = Command.COMMAND_WORK_MODE;
                }
                break;
            case 83:
                if (str.equals("S")) {
                    b2 = Command.COMMAND_IN_EAR_DETECT;
                }
                break;
            case 90:
                if (str.equals("Z")) {
                    b2 = Command.COMMAND_DEVICE_INFO;
                }
                break;
            case 2421:
                if (str.equals("LA")) {
                    b2 = Command.COMMAND_NOTIFY;
                }
                break;
            case 2433:
                if (str.equals("LM")) {
                    b2 = Command.COMMAND_LANGUAGE;
                }
                break;
            case 2887:
                if (str.equals("[B")) {
                    b2 = Command.COMMAND_FIND_DEVICE;
                }
                break;
            case 2888:
                if (str.equals("[C")) {
                    b2 = Command.COMMAND_AUTO_ANSWER;
                }
                break;
            case 2889:
                if (str.equals("[D")) {
                    b2 = Command.COMMAND_ANC_MODE;
                }
                break;
            case 2891:
                if (str.equals("[F")) {
                    b2 = Command.COMMAND_BLUETOOTH_NAME;
                }
                break;
            case 2894:
                if (str.equals("[I")) {
                    b2 = Command.COMMAND_LED_MODE;
                }
                break;
            case 2895:
                if (str.equals("[J")) {
                    b2 = Command.COMMAND_CLEAR_PAIR_RECORD;
                }
                break;
            case 2900:
                if (str.equals("[O")) {
                    b2 = Command.COMMAND_ANC_GAIN;
                }
                break;
            case 2904:
                if (str.equals("[S")) {
                    b2 = Command.COMMAND_TRANSPARENCY_GAIN;
                }
                break;
            case 2911:
                if (str.equals("[Z")) {
                    b2 = 50;
                }
                break;
            case 73612:
                if (str.equals("JO1")) {
                    b2 = Command.COMMAND_MULTIPOINT;
                }
                break;
            case 77116:
                if (str.equals("Map")) {
                    b2 = Command.COMMAND_VOICE_RECOGNITION;
                }
                break;
            case 83010:
                if (str.equals("Set")) {
                    b2 = Command.COMMAND_ANC;
                }
                break;
            case 104431:
                if (str.equals("int")) {
                    b2 = Command.COMMAND_BASS_ENGINE;
                }
                break;
            case 2122702:
                if (str.equals("Date")) {
                    b2 = Command.COMMAND_LE_AUDIO_BIS_STATUS;
                }
                break;
            case 2368702:
                if (str.equals("List")) {
                    b2 = Command.COMMAND_LE_AUDIO_BIS_SELECT;
                }
                break;
            case 2616251:
                if (str.equals("UUID")) {
                    b2 = 57;
                }
                break;
            case 3039496:
                if (str.equals("byte")) {
                    b2 = 58;
                }
                break;
            case 3052374:
                if (str.equals("char")) {
                    b2 = 59;
                }
                break;
            case 3327612:
                if (str.equals("long")) {
                    b2 = Command.COMMAND_RECORD_STATE;
                }
                break;
            case 61358428:
                if (str.equals("java.util.Collections$EmptyList")) {
                    b2 = 61;
                }
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    b2 = 62;
                }
                break;
            case 65821278:
                if (str.equals("java.util.List")) {
                    b2 = Command.COMMAND_GESTURE_DISABLED;
                }
                break;
            case 97526364:
                if (str.equals("float")) {
                    b2 = Command.COMMAND_GESTURE_SPECIFIC_SCENE;
                }
                break;
            case 100361105:
                if (str.equals("int[]")) {
                    b2 = Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT;
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    b2 = 66;
                }
                break;
            case 133021628:
                if (str.equals("java.util.OptionalLong")) {
                    b2 = 67;
                }
                break;
            case 179563853:
                if (str.equals("java.util.Arrays$ArrayList")) {
                    b2 = 68;
                }
                break;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    b2 = 69;
                }
                break;
            case 578806391:
                if (str.equals("ArrayList")) {
                    b2 = 70;
                }
                break;
            case 600988612:
                if (str.equals("TreeSet")) {
                    b2 = 71;
                }
                break;
            case 889669201:
                if (str.equals("java.util.Collections$UnmodifiableRandomAccessList")) {
                    b2 = 72;
                }
                break;
            case 935176422:
                if (str.equals("java.util.Collections$SingletonSet")) {
                    b2 = 73;
                }
                break;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    b2 = 74;
                }
                break;
            case 1131069988:
                if (str.equals("java.util.TreeSet")) {
                    b2 = 75;
                }
                break;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    b2 = 76;
                }
                break;
            case 1258621781:
                if (str.equals("java.util.LinkedHashMap")) {
                    b2 = 77;
                }
                break;
            case 1258627675:
                if (str.equals("java.util.LinkedHashSet")) {
                    b2 = 78;
                }
                break;
            case 1359468275:
                if (str.equals("double[]")) {
                    b2 = 79;
                }
                break;
            case 1372295063:
                if (str.equals("ConcurrentHashMap")) {
                    b2 = 80;
                }
                break;
            case 1645304908:
                if (str.equals("[String")) {
                    b2 = 81;
                }
                break;
            case 1752376903:
                if (str.equals("JSONObject")) {
                    b2 = 82;
                }
                break;
            case 2058423690:
                if (str.equals("boolean[]")) {
                    b2 = 83;
                }
                break;
            case 2067161310:
                if (str.equals("short[]")) {
                    b2 = 84;
                }
                break;
        }
        switch (b2) {
            case 0:
                return OptionalInt.class;
            case 1:
                return Integer.class;
            case 2:
                return IOException.class;
            case 3:
            case 37:
            case 74:
                return Object.class;
            case 4:
            case 12:
            case 36:
                return HashMap.class;
            case 5:
            case 13:
                return HashSet.class;
            case 6:
            case JSONToken.TREE_SET /* 22 */:
            case 40:
                return LinkedList.class;
            case 7:
            case 76:
                return String.class;
            case 8:
                return ConcurrentLinkedDeque.class;
            case 9:
                return ConcurrentLinkedQueue.class;
            case 10:
            case 41:
            case 77:
                return LinkedHashMap.class;
            case 11:
            case 78:
                return LinkedHashSet.class;
            case 14:
            case 52:
                return Map.class;
            case 15:
            case 53:
                return Set.class;
            case 16:
            case 42:
                return byte[].class;
            case 17:
            case 43:
                return char[].class;
            case 18:
            case 32:
                return Double.TYPE;
            case 19:
            case 29:
            case 70:
                return ArrayList.class;
            case 20:
            case 47:
                return long[].class;
            case JSONToken.SET /* 21 */:
                return e;
            case JSONToken.UNDEFINED /* 23 */:
            case 45:
                return float[].class;
            case JSONToken.SEMI /* 24 */:
                return Optional.class;
            case JSONToken.DOT /* 25 */:
                return Class.class;
            case JSONToken.HEX /* 26 */:
                return Collections.EMPTY_MAP.getClass();
            case 27:
                return Collections.EMPTY_SET.getClass();
            case 28:
                return Calendar.class;
            case 30:
            case 58:
                return Byte.TYPE;
            case 31:
            case 59:
                return Character.TYPE;
            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
            case 64:
                return Float.TYPE;
            case 34:
            case 54:
                return Integer.TYPE;
            case 35:
            case 60:
                return Long.TYPE;
            case 38:
            case 66:
                return Short.TYPE;
            case 39:
            case 62:
                return Boolean.TYPE;
            case 44:
            case 79:
                return double[].class;
            case 46:
            case 65:
                return int[].class;
            case 48:
                return Object[].class;
            case 49:
            case 84:
                return short[].class;
            case 50:
            case 83:
                return boolean[].class;
            case 51:
                str = "com.alibaba.fastjson.JSONObject";
                break;
            case 55:
                return Date.class;
            case 56:
            case 63:
                return List.class;
            case 57:
                return UUID.class;
            case 61:
                return Collections.EMPTY_LIST.getClass();
            case 67:
                return OptionalLong.class;
            case 68:
                return Arrays.asList(1).getClass();
            case 69:
                return Long.class;
            case 71:
            case 75:
                return TreeSet.class;
            case 72:
                return g;
            case 73:
                return d;
            case 80:
                return ConcurrentHashMap.class;
            case 81:
                return String[].class;
            case 82:
                return ie2.class;
        }
        Class cls = (Class) U.get(str);
        if (cls != null) {
            return cls;
        }
        if (str.startsWith("java.util.ImmutableCollections$")) {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException unused) {
                return g;
            }
        }
        if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
            str = str.substring(1, str.length() - 1);
        }
        if (str.charAt(0) == '[' || str.endsWith("[]")) {
            Class clsY = y(str.charAt(0) == '[' ? str.substring(1) : str.substring(0, str.length() - 2));
            if (clsY != null) {
                return Array.newInstance((Class<?>) clsY, 0).getClass();
            }
            he2.a("load class error ".concat(str));
            return null;
        }
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                return contextClassLoader.loadClass(str);
            } catch (ClassNotFoundException unused2) {
            }
        }
        try {
            try {
                return td2.class.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException unused3) {
                return Class.forName(str);
            }
        } catch (ClassNotFoundException unused4) {
            return null;
        }
    }

    public static Object z(Class cls, ie2 ie2Var) {
        MethodHandle methodHandleFindStatic = Q;
        if (methodHandleFindStatic == null) {
            try {
                Class<?> cls2 = Class.forName("java.lang.reflect.Proxy");
                methodHandleFindStatic = md2.e(cls2).findStatic(cls2, "newProxyInstance", MethodType.methodType(Object.class, ClassLoader.class, Class[].class, InvocationHandler.class));
                Q = methodHandleFindStatic;
            } catch (Throwable unused) {
                P = true;
            }
        }
        try {
            return (Object) methodHandleFindStatic.invokeExact(cls.getClassLoader(), new Class[]{cls}, ie2Var);
        } catch (Throwable th) {
            b55.a("create proxy error : ", cls, th);
            return null;
        }
    }
}
