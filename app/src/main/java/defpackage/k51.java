package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessController;
import java.security.ProtectionDomain;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k51 extends ClassLoader {
    public static final ProtectionDomain b;
    public static final Map c = new HashMap();
    public static final k51 d = new k51();
    public final Map a;

    static {
        Class[] clsArr = {Object.class, Type.class, Field.class, Method.class, wq1.class, xf2.class, ri1.class, w63.class, n63.class, o63.class, p63.class, q63.class, r63.class, s63.class, s63.class, t63.class, u63.class, v63.class, k63.class, l63.class, m63.class, x63.class, ig2.class, ig2$a.class, gm1.class, ez3.class, cz3.class, s33.class, m85.class, be3.class, sd3.class, td3.class, ud3.class, vd3.class, wd3.class, xd3.class, yd3.class, zd3.class, ae3.class, pd3.class, qd3.class, rd3.class, ce3.class, md2.class, c55.class, bo0.class, dz3.class, Collection.class, Set.class, List.class, ArrayList.class, LinkedList.class, Map.class, HashMap.class, LinkedHashMap.class, EnumSet.class, Optional.class, OptionalInt.class, OptionalLong.class, Date.class, Calendar.class, ConcurrentHashMap.class, Supplier.class, Consumer.class, Exception.class, Enum.class, Class.class, Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, String.class, BigInteger.class, BigDecimal.class, Instant.class, LocalTime.class, LocalDate.class, LocalDateTime.class, ZonedDateTime.class, t90.class, ou.class};
        for (int i = 0; i < 84; i++) {
            Class cls = clsArr[i];
            c.put(cls.getName(), cls);
        }
        String[] strArr = {"sun.misc.Unsafe", "java.sql.Timestamp", "java.sql.Date"};
        for (int i2 = 0; i2 < 3; i2++) {
            String str = strArr[i2];
            try {
                c.put(str, Class.forName(str));
            } catch (ClassNotFoundException unused) {
            }
        }
        b = (ProtectionDomain) AccessController.doPrivileged(new j51(k51.class));
    }

    public k51(ClassLoader classLoader) {
        super(classLoader);
        this.a = new ConcurrentHashMap();
    }

    public static k51 b() {
        return d;
    }

    public static ClassLoader c() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                contextClassLoader.loadClass(k51.class.getName());
                return contextClassLoader;
            } catch (ClassNotFoundException unused) {
            }
        }
        return k51.class.getClassLoader();
    }

    public Class a(String str, byte[] bArr, int i, int i2) {
        return defineClass(str, bArr, i, i2, b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public boolean d(Class cls) {
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader == null) {
            return false;
        }
        for (?? parent = this; parent != 0; parent = parent.getParent()) {
            if (parent == classLoader) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String str, boolean z) throws ClassNotFoundException {
        Class cls = (Class) c.get(str);
        if (cls != null) {
            return cls;
        }
        Class cls2 = (Class) this.a.get(str);
        if (cls2 != null) {
            return cls2;
        }
        try {
            return super.loadClass(str, z);
        } catch (ClassNotFoundException e) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null && contextClassLoader != this) {
                try {
                    return contextClassLoader.loadClass(str);
                } catch (ClassNotFoundException unused) {
                    throw e;
                }
            }
            throw e;
        }
    }

    public k51() {
        this(c());
    }
}
