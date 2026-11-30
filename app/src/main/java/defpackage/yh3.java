package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yh3 implements e63 {
    public static final int[] h;
    public static final int[] i;
    public final ConcurrentMap a;
    public final ConcurrentMap b;
    public final ConcurrentMap c;
    public final if3 d;
    public final List e;
    public dz3 f;
    public volatile long g;

    static {
        Class[] clsArr = {Boolean.TYPE, Boolean.class, Character.class, Character.TYPE, Byte.class, Byte.TYPE, Short.class, Short.TYPE, Integer.class, Integer.TYPE, Long.class, Long.TYPE, Float.class, Float.TYPE, Double.class, Double.TYPE, BigInteger.class, BigDecimal.class, String.class, Currency.class, Date.class, Calendar.class, UUID.class, Locale.class, LocalTime.class, LocalDate.class, LocalDateTime.class, Instant.class, ZoneId.class, ZonedDateTime.class, OffsetDateTime.class, OffsetTime.class, AtomicInteger.class, AtomicLong.class, String.class, StackTraceElement.class, Collections.EMPTY_LIST.getClass(), Collections.EMPTY_MAP.getClass(), Collections.EMPTY_SET.getClass()};
        int[] iArr = new int[39];
        for (int i2 = 0; i2 < 39; i2++) {
            iArr[i2] = System.identityHashCode(clsArr[i2]);
        }
        Arrays.sort(iArr);
        h = iArr;
        int[] iArrCopyOf = Arrays.copyOf(iArr, 42);
        iArrCopyOf[iArrCopyOf.length - 1] = System.identityHashCode(Class.class);
        iArrCopyOf[iArrCopyOf.length - 2] = System.identityHashCode(int[].class);
        iArrCopyOf[iArrCopyOf.length - 3] = System.identityHashCode(long[].class);
        Arrays.sort(iArrCopyOf);
        i = iArrCopyOf;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    public yh3(dz3 dz3Var) {
        if3 if3Var;
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.e = new ArrayList();
        m();
        String str = ce2.b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1110092857) {
            if (iHashCode == 96891) {
                str.equals("asm");
            } else if (iHashCode == 1085265597 && str.equals("reflect")) {
                if3Var = if3.c;
            }
            if3Var = null;
            try {
                if (!md2.p && !md2.q) {
                    if3Var = mf3.g;
                }
            } catch (Throwable unused) {
            }
            if (if3Var == null) {
                if3Var = if3.c;
            }
        } else if (str.equals("lambda")) {
            if3Var = if3.c;
        } else {
            if3Var = null;
            if (!md2.p) {
                if3Var = mf3.g;
            }
            if (if3Var == null) {
                if3Var = if3.c;
            }
        }
        this.d = if3Var;
        this.f = dz3Var;
    }

    public static boolean n(Class cls) {
        if (Arrays.binarySearch(i, System.identityHashCode(cls)) < 0) {
            return (cls.getModifiers() & 16384) != 0 && cls.getSuperclass() == Enum.class;
        }
        return true;
    }

    public static boolean o(Class cls) {
        if (Arrays.binarySearch(h, System.identityHashCode(cls)) < 0) {
            return (cls.getModifiers() & 16384) != 0 && cls.getSuperclass() == Enum.class;
        }
        return true;
    }

    @Override // defpackage.e63
    public Class a(Class cls) {
        return (Class) this.c.get(cls);
    }

    public void b() {
        this.c.clear();
    }

    public void c(ip ipVar, Class cls) {
        dz3 dz3Var = this.f;
        if (dz3Var != null && dz3Var != dz3.NeverUseThisValueExceptDefaultValue) {
            ipVar.p = dz3Var.name();
        }
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            de3 annotationProcessor = ((wh3) this.e.get(i2)).getAnnotationProcessor();
            if (annotationProcessor != null) {
                annotationProcessor.getBeanInfo(ipVar, cls);
            }
        }
    }

    public if3 d() {
        if3 if3VarH = ce2.h();
        return if3VarH != null ? if3VarH : this.d;
    }

    public void e(ip ipVar, pi1 pi1Var, Class cls, Field field) {
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            de3 annotationProcessor = ((wh3) this.e.get(i2)).getAnnotationProcessor();
            if (annotationProcessor != null) {
                annotationProcessor.b(ipVar, pi1Var, cls, field);
            }
        }
    }

    public void f(ip ipVar, pi1 pi1Var, Class cls, Method method) {
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            de3 annotationProcessor = ((wh3) this.e.get(i2)).getAnnotationProcessor();
            if (annotationProcessor != null) {
                annotationProcessor.a(ipVar, pi1Var, cls, method);
            }
        }
    }

    public dz3 g() {
        return this.f;
    }

    public be3 h(Class cls) {
        return j(cls, cls, false);
    }

    public be3 i(Type type, Class cls) {
        return j(type, cls, false);
    }

    public be3 j(Type type, Class cls, boolean z) {
        be3 be3Var = z ? (be3) this.b.get(type) : (be3) this.a.get(type);
        return be3Var != null ? be3Var : l(type, cls, z);
    }

    public be3 k(Type type, Class cls, boolean z) {
        return z ? (be3) this.b.get(type) : (be3) this.a.get(type);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x010d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    public final be3 l(Type type, Class cls, boolean z) {
        Class superclass = cls.getSuperclass();
        if (!cls.isEnum() && superclass != null && superclass.isEnum()) {
            return j(superclass, superclass, z);
        }
        if (z) {
            if (superclass != null && superclass != Object.class && superclass.getName().equals("com.google.protobuf.GeneratedMessageV3")) {
                z = false;
            }
            if (cls.getName().equals("springfox.documentation.spring.web.json.Json")) {
                z = false;
            }
        }
        be3 objectWriter = z ? (be3) this.b.get(type) : (be3) this.a.get(type);
        if (objectWriter != null) {
            return objectWriter;
        }
        if (c55.w(cls)) {
            if (cls == type) {
                type = superclass;
            }
            if (z) {
                objectWriter = (be3) this.b.get(type);
                if (objectWriter != null) {
                    return objectWriter;
                }
                cls = superclass;
                z = false;
            } else {
                cls = superclass;
            }
        }
        if (!z || !Iterable.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls)) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                objectWriter = ((wh3) this.e.get(i2)).getObjectWriter(type, cls);
                if (objectWriter != null) {
                    be3 be3Var = z ? (be3) this.b.putIfAbsent(type, objectWriter) : (be3) this.a.putIfAbsent(type, objectWriter);
                    return be3Var != null ? be3Var : objectWriter;
                }
            }
        }
        if (cls != null) {
            String name = cls.getName();
            if (name.equals("android.net.Uri$HierarchicalUri")) {
                objectWriter = sh3.c;
            } else if (name.equals("com.google.common.collect.HashMultimap")) {
                objectWriter = bz1.a(cls);
            } else if (name.equals("android.net.Uri$StringUri")) {
                objectWriter = sh3.c;
            } else if (name.equals("com.alibaba.fastjson.JSONObject")) {
                objectWriter = hh3.b(cls);
            } else if (name.equals("com.google.common.collect.LinkedListMultimap") || name.equals("com.google.common.collect.TreeMultimap") || name.equals("com.google.common.collect.ArrayListMultimap") || name.equals("com.google.common.collect.LinkedHashMultimap")) {
                objectWriter = bz1.a(cls);
            } else if (name.equals("com.google.common.collect.b$h")) {
                objectWriter = ah3.i;
            } else if (name.equals("android.net.Uri$OpaqueUri")) {
                objectWriter = sh3.c;
            }
        }
        if (objectWriter == null && !z && Map.class.isAssignableFrom(cls) && xp.f0(cls)) {
            return hh3.b(cls);
        }
        if (objectWriter != null) {
            return objectWriter;
        }
        be3 be3VarN = d().n(cls, z ? ig2$b.FieldBased.mask : 0L, this);
        be3 be3Var2 = z ? (be3) this.b.putIfAbsent(type, be3VarN) : (be3) this.a.putIfAbsent(type, be3VarN);
        return be3Var2 != null ? be3Var2 : be3VarN;
    }

    public void m() {
        this.e.add(new te3(this));
    }

    public void p(Class cls, Class cls2) {
        ConcurrentMap concurrentMap = this.c;
        if (cls2 == null) {
            concurrentMap.remove(cls);
        } else {
            concurrentMap.put(cls, cls2);
        }
        this.a.remove(cls);
    }

    public be3 q(Type type, be3 be3Var, boolean z) {
        if (type == Integer.class) {
            if (be3Var == null || be3Var == qg3.b) {
                this.g &= -3;
            } else {
                this.g |= 2;
            }
        } else if (type == Long.class || type == Long.TYPE) {
            if (be3Var == null || be3Var == tg3.c) {
                this.g &= -5;
            } else {
                this.g |= 4;
            }
        } else if (type == BigDecimal.class) {
            if (be3Var == null || be3Var == wf3.d) {
                this.g &= -9;
            } else {
                this.g |= 8;
            }
        } else if (type == Date.class) {
            if (be3Var == null || be3Var == hg3.p) {
                this.g &= -17;
            } else {
                this.g |= 16;
            }
        } else if (type == Enum.class) {
            long j = this.g;
            if (be3Var == null) {
                this.g = j & (-33);
            } else {
                this.g = j | 32;
            }
        }
        if (be3Var == null) {
            return z ? (be3) this.b.remove(type) : (be3) this.a.remove(type);
        }
        return z ? (be3) this.b.put(type, be3Var) : (be3) this.a.put(type, be3Var);
    }

    public boolean r(wh3 wh3Var) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (this.e.get(size) == wh3Var) {
                return false;
            }
        }
        wh3Var.init(this);
        this.e.add(0, wh3Var);
        return true;
    }

    public void s(boolean z) {
        long j = this.g;
        if (z) {
            this.g = j | 64;
        } else {
            this.g = j & (-65);
        }
    }

    public void t(dz3 dz3Var) {
        this.f = dz3Var;
    }

    public yh3() {
        this(null);
    }
}
