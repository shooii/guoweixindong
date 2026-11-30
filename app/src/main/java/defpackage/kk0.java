package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class kk0 implements xf2$a {
    final long[] acceptHashCodes;
    final Map<Long, Class> classCache;
    final ConcurrentMap<Integer, ConcurrentHashMap<Long, Class>> tclHashCaches;

    public kk0(boolean z, String... strArr) {
        this.tclHashCaches = new ConcurrentHashMap();
        this.classCache = new ConcurrentHashMap(16, 0.75f, 1);
        HashSet<String> hashSet = new HashSet();
        if (z) {
            Class[] clsArr = {Object.class, Byte.TYPE, Byte.class, Short.TYPE, Short.class, Integer.TYPE, Integer.class, Long.TYPE, Long.class, Float.TYPE, Float.class, Double.TYPE, Double.class, Number.class, BigInteger.class, BigDecimal.class, AtomicInteger.class, AtomicLong.class, AtomicBoolean.class, AtomicIntegerArray.class, AtomicLongArray.class, AtomicReference.class, Boolean.TYPE, Boolean.class, Character.TYPE, Character.class, String.class, UUID.class, Currency.class, BitSet.class, EnumSet.class, EnumSet.noneOf(TimeUnit.class).getClass(), Date.class, Calendar.class, LocalTime.class, LocalDate.class, LocalDateTime.class, Instant.class, SimpleDateFormat.class, DateTimeFormatter.class, TimeUnit.class, Set.class, HashSet.class, LinkedHashSet.class, TreeSet.class, List.class, ArrayList.class, LinkedList.class, ConcurrentLinkedQueue.class, ConcurrentSkipListSet.class, CopyOnWriteArrayList.class, Collections.EMPTY_LIST.getClass(), Collections.EMPTY_MAP.getClass(), c55.d, c55.e, c55.f, c55.g, c55.h, c55.i, c55.j, Collections.unmodifiableMap(new HashMap()).getClass(), Collections.unmodifiableNavigableMap(new TreeMap()).getClass(), Collections.unmodifiableSortedMap(new TreeMap()).getClass(), Arrays.asList(new Object[0]).getClass(), Map.class, HashMap.class, Hashtable.class, TreeMap.class, LinkedHashMap.class, WeakHashMap.class, IdentityHashMap.class, ConcurrentMap.class, ConcurrentHashMap.class, ConcurrentSkipListMap.class, Exception.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, RuntimeException.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class};
            for (int i = 0; i < 103; i++) {
                hashSet.add(c55.o(clsArr[i]));
            }
            hashSet.addAll(Arrays.asList("javax.validation.ValidationException", "javax.validation.NoProviderFoundException"));
        }
        for (String str : strArr) {
            if (str != null && !str.isEmpty()) {
                Class clsM = c55.m(str);
                hashSet.add(clsM != null ? c55.o(clsM) : str);
            }
        }
        int size = hashSet.size();
        long[] jArrCopyOf = new long[size];
        int i2 = 0;
        for (String str2 : hashSet) {
            long j = -3750763034362895579L;
            for (int i3 = 0; i3 < str2.length(); i3++) {
                char cCharAt = str2.charAt(i3);
                if (cCharAt == '$') {
                    cCharAt = '.';
                }
                j = (j ^ ((long) cCharAt)) * 1099511628211L;
            }
            jArrCopyOf[i2] = j;
            i2++;
        }
        jArrCopyOf = i2 != size ? Arrays.copyOf(jArrCopyOf, i2) : jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.acceptHashCodes = jArrCopyOf;
    }

    public static String[] names(Collection<Class> collection) {
        HashSet hashSet = new HashSet();
        for (Class cls : collection) {
            if (cls != null) {
                hashSet.add(c55.o(cls));
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    @Override // defpackage.xf2$a
    public Class<?> apply(String str, Class<?> cls, long j) {
        long j2;
        Class<?> clsH;
        if ("O".equals(str)) {
            str = "Object";
        }
        int length = str.length();
        long j3 = -3750763034362895579L;
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '$') {
                cCharAt = '.';
            }
            long j4 = (j3 ^ ((long) cCharAt)) * 1099511628211L;
            if (Arrays.binarySearch(this.acceptHashCodes, j4) >= 0) {
                long jA = wq1.a(str);
                Class<?> clsApply = apply(jA, cls, j);
                if (clsApply == null && (clsApply = c55.y(str)) != null && (clsH = h(jA, clsApply)) != null) {
                    clsApply = clsH;
                }
                if (clsApply != null) {
                    return clsApply;
                }
            }
            i++;
            j3 = j4;
        }
        long jA2 = wq1.a(str);
        if (str.length() <= 0 || str.charAt(0) != '[') {
            j2 = j;
        } else {
            j2 = j;
            Class<?> clsApply2 = apply(jA2, cls, j2);
            if (clsApply2 != null) {
                return clsApply2;
            }
            String strSubstring = str.substring(1);
            Class<?> componentType = cls != null ? cls.getComponentType() : null;
            Class<?> clsApply3 = apply(strSubstring, componentType, j2);
            if (clsApply3 != null) {
                if (clsApply3 != componentType) {
                    cls = c55.i(clsApply3);
                }
                Class<?> clsH2 = h(jA2, cls);
                return clsH2 != null ? clsH2 : cls;
            }
        }
        Class clsM = c55.m(str);
        if (clsM != null) {
            String strO = c55.o(clsM);
            if (!str.equals(strO)) {
                Class<?> clsApply4 = apply(strO, cls, j2);
                if (clsApply4 != null) {
                    h(jA2, clsApply4);
                }
                return clsApply4;
            }
        }
        return null;
    }

    public final Class h(long j, Class cls) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader == null || contextClassLoader == td2.class.getClassLoader()) {
            return this.classCache.putIfAbsent(Long.valueOf(j), cls);
        }
        int iIdentityHashCode = System.identityHashCode(contextClassLoader);
        ConcurrentHashMap<Long, Class> concurrentHashMap = this.tclHashCaches.get(Integer.valueOf(iIdentityHashCode));
        if (concurrentHashMap == null) {
            this.tclHashCaches.putIfAbsent(Integer.valueOf(iIdentityHashCode), new ConcurrentHashMap<>());
            concurrentHashMap = this.tclHashCaches.get(Integer.valueOf(iIdentityHashCode));
        }
        return concurrentHashMap.putIfAbsent(Long.valueOf(j), cls);
    }

    @Override // defpackage.xf2$a
    public Class<?> apply(long j, Class<?> cls, long j2) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null && contextClassLoader != td2.class.getClassLoader()) {
            ConcurrentHashMap<Long, Class> concurrentHashMap = this.tclHashCaches.get(Integer.valueOf(System.identityHashCode(contextClassLoader)));
            if (concurrentHashMap != null) {
                return concurrentHashMap.get(Long.valueOf(j));
            }
        }
        return this.classCache.get(Long.valueOf(j));
    }

    public kk0(String... strArr) {
        this(false, strArr);
    }
}
