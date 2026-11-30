package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSequentialList;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l83 implements ed3 {
    public final hd3 a;
    public final l83$a b = new l83$a(this);

    public l83(hd3 hd3Var) {
        this.a = hd3Var;
    }

    public static /* synthetic */ void a(Annotation annotation, ip ipVar, Class cls, Method method) {
        try {
            String name = method.getName();
            int iHashCode = name.hashCode();
            if (iHashCode == 2068281583) {
                if (name.equals("buildMethod")) {
                    ipVar.d = xp.q(cls, (String) method.invoke(annotation, null));
                }
            } else if (iHashCode == 2092901112 && name.equals("withPrefix")) {
                String str = (String) method.invoke(annotation, null);
                if (str.isEmpty()) {
                    return;
                }
                ipVar.e = str;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ InetAddress b(String str) {
        try {
            return InetAddress.getByName(str);
        } catch (UnknownHostException e) {
            od2.a("create address error", e);
            return null;
        }
    }

    public static /* synthetic */ void d(Annotation annotation, ip ipVar, Method method) {
        try {
            if (method.getName().equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, null);
                if (strArr.length != 0) {
                    ipVar.l = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ Object e(Object obj) {
        if (obj == null || "null".equals(obj) || obj.equals(0L)) {
            return null;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(((Long) obj).longValue()), ZoneId.systemDefault());
    }

    public static /* synthetic */ Object f(Object obj) {
        if (obj == null || "null".equals(obj) || "".equals(obj)) {
            return null;
        }
        return UUID.fromString((String) obj);
    }

    public static /* synthetic */ URL g(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            od2.a("read URL error", e);
            return null;
        }
    }

    public static /* synthetic */ void h(Annotation annotation, ip ipVar, Method method) {
        try {
            if (method.getName().equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, null);
                if (strArr.length != 0) {
                    ipVar.l = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void i(Annotation annotation, ip ipVar, Method method) {
        try {
            if (method.getName().equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, null);
                if (strArr.length != 0) {
                    ipVar.l = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void k(l83 l83Var, ip ipVar, Class cls, Annotation annotation, Class cls2) {
        l83Var.o(ipVar, cls, annotation, cls2);
    }

    public static /* synthetic */ void l(l83 l83Var, ip ipVar, Class cls, Constructor constructor) {
        l83Var.p(ipVar, cls, constructor);
    }

    public static /* synthetic */ void m(l83 l83Var, ip ipVar, Class cls, Method method) {
        l83Var.q(ipVar, cls, method);
    }

    public static w63 r(Class cls, Class cls2, Type type, Type type2) {
        return ((type == null || type == String.class) && type2 == String.class) ? new jc3(cls, cls2, 0L) : new kc3(cls, cls2, type, type2, 0L, null);
    }

    @Override // defpackage.ed3
    public /* bridge */ /* synthetic */ y63 getAnnotationProcessor() {
        return n();
    }

    @Override // defpackage.ed3
    public void getBeanInfo(ip ipVar, Class cls) {
        l83$a l83_a = this.b;
        if (l83_a != null) {
            l83_a.getBeanInfo(ipVar, cls);
        }
    }

    @Override // defpackage.ed3
    public void getFieldInfo(pi1 pi1Var, Class cls, Field field) {
        l83$a l83_a = this.b;
        if (l83_a != null) {
            l83_a.getFieldInfo(pi1Var, cls, field);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v100 */
    /* JADX WARN: Type inference failed for: r9v101 */
    /* JADX WARN: Type inference failed for: r9v102 */
    /* JADX WARN: Type inference failed for: r9v103 */
    /* JADX WARN: Type inference failed for: r9v104 */
    /* JADX WARN: Type inference failed for: r9v105 */
    /* JADX WARN: Type inference failed for: r9v106 */
    /* JADX WARN: Type inference failed for: r9v107 */
    /* JADX WARN: Type inference failed for: r9v108 */
    /* JADX WARN: Type inference failed for: r9v109 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v110 */
    /* JADX WARN: Type inference failed for: r9v111 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v59 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v60 */
    /* JADX WARN: Type inference failed for: r9v61 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference failed for: r9v64 */
    /* JADX WARN: Type inference failed for: r9v65 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v68 */
    /* JADX WARN: Type inference failed for: r9v69 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v70 */
    /* JADX WARN: Type inference failed for: r9v71 */
    /* JADX WARN: Type inference failed for: r9v72 */
    /* JADX WARN: Type inference failed for: r9v73 */
    /* JADX WARN: Type inference failed for: r9v74 */
    /* JADX WARN: Type inference failed for: r9v75 */
    /* JADX WARN: Type inference failed for: r9v76 */
    /* JADX WARN: Type inference failed for: r9v77 */
    /* JADX WARN: Type inference failed for: r9v78 */
    /* JADX WARN: Type inference failed for: r9v79 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Type inference failed for: r9v81 */
    /* JADX WARN: Type inference failed for: r9v82 */
    /* JADX WARN: Type inference failed for: r9v83 */
    /* JADX WARN: Type inference failed for: r9v84 */
    /* JADX WARN: Type inference failed for: r9v85 */
    /* JADX WARN: Type inference failed for: r9v86 */
    /* JADX WARN: Type inference failed for: r9v87 */
    /* JADX WARN: Type inference failed for: r9v88 */
    /* JADX WARN: Type inference failed for: r9v89 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference failed for: r9v90 */
    /* JADX WARN: Type inference failed for: r9v91 */
    /* JADX WARN: Type inference failed for: r9v92 */
    /* JADX WARN: Type inference failed for: r9v93 */
    /* JADX WARN: Type inference failed for: r9v94 */
    /* JADX WARN: Type inference failed for: r9v95 */
    /* JADX WARN: Type inference failed for: r9v96 */
    /* JADX WARN: Type inference failed for: r9v97 */
    /* JADX WARN: Type inference failed for: r9v98 */
    /* JADX WARN: Type inference failed for: r9v99 */
    @Override // defpackage.ed3
    public w63 getObjectReader(hd3 hd3Var, Type type) {
        String str;
        Object obj;
        Class cls;
        boolean z;
        ?? r9;
        Class cls2;
        Class cls3;
        byte b;
        if (type == String.class || type == CharSequence.class) {
            return vc3.c;
        }
        if (type == Character.TYPE || type == Character.class) {
            return p93.c;
        }
        if (type == Boolean.TYPE || type == Boolean.class) {
            return l93.c;
        }
        if (type == Byte.TYPE || type == Byte.class) {
            return m93.c;
        }
        if (type == Short.TYPE || type == Short.class) {
            return uc3.c;
        }
        Class cls4 = Integer.TYPE;
        if (type == cls4 || type == Integer.class) {
            return ra3.c;
        }
        if (type == Long.TYPE || type == Long.class) {
            return ma3.c;
        }
        if (type == Float.TYPE || type == Float.class) {
            return z93.c;
        }
        if (type == Double.TYPE || type == Double.class) {
            return t93.c;
        }
        if (type == BigInteger.class) {
            return i93.c;
        }
        if (type == BigDecimal.class) {
            return h93.e;
        }
        if (type == Number.class) {
            return mc3.c;
        }
        if (type == BitSet.class) {
            return j93.c;
        }
        if (type == OptionalInt.class) {
            return sc3.c;
        }
        if (type == OptionalLong.class) {
            return tc3.c;
        }
        if (type == OptionalDouble.class) {
            return rc3.c;
        }
        if (type == Optional.class) {
            return qc3.h;
        }
        if (type == UUID.class) {
            return xc3.c;
        }
        if (type == Duration.class) {
            return new fa3(Duration.class, new r73());
        }
        if (type == AtomicBoolean.class) {
            return new ca3(AtomicBoolean.class, new b73());
        }
        if (type == URI.class) {
            return new fa3(URI.class, new c73());
        }
        if (type == Charset.class) {
            return new fa3(Charset.class, new d73());
        }
        if (type == File.class) {
            return new fa3(File.class, new e73());
        }
        if (type == URL.class) {
            return new fa3(URL.class, new f73());
        }
        if (type == Pattern.class) {
            return new fa3(Pattern.class, new g73());
        }
        if (type == Class.class) {
            return q93.c;
        }
        if (type == Method.class) {
            return new lc3();
        }
        if (type == Field.class) {
            return new y93();
        }
        if (type == Type.class) {
            return q93.c;
        }
        String typeName = type.getTypeName();
        typeName.getClass();
        switch (typeName) {
            case "org.springframework.security.authentication.UsernamePasswordAuthenticationToken":
                str = "org.springframework.security.jackson2.UsernamePasswordAuthenticationTokenMixin";
                break;
            case "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet":
                return null;
            case "org.springframework.security.web.csrf.DefaultCsrfToken":
                str = "org.springframework.security.web.jackson2.DefaultCsrfTokenMixin";
                break;
            case "org.springframework.security.core.authority.AnonymousAuthenticationToken":
                str = "org.springframework.security.jackson2.RememberMeAuthenticationTokenMixin";
                break;
            case "org.springframework.security.web.savedrequest.SavedCookie":
                str = "org.springframework.security.web.jackson2.SavedCookieMixin";
                break;
            case "org.springframework.security.web.authentication.WebAuthenticationDetails":
                str = "org.springframework.security.web.jackson2.WebAuthenticationDetailsMixin";
                break;
            case "org.springframework.util.LinkedMultiValueMap":
                return hc3.d(type, (Class) type, 0L);
            case "org.springframework.security.core.authority.RememberMeAuthenticationToken":
                str = "org.springframework.security.jackson2.AnonymousAuthenticationTokenMixin";
                break;
            case "org.springframework.security.authentication.BadCredentialsException":
                str = "org.springframework.security.jackson2.BadCredentialsExceptionMixin";
                break;
            case "org.springframework.security.core.userdetails.User":
                str = "org.springframework.security.jackson2.UserMixin";
                break;
            case "org.springframework.security.core.authority.SimpleGrantedAuthority":
                str = "org.springframework.security.jackson2.SimpleGrantedAuthorityMixin";
                break;
            default:
                str = null;
                break;
        }
        if (str != null && ((Class) hd3Var.e.get(type)) == null) {
            Class clsY = c55.y(str);
            if (clsY == null && str.equals("org.springframework.security.jackson2.SimpleGrantedAuthorityMixin")) {
                clsY = c55.y("com.alibaba.fastjson2.internal.mixin.spring.SimpleGrantedAuthorityMixin");
            }
            if (clsY != null) {
                hd3Var.e.putIfAbsent((Class) type, clsY);
            }
        }
        if (type == Map.class || type == AbstractMap.class) {
            return hc3.d(null, (Class) type, 0L);
        }
        if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
            return r((Class) type, ConcurrentHashMap.class, null, Object.class);
        }
        if (type == ConcurrentNavigableMap.class || type == ConcurrentSkipListMap.class) {
            return r((Class) type, ConcurrentSkipListMap.class, null, Object.class);
        }
        if (type == SortedMap.class || type == NavigableMap.class || type == TreeMap.class) {
            return r((Class) type, TreeMap.class, null, Object.class);
        }
        if (type == Calendar.class || "javax.xml.datatype.XMLGregorianCalendar".equals(typeName)) {
            return n93.p;
        }
        if (type == Date.class) {
            return s93.p;
        }
        if (type == LocalDate.class) {
            return vb3.p;
        }
        if (type == LocalTime.class) {
            return xb3.p;
        }
        if (type == LocalDateTime.class) {
            return wb3.p;
        }
        if (type == ZonedDateTime.class) {
            return bd3.q;
        }
        if (type == OffsetDateTime.class) {
            return pc3.p;
        }
        if (type == Instant.class) {
            return ha3.p;
        }
        if (type == Locale.class) {
            return yb3.c;
        }
        if (type == Currency.class) {
            return r93.c;
        }
        if (type == ZoneId.class) {
            return new fa3(ZoneId.class, new h73());
        }
        if (type == TimeZone.class) {
            return new fa3(TimeZone.class, new i73());
        }
        if (type == char[].class) {
            return o93.d;
        }
        if (type == float[].class) {
            return ba3.d;
        }
        if (type == double[].class) {
            return v93.d;
        }
        if (type == boolean[].class) {
            return k93.c;
        }
        if (type == byte[].class) {
            return qa3.f;
        }
        if (type == short[].class) {
            return ja3.d;
        }
        if (type == int[].class) {
            return la3.d;
        }
        if (type == long[].class) {
            return oa3.d;
        }
        if (type == Byte[].class) {
            return pa3.d;
        }
        if (type == Short[].class) {
            return ia3.c;
        }
        if (type == Integer[].class) {
            return ka3.c;
        }
        if (type == Long[].class) {
            return na3.c;
        }
        if (type == Float[].class) {
            return aa3.c;
        }
        if (type == Double[].class) {
            return u93.c;
        }
        if (type == Number[].class) {
            return nc3.c;
        }
        if (type == String[].class) {
            return wc3.c;
        }
        if (type == AtomicInteger.class) {
            return new da3(AtomicInteger.class, new j73());
        }
        if (type == AtomicLong.class) {
            return new ea3(AtomicLong.class, new s73());
        }
        if (type == AtomicIntegerArray.class) {
            return new la3(AtomicIntegerArray.class, new t73());
        }
        if (type == AtomicLongArray.class) {
            return new oa3(AtomicLongArray.class, new u73());
        }
        if (type == AtomicReference.class) {
            return g93.d;
        }
        if (type == StringBuffer.class || type == StringBuilder.class) {
            try {
                Class cls5 = (Class) type;
                return new yc3(cls5, String.class, String.class, 0L, null, null, null, cls5.getConstructor(String.class), null, null);
            } catch (NoSuchMethodException e) {
                t42.a(e);
                return null;
            }
        }
        if (type == Iterable.class || type == Collection.class || type == List.class || type == AbstractCollection.class || type == AbstractList.class || type == ArrayList.class) {
            return qb3.n(type, null, 0L);
        }
        if (type == Queue.class || type == Deque.class || type == AbstractSequentialList.class || type == LinkedList.class) {
            return qb3.n(type, null, 0L);
        }
        if (type == Set.class || type == AbstractSet.class || type == EnumSet.class) {
            return qb3.n(type, null, 0L);
        }
        if (type == NavigableSet.class || type == SortedSet.class) {
            return qb3.n(type, null, 0L);
        }
        if (type == ConcurrentLinkedDeque.class || type == ConcurrentLinkedQueue.class || type == ConcurrentSkipListSet.class || type == LinkedHashSet.class || type == HashSet.class || type == TreeSet.class || type == CopyOnWriteArrayList.class) {
            return qb3.n(type, null, 0L);
        }
        if (type == qb3.n || type == qb3.o || type == qb3.p || type == qb3.q || type == qb3.r || type == qb3.s || type == qb3.t || type == qb3.u || type == qb3.v || type == qb3.w) {
            return qb3.n(type, null, 0L);
        }
        if (type == c55.d) {
            return qb3.n(type, null, 0L);
        }
        if (type == Object.class || type == Cloneable.class || type == Closeable.class || type == Serializable.class || type == Comparable.class) {
            return oc3.c;
        }
        if (type == Map$Entry.class) {
            return new ic3(null, null);
        }
        if (type instanceof Class) {
            Class cls6 = (Class) type;
            if (xp.f0(cls6)) {
                return null;
            }
            if (Map.class.isAssignableFrom(cls6)) {
                return hc3.d(null, cls6, 0L);
            }
            cls = ConcurrentSkipListMap.class;
            if (Collection.class.isAssignableFrom(cls6)) {
                return qb3.n(cls6, cls6, 0L);
            }
            if (cls6.isArray()) {
                return cls6.getComponentType() == Object.class ? a63.c : new b63(cls6);
            }
            if (ke2.class.isAssignableFrom(cls6)) {
                return new sa3(cls6);
            }
            x83 x83VarI = ce2.i().i();
            if (cls6 == StackTraceElement.class) {
                try {
                    obj = "org.springframework.util.LinkedMultiValueMap";
                    try {
                        return x83VarI.I(cls6.getConstructor(String.class, String.class, String.class, cls4), "className", "methodName", "fileName", "lineNumber");
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    obj = "org.springframework.util.LinkedMultiValueMap";
                }
            } else {
                obj = "org.springframework.util.LinkedMultiValueMap";
            }
        } else {
            obj = "org.springframework.util.LinkedMultiValueMap";
            cls = ConcurrentSkipListMap.class;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length == 2) {
                Type type2 = actualTypeArguments[0];
                Type type3 = actualTypeArguments[1];
                if (rawType == Map.class || rawType == AbstractMap.class || rawType == HashMap.class) {
                    return r((Class) rawType, HashMap.class, type2, type3);
                }
                if (rawType == ConcurrentMap.class || rawType == ConcurrentHashMap.class) {
                    return r((Class) rawType, ConcurrentHashMap.class, type2, type3);
                }
                Class cls7 = cls;
                if (rawType == ConcurrentNavigableMap.class || rawType == cls7) {
                    return r((Class) rawType, cls7, type2, type3);
                }
                if (rawType == LinkedHashMap.class || rawType == TreeMap.class) {
                    Class cls8 = (Class) rawType;
                    return r(cls8, cls8, type2, type3);
                }
                if (rawType == Map$Entry.class) {
                    return new ic3(actualTypeArguments[0], actualTypeArguments[1]);
                }
                String typeName2 = rawType.getTypeName();
                typeName2.getClass();
                switch (typeName2.hashCode()) {
                    case -1693810977:
                        b = !typeName2.equals("com.google.common.collect.SingletonImmutableBiMap") ? (byte) -1 : (byte) 0;
                        break;
                    case -166181530:
                        b = !typeName2.equals(obj) ? (byte) -1 : (byte) 1;
                        break;
                    case -137241147:
                        b = !typeName2.equals("org.apache.commons.lang3.tuple.Pair") ? (byte) -1 : (byte) 2;
                        break;
                    case 905744473:
                        b = !typeName2.equals("com.google.common.collect.ImmutableMap") ? (byte) -1 : (byte) 3;
                        break;
                    case 924843249:
                        b = !typeName2.equals("org.apache.commons.lang3.tuple.ImmutablePair") ? (byte) -1 : (byte) 4;
                        break;
                    case 2035427703:
                        b = !typeName2.equals("com.google.common.collect.RegularImmutableMap") ? (byte) -1 : (byte) 5;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        return new kc3((Class) rawType, HashMap.class, type2, type3, 0L, bz1.f());
                    case 1:
                        return hc3.d(type, (Class) rawType, 0L);
                    case 2:
                    case 4:
                        return new ma((Class) rawType, type2, type3);
                    case 3:
                    case 5:
                        return new kc3((Class) rawType, HashMap.class, type2, type3, 0L, bz1.d());
                }
            }
            if (actualTypeArguments.length != 1) {
                return null;
            }
            Type type4 = actualTypeArguments[0];
            Class clsN = c55.n(type4);
            if (rawType == Iterable.class || rawType == Collection.class || rawType == List.class || rawType == AbstractCollection.class || rawType == AbstractList.class) {
                cls2 = ArrayList.class;
            } else {
                cls2 = ArrayList.class;
                if (rawType != cls2) {
                    if (rawType == Queue.class || rawType == Deque.class || rawType == AbstractSequentialList.class) {
                        cls3 = LinkedList.class;
                    } else {
                        cls3 = LinkedList.class;
                        if (rawType != cls3) {
                            if (rawType == Set.class || rawType == AbstractSet.class || rawType == EnumSet.class) {
                                if (clsN == String.class) {
                                    return new ub3((Class) rawType, HashSet.class);
                                }
                                return clsN == Long.class ? new rb3((Class) rawType, HashSet.class) : qb3.n(type, null, 0L);
                            }
                            if (rawType == NavigableSet.class || rawType == SortedSet.class) {
                                if (type4 == String.class) {
                                    return new ub3((Class) rawType, TreeSet.class);
                                }
                                return clsN == Long.class ? new rb3((Class) rawType, TreeSet.class) : qb3.n(type, null, 0L);
                            }
                            if (rawType == ConcurrentLinkedDeque.class || rawType == ConcurrentLinkedQueue.class || rawType == ConcurrentSkipListSet.class || rawType == LinkedHashSet.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == CopyOnWriteArrayList.class) {
                                if (type4 == String.class) {
                                    Class cls9 = (Class) rawType;
                                    return new ub3(cls9, cls9);
                                }
                                if (clsN != Long.class) {
                                    return qb3.n(type, null, 0L);
                                }
                                Class cls10 = (Class) rawType;
                                return new rb3(cls10, cls10);
                            }
                            String typeName3 = rawType.getTypeName();
                            typeName3.getClass();
                            switch (typeName3) {
                                case "com.google.common.collect.ImmutableList":
                                case "com.google.common.collect.SingletonImmutableSet":
                                case "com.google.common.collect.ImmutableSet":
                                    return qb3.n(type, null, 0L);
                                default:
                                    if (rawType == Optional.class) {
                                        return qc3.a(type, null, null);
                                    }
                                    if (rawType == AtomicReference.class) {
                                        return new g93(type4);
                                    }
                                    if (type4 instanceof WildcardType) {
                                        return getObjectReader(hd3Var, rawType);
                                    }
                                    return null;
                            }
                        }
                    }
                    if (clsN == String.class) {
                        return new ub3((Class) rawType, cls3);
                    }
                    return clsN == Long.class ? new rb3((Class) rawType, cls3) : qb3.n(type, null, 0L);
                }
            }
            if (clsN == String.class) {
                return new ub3((Class) rawType, cls2);
            }
            return clsN == Long.class ? new rb3((Class) rawType, cls2) : qb3.n(type, null, 0L);
        }
        if (type instanceof GenericArrayType) {
            return new ga3((GenericArrayType) type);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            z = true;
            if (upperBounds.length == 1) {
                return getObjectReader(hd3Var, upperBounds[0]);
            }
        } else {
            z = true;
        }
        if (type == ParameterizedType.class) {
            return jd3.m(kp3.class);
        }
        switch (typeName.hashCode()) {
            case -2050985813:
                r9 = !typeName.equals("java.lang.RuntimeException") ? -1 : 0;
                break;
            case -2010664371:
                r9 = !typeName.equals("java.io.IOException") ? -1 : z;
                break;
            case -1986714303:
                r9 = !typeName.equals("com.google.common.collect.ImmutableList") ? -1 : 2;
                break;
            case -1976644094:
                r9 = !typeName.equals("javax.money.NumberValue") ? -1 : 3;
                break;
            case -1922416486:
                r9 = !typeName.equals("org.joda.time.LocalDate") ? -1 : 4;
                break;
            case -1757049669:
                r9 = !typeName.equals("com.carrotsearch.hppc.LongHashSet") ? -1 : 5;
                break;
            case -1682705914:
                r9 = !typeName.equals("gnu.trove.set.hash.TShortHashSet") ? -1 : 6;
                break;
            case -1670613343:
                r9 = !typeName.equals("com.carrotsearch.hppc.CharHashSet") ? -1 : 7;
                break;
            case -1492703689:
                r9 = !typeName.equals("java.io.UncheckedIOException") ? -1 : 8;
                break;
            case -1410806254:
                r9 = !typeName.equals("java.util.JumboEnumSet") ? -1 : 9;
                break;
            case -1264798181:
                r9 = !typeName.equals("javax.money.CurrencyUnit") ? -1 : 10;
                break;
            case -864935548:
                r9 = !typeName.equals("com.carrotsearch.hppc.CharArrayList") ? -1 : 11;
                break;
            case -848095899:
                r9 = !typeName.equals("com.carrotsearch.hppc.IntArrayList") ? -1 : 12;
                break;
            case -808573634:
                r9 = !typeName.equals("gnu.trove.list.array.TLongArrayList") ? -1 : 13;
                break;
            case -720123389:
                r9 = !typeName.equals("java.net.InetAddress") ? -1 : 14;
                break;
            case -681075156:
                r9 = !typeName.equals("com.google.common.collect.SingletonImmutableSet") ? -1 : 15;
                break;
            case -561799942:
                r9 = !typeName.equals("java.nio.HeapByteBuffer") ? -1 : 16;
                break;
            case -547316498:
                r9 = !typeName.equals("java.nio.ByteBuffer") ? -1 : 17;
                break;
            case -448666600:
                r9 = !typeName.equals("gnu.trove.list.array.TShortArrayList") ? -1 : 18;
                break;
            case -342082893:
                r9 = !typeName.equals("gnu.trove.set.hash.TIntHashSet") ? -1 : 19;
                break;
            case -240096200:
                r9 = !typeName.equals("com.carrotsearch.hppc.ShortArrayList") ? -1 : 20;
                break;
            case -137241147:
                r9 = !typeName.equals("org.apache.commons.lang3.tuple.Pair") ? -1 : 21;
                break;
            case -127813975:
                r9 = !typeName.equals("com.carrotsearch.hppc.DoubleArrayList") ? -1 : 22;
                break;
            case -715518:
                r9 = !typeName.equals("org.joda.time.Instant") ? -1 : 23;
                break;
            case 72706427:
                r9 = !typeName.equals("java.lang.Exception") ? -1 : 24;
                break;
            case 75599616:
                r9 = !typeName.equals("java.lang.IllegalStateException") ? -1 : 25;
                break;
            case 100244498:
                r9 = !typeName.equals("com.carrotsearch.hppc.ByteArrayList") ? -1 : 26;
                break;
            case 217956074:
                r9 = !typeName.equals("gnu.trove.set.hash.TLongHashSet") ? -1 : 27;
                break;
            case 652357028:
                r9 = !typeName.equals("gnu.trove.list.array.TCharArrayList") ? -1 : 28;
                break;
            case 905750367:
                r9 = !typeName.equals("com.google.common.collect.ImmutableSet") ? -1 : 29;
                break;
            case 924843249:
                r9 = !typeName.equals("org.apache.commons.lang3.tuple.ImmutablePair") ? -1 : 30;
                break;
            case 1087757882:
                r9 = !typeName.equals("java.sql.Date") ? -1 : 31;
                break;
            case 1088242009:
                r9 = !typeName.equals("java.sql.Time") ? -1 : 32;
                break;
            case 1138418232:
                r9 = !typeName.equals("gnu.trove.list.array.TFloatArrayList") ? -1 : 33;
                break;
            case 1215440026:
                r9 = !typeName.equals("org.joda.time.DateTime") ? -1 : 34;
                break;
            case 1247089131:
                r9 = !typeName.equals("javax.money.MonetaryAmount") ? -1 : 35;
                break;
            case 1252880906:
                r9 = !typeName.equals("java.sql.Timestamp") ? -1 : 36;
                break;
            case 1346988632:
                r9 = !typeName.equals("com.carrotsearch.hppc.FloatArrayList") ? -1 : 37;
                break;
            case 1395322562:
                r9 = !typeName.equals("com.carrotsearch.hppc.IntHashSet") ? -1 : 38;
                break;
            case 1458317959:
                r9 = !typeName.equals("org.joda.time.LocalDateTime") ? -1 : 39;
                break;
            case 1527725683:
                r9 = !typeName.equals("com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList") ? -1 : 40;
                break;
            case 1539653772:
                r9 = !typeName.equals("java.text.SimpleDateFormat") ? -1 : 41;
                break;
            case 1556153669:
                r9 = !typeName.equals("gnu.trove.list.array.TIntArrayList") ? -1 : 42;
                break;
            case 1585284048:
                r9 = !typeName.equals("java.net.InetSocketAddress") ? -1 : 43;
                break;
            case 1617537074:
                r9 = !typeName.equals("gnu.trove.list.array.TByteArrayList") ? -1 : 44;
                break;
            case 1630335596:
                r9 = !typeName.equals("java.lang.Throwable") ? -1 : 45;
                break;
            case 1643140783:
                r9 = !typeName.equals("org.bson.types.Decimal128") ? -1 : 46;
                break;
            case 1683410586:
                r9 = !typeName.equals("javax.money.Money") ? -1 : 47;
                break;
            case 1829465637:
                r9 = !typeName.equals("java.util.RegularEnumSet") ? -1 : 48;
                break;
            case 1891987166:
                r9 = !typeName.equals("gnu.trove.set.hash.TByteHashSet") ? -1 : 49;
                break;
            case 1969101086:
                r9 = !typeName.equals("com.carrotsearch.hppc.LongArrayList") ? -1 : 50;
                break;
            case 1996438217:
                r9 = !typeName.equals("gnu.trove.list.array.TDoubleArrayList") ? -1 : 51;
                break;
            case 2035433597:
                r9 = !typeName.equals("com.google.common.collect.RegularImmutableSet") ? -1 : 52;
                break;
            case 2080325655:
                r9 = !typeName.equals("org.joda.time.Chronology") ? -1 : 53;
                break;
            default:
                r9 = -1;
                break;
        }
        switch (r9) {
            case 0:
            case 1:
            case 8:
            case JSONToken.SEMI /* 24 */:
            case JSONToken.DOT /* 25 */:
            case 45:
                return new f93((Class) type);
            case 2:
            case 15:
            case 29:
            case 40:
            case 52:
                return qb3.n(type, null, 0L);
            case 3:
                return x03.g();
            case 4:
                return yg2.e((Class) type);
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            case 13:
            case 18:
            case 19:
            case 20:
            case JSONToken.TREE_SET /* 22 */:
            case JSONToken.HEX /* 26 */:
            case 27:
            case 28:
            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
            case 37:
            case 38:
            case 42:
            case 44:
            case 46:
            case 49:
            case 50:
            case 51:
                return ri2.j((Class) type);
            case 9:
            case 48:
                return qb3.n(type, c55.j(type), 0L);
            case 10:
                return x03.c();
            case 14:
                return yc3.b((Class) type, String.class, new v73());
            case 16:
            case 17:
                return new qa3(new a73(), null);
            case JSONToken.SET /* 21 */:
            case 30:
                return new ma((Class) type, Object.class, Object.class);
            case JSONToken.UNDEFINED /* 23 */:
                return yg2.d((Class) type);
            case 31:
                return rg2.c((Class) type, null, null);
            case 32:
                return rg2.f((Class) type, null, null);
            case 34:
                return new bd3(new yg2$c());
            case 35:
            case 47:
                return x03.e();
            case 36:
                return rg2.i((Class) type, null, null);
            case 39:
                return yg2.f((Class) type);
            case 41:
                return yc3.b((Class) type, String.class, new w73());
            case 43:
                return new dd3((Class) type);
            case 53:
                return yg2.a((Class) type);
            default:
                return null;
        }
    }

    @Override // defpackage.ed3
    public void init(hd3 hd3Var) {
        Class<Boolean> cls;
        int i;
        Class cls2;
        Class<BigDecimal> cls3;
        Type[] typeArr;
        Class<BigInteger> cls4;
        Class<BigDecimal> cls5;
        Class<Byte> cls6;
        Class<BigInteger> cls7;
        Class cls8;
        Class<Byte> cls9;
        Class<Short> cls10;
        Class<Boolean> cls11;
        Class cls12;
        Class<Short> cls13;
        Class<Integer> cls14;
        Class<Character> cls15;
        Class cls16;
        Class<Integer> cls17;
        Class<Long> cls18;
        Class cls19;
        Class cls20;
        Class<Long> cls21;
        Class<Float> cls22;
        Long l;
        Class cls23;
        Class<Float> cls24;
        Class<Double> cls25;
        Class cls26;
        Class cls27;
        Class<Double> cls28;
        Float fValueOf = Float.valueOf(BitmapDescriptorFactory.HUE_RED);
        Long l2 = 0L;
        Double dValueOf = Double.valueOf(0.0d);
        Function z63Var = new z63();
        Class<Character> cls29 = Character.class;
        Class cls30 = Character.TYPE;
        hd3Var.z(cls29, cls30, z63Var);
        Type[] typeArr2 = {Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Number.class, Float.class, Double.class, BigInteger.class, BigDecimal.class, AtomicInteger.class, AtomicLong.class};
        Function c05Var = new c05(null);
        Integer num = 0;
        int i2 = 0;
        while (true) {
            cls = Boolean.class;
            if (i2 >= 12) {
                break;
            }
            hd3Var.z(typeArr2[i2], cls, c05Var);
            i2++;
        }
        Function c05Var2 = new c05(Boolean.FALSE);
        int i3 = 0;
        while (true) {
            cls2 = Boolean.TYPE;
            if (i3 >= 12) {
                break;
            }
            hd3Var.z(typeArr2[i3], cls2, c05Var2);
            i3++;
        }
        Function q05Var = new q05();
        int i4 = 0;
        for (i = 12; i4 < i; i = 12) {
            hd3Var.z(typeArr2[i4], String.class, q05Var);
            i4++;
        }
        Function a05Var = new a05();
        int i5 = 0;
        while (true) {
            cls3 = BigDecimal.class;
            typeArr = typeArr2;
            if (i5 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i5], cls3, a05Var);
            i5++;
            typeArr2 = typeArr;
        }
        Function b05Var = new b05();
        int i6 = 0;
        while (true) {
            cls4 = BigInteger.class;
            cls5 = cls3;
            if (i6 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i6], cls4, b05Var);
            i6++;
            cls3 = cls5;
        }
        Function d05Var = new d05(null);
        int i7 = 0;
        while (true) {
            cls6 = Byte.class;
            cls7 = cls4;
            if (i7 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i7], cls6, d05Var);
            i7++;
            cls4 = cls7;
        }
        Function d05Var2 = new d05((byte) 0);
        int i8 = 0;
        while (true) {
            cls8 = Byte.TYPE;
            cls9 = cls6;
            if (i8 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i8], cls8, d05Var2);
            i8++;
            cls6 = cls9;
        }
        Function o05Var = new o05(null);
        int i9 = 0;
        while (true) {
            cls10 = Short.class;
            cls11 = cls;
            if (i9 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i9], cls10, o05Var);
            i9++;
            cls = cls11;
        }
        Function o05Var2 = new o05((short) 0);
        int i10 = 0;
        while (true) {
            cls12 = Short.TYPE;
            cls13 = cls10;
            if (i10 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i10], cls12, o05Var2);
            i10++;
            cls10 = cls13;
        }
        Function l05Var = new l05(null);
        int i11 = 0;
        while (true) {
            cls14 = Integer.class;
            cls15 = cls29;
            if (i11 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i11], cls14, l05Var);
            i11++;
            cls29 = cls15;
        }
        Function l05Var2 = new l05(num);
        int i12 = 0;
        while (true) {
            cls16 = Integer.TYPE;
            cls17 = cls14;
            if (i12 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i12], cls16, l05Var2);
            i12++;
            cls14 = cls17;
        }
        Function m05Var = new m05(null);
        int i13 = 0;
        while (true) {
            cls18 = Long.class;
            cls19 = cls16;
            if (i13 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i13], cls18, m05Var);
            i13++;
            cls16 = cls19;
        }
        Function m05Var2 = new m05(l2);
        int i14 = 0;
        while (true) {
            cls20 = Long.TYPE;
            cls21 = cls18;
            if (i14 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i14], cls20, m05Var2);
            i14++;
            cls18 = cls21;
        }
        Function h05Var = new h05(null);
        int i15 = 0;
        while (true) {
            cls22 = Float.class;
            l = l2;
            if (i15 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i15], cls22, h05Var);
            i15++;
            l2 = l;
        }
        Function h05Var2 = new h05(fValueOf);
        int i16 = 0;
        while (true) {
            cls23 = Float.TYPE;
            cls24 = cls22;
            if (i16 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i16], cls23, h05Var2);
            i16++;
            cls22 = cls24;
        }
        Function g05Var = new g05(null);
        int i17 = 0;
        while (true) {
            cls25 = Double.class;
            cls26 = cls20;
            if (i17 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i17], cls25, g05Var);
            i17++;
            cls20 = cls26;
        }
        Function g05Var2 = new g05(dValueOf);
        int i18 = 0;
        while (true) {
            cls27 = Double.TYPE;
            cls28 = cls25;
            if (i18 >= 12) {
                break;
            }
            hd3Var.z(typeArr[i18], cls27, g05Var2);
            i18++;
            cls25 = cls28;
        }
        Function n05Var = new n05(dValueOf);
        int i19 = 0;
        while (true) {
            Integer num2 = num;
            if (i19 >= 12) {
                hd3Var.z(String.class, cls30, new no4(cls30, '0'));
                hd3Var.z(String.class, cls2, new no4(cls2, Boolean.FALSE));
                hd3Var.z(String.class, cls23, new no4(cls23, fValueOf));
                hd3Var.z(String.class, cls27, new no4(cls27, dValueOf));
                hd3Var.z(String.class, cls8, new no4(cls8, (byte) 0));
                hd3Var.z(String.class, cls12, new no4(cls12, (short) 0));
                hd3Var.z(String.class, cls19, new no4(cls19, num2));
                hd3Var.z(String.class, cls26, new no4(cls26, l));
                hd3Var.z(String.class, cls15, new no4(cls15, null));
                hd3Var.z(String.class, cls11, new no4(cls11, null));
                hd3Var.z(String.class, cls28, new no4(cls28, null));
                hd3Var.z(String.class, cls24, new no4(cls24, null));
                hd3Var.z(String.class, cls9, new no4(cls9, null));
                hd3Var.z(String.class, cls13, new no4(cls13, null));
                hd3Var.z(String.class, cls17, new no4(cls17, null));
                hd3Var.z(String.class, cls21, new no4(cls21, null));
                hd3Var.z(String.class, cls5, new no4(cls5, null));
                hd3Var.z(String.class, cls7, new no4(cls7, null));
                hd3Var.z(String.class, Number.class, new no4(cls5, null));
                hd3Var.z(String.class, Collection.class, new no4(Collection.class, null));
                hd3Var.z(String.class, List.class, new no4(List.class, null));
                hd3Var.z(String.class, vd2.class, new no4(vd2.class, null));
                hd3Var.z(cls11, cls2, new k73());
                hd3Var.z(cls21, LocalDateTime.class, new p73());
                hd3Var.z(String.class, UUID.class, new q73());
                return;
            }
            hd3Var.z(typeArr[i19], Number.class, n05Var);
            i19++;
            num = num2;
        }
    }

    public l83$a n() {
        return this.b;
    }

    public final void o(ip ipVar, Class cls, Annotation annotation, Class cls2) {
        xp.o(cls2, new o73(annotation, ipVar, cls));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x005d A[SYNTHETIC] */
    public final void p(ip ipVar, Class cls, Constructor constructor) {
        Constructor declaredConstructor;
        String name;
        if (cls.isEnum()) {
            return;
        }
        boolean z = false;
        for (Annotation annotation : xp.H(constructor)) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            zd2 zd2Var = (zd2) xp.D(annotation, zd2.class);
            if (zd2Var != null) {
                String[] strArrParameterNames = zd2Var.parameterNames();
                if (strArrParameterNames.length != 0) {
                    ipVar.l = strArrParameterNames;
                }
                if (zd2Var == annotation) {
                    z = true;
                } else {
                    z = true;
                    name = clsAnnotationType.getName();
                    if (!name.equals("com.fasterxml.jackson.annotation.JsonCreator") || name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonCreator")) {
                        if (ce2.l()) {
                            z = true;
                        }
                    } else if (name.equals("com.alibaba.fastjson.annotation.JSONCreator")) {
                        xp.o(clsAnnotationType, new n73(annotation, ipVar));
                        z = true;
                    }
                }
            } else {
                name = clsAnnotationType.getName();
                if (name.equals("com.fasterxml.jackson.annotation.JsonCreator")) {
                    if (ce2.l()) {
                        z = true;
                    }
                } else if (ce2.l()) {
                    z = true;
                }
            }
        }
        if (z) {
            try {
                declaredConstructor = cls.getDeclaredConstructor(constructor.getParameterTypes());
            } catch (NoSuchMethodException unused) {
                declaredConstructor = null;
            }
            if (declaredConstructor != null) {
                ipVar.i = declaredConstructor;
            }
        }
    }

    public final void q(ip ipVar, Class cls, Method method) {
        if (method.getDeclaringClass() == Enum.class) {
            return;
        }
        String name = method.getName();
        if (cls.isEnum() && name.equals("values")) {
            return;
        }
        Annotation[] annotationArrH = xp.H(method);
        int length = annotationArrH.length;
        Method declaredMethod = null;
        int i = 0;
        zd2 zd2Var = null;
        boolean z = false;
        while (i < length) {
            Annotation annotation = annotationArrH[i];
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            zd2 zd2Var2 = (zd2) xp.D(annotation, zd2.class);
            if (zd2Var2 != annotation) {
                String name2 = clsAnnotationType.getName();
                if (name2.equals("com.fasterxml.jackson.annotation.JsonCreator") || name2.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonCreator")) {
                    if (ce2.l()) {
                        xp.o(clsAnnotationType, new m73(annotation, ipVar));
                        z = true;
                    }
                } else if (name2.equals("com.alibaba.fastjson.annotation.JSONCreator")) {
                    xp.o(clsAnnotationType, new l73(annotation, ipVar));
                    z = true;
                }
            }
            i++;
            zd2Var = zd2Var2;
        }
        if (zd2Var != null) {
            String[] strArrParameterNames = zd2Var.parameterNames();
            if (strArrParameterNames.length != 0) {
                ipVar.l = strArrParameterNames;
            }
            z = true;
        }
        if (z) {
            try {
                declaredMethod = cls.getDeclaredMethod(name, method.getParameterTypes());
            } catch (NoSuchMethodException unused) {
            }
            if (declaredMethod != null) {
                ipVar.k = declaredMethod;
            }
        }
    }

    public static /* synthetic */ Object c(Object obj) {
        return obj;
    }

    public static /* synthetic */ Object j(Object obj) {
        return obj;
    }
}
