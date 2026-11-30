package defpackage;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.time.Duration;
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
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class te3 implements wh3 {
    public static ce3 c;
    public final yh3 a;
    public final te3$b b = new te3$b(this);

    public te3(yh3 yh3Var) {
        this.a = yh3Var;
    }

    public static /* synthetic */ byte[] a(Object obj) {
        return ((ByteBuffer) obj).array();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public final be3 b(Class cls) throws NoSuchMethodException {
        Class cls2;
        if (cls.isEnum()) {
            cls2 = cls;
        } else {
            Class superclass = cls.getSuperclass();
            if (superclass.isEnum()) {
                cls2 = superclass;
            } else {
                cls2 = cls;
            }
        }
        Member memberM = xp.M(cls2, this.a);
        if (memberM == null) {
            Member memberM2 = xp.M((Class) this.a.c.get(cls2), this.a);
            if (memberM2 instanceof Field) {
                try {
                    memberM = cls2.getField(memberM2.getName());
                } catch (NoSuchFieldException | NoSuchMethodException unused) {
                }
            } else if (memberM2 instanceof Method) {
                memberM = cls2.getMethod(memberM2.getName(), null);
            }
        }
        Member member = memberM;
        ip ipVar = new ip();
        this.b.getBeanInfo(ipVar, cls2);
        if (ipVar.o) {
            return null;
        }
        return new kg3(null, cls2, member, xp.L(cls2), 0L);
    }

    public be3 c(String str, Class cls) {
        str.getClass();
        switch (str) {
            case "org.joda.time.LocalDate":
                return yg2.h(cls, null);
            case "org.joda.time.chrono.GregorianChronology":
                return yg2.b(cls);
            case "java.sql.Time":
                return rg2.g(null);
            case "org.joda.time.chrono.ISOChronology":
                return yg2.c(cls);
            case "org.joda.time.DateTime":
                return new uh3(null, null, new yg2$b());
            case "java.sql.Timestamp":
                return rg2.j(cls, null);
            case "org.joda.time.LocalDateTime":
                return yg2.g(cls, null);
            default:
                if (rg2.k(cls)) {
                    return rg2.a(cls);
                }
                return null;
        }
    }

    @Override // defpackage.wh3
    public de3 getAnnotationProcessor() {
        return this.b;
    }

    @Override // defpackage.wh3
    public be3 getObjectWriter(Type type, Class cls) {
        be3 be3VarB;
        if (type == String.class) {
            return ph3.b;
        }
        if (cls == null) {
            cls = type instanceof Class ? (Class) type : c55.n(type);
        }
        String name = cls.getName();
        be3 be3VarC = c(name, cls);
        if (be3VarC != null) {
            return be3VarC;
        }
        if (!name.equals("java.util.regex.Pattern")) {
            if (!name.equals("com.google.common.collect.b$n")) {
                if (!name.equals("com.carrotsearch.hppc.LongHashSet") && !name.equals("gnu.trove.set.hash.TShortHashSet") && !name.equals("com.carrotsearch.hppc.CharHashSet")) {
                    if (!name.equals("java.nio.DirectByteBuffer")) {
                        if (name.equals("com.fasterxml.jackson.databind.node.ObjectNode")) {
                            return sh3.d;
                        }
                        if (name.equals("org.javamoney.moneta.internal.JDKCurrencyAdapter")) {
                            return sh3.c;
                        }
                        if (!name.equals("com.carrotsearch.hppc.CharArrayList") && !name.equals("com.carrotsearch.hppc.IntArrayList") && !name.equals("gnu.trove.list.array.TLongArrayList") && !name.equals("com.carrotsearch.hppc.BitSet")) {
                            if (!name.equals("java.nio.HeapByteBuffer")) {
                                if (!name.equals("gnu.trove.list.array.TShortArrayList") && !name.equals("gnu.trove.set.hash.TIntHashSet")) {
                                    if (!name.equals("org.apache.commons.lang3.tuple.MutablePair")) {
                                        if (!name.equals("com.carrotsearch.hppc.ShortArrayList")) {
                                            if (name.equals("org.javamoney.moneta.Money")) {
                                                return x03.f();
                                            }
                                            if (!name.equals("org.apache.commons.lang3.tuple.Pair")) {
                                                if (!name.equals("com.carrotsearch.hppc.DoubleArrayList") && !name.equals("com.carrotsearch.hppc.ByteArrayList") && !name.equals("gnu.trove.set.hash.TLongHashSet")) {
                                                    if (!name.equals("net.sf.json.JSONNull")) {
                                                        if (name.equals("org.javamoney.moneta.spi.DefaultNumberValue")) {
                                                            return x03.h();
                                                        }
                                                        if (!name.equals("java.net.Inet6Address") && !name.equals("com.fasterxml.jackson.databind.node.ArrayNode")) {
                                                            if (!name.equals("gnu.trove.list.array.TCharArrayList")) {
                                                                if (!name.equals("org.apache.commons.lang3.tuple.ImmutablePair")) {
                                                                    if (!name.equals("gnu.trove.list.array.TFloatArrayList") && !name.equals("gnu.trove.stack.array.TByteArrayStack")) {
                                                                        if (!name.equals("java.net.Inet4Address")) {
                                                                            if (!name.equals("com.carrotsearch.hppc.FloatArrayList") && !name.equals("com.carrotsearch.hppc.IntHashSet")) {
                                                                                if (!name.equals("com.google.common.collect.b$h")) {
                                                                                    if (!name.equals("java.text.SimpleDateFormat")) {
                                                                                        if (!name.equals("gnu.trove.list.array.TIntArrayList")) {
                                                                                            if (!name.equals("java.net.InetSocketAddress")) {
                                                                                                if (!name.equals("gnu.trove.list.array.TByteArrayList") && !name.equals("org.bson.types.Decimal128") && !name.equals("gnu.trove.set.hash.TByteHashSet") && !name.equals("com.carrotsearch.hppc.LongArrayList") && !name.equals("gnu.trove.list.array.TDoubleArrayList")) {
                                                                                                    if (type instanceof ParameterizedType) {
                                                                                                        ParameterizedType parameterizedType = (ParameterizedType) type;
                                                                                                        Type rawType = parameterizedType.getRawType();
                                                                                                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                                                                                                        if (rawType == List.class || rawType == ArrayList.class) {
                                                                                                            if (actualTypeArguments.length == 1 && actualTypeArguments[0] == String.class) {
                                                                                                                return ch3.b;
                                                                                                            }
                                                                                                            type = rawType;
                                                                                                        }
                                                                                                        if (Map.class.isAssignableFrom(cls)) {
                                                                                                            return hh3.c(type, cls);
                                                                                                        }
                                                                                                        if (cls == Optional.class && actualTypeArguments.length == 1) {
                                                                                                            return new lh3(actualTypeArguments[0], null, null);
                                                                                                        }
                                                                                                    }
                                                                                                    if (type == LinkedList.class) {
                                                                                                        return ah3.i;
                                                                                                    }
                                                                                                    if (type == ArrayList.class || type == List.class || List.class.isAssignableFrom(cls)) {
                                                                                                        return ah3.i;
                                                                                                    }
                                                                                                    if (Collection.class.isAssignableFrom(cls)) {
                                                                                                        return fg3.d;
                                                                                                    }
                                                                                                    if (xp.f0(cls)) {
                                                                                                        return null;
                                                                                                    }
                                                                                                    if (Map.class.isAssignableFrom(cls)) {
                                                                                                        return hh3.b(cls);
                                                                                                    }
                                                                                                    if (Map$Entry.class.isAssignableFrom(cls)) {
                                                                                                        return ih3.b;
                                                                                                    }
                                                                                                    if (Path.class.isAssignableFrom(cls)) {
                                                                                                        return sh3.c;
                                                                                                    }
                                                                                                    if (type == Integer.class) {
                                                                                                        return qg3.b;
                                                                                                    }
                                                                                                    if (type == AtomicInteger.class) {
                                                                                                        return rf3.c;
                                                                                                    }
                                                                                                    if (type == Byte.class) {
                                                                                                        return wg3.b;
                                                                                                    }
                                                                                                    if (type == Short.class) {
                                                                                                        return og3.b;
                                                                                                    }
                                                                                                    if (type == Long.class) {
                                                                                                        return tg3.c;
                                                                                                    }
                                                                                                    if (type == AtomicLong.class) {
                                                                                                        return tf3.c;
                                                                                                    }
                                                                                                    if (type == AtomicReference.class) {
                                                                                                        return vf3.c;
                                                                                                    }
                                                                                                    if (type == Float.class) {
                                                                                                        return lg3.c;
                                                                                                    }
                                                                                                    if (type == Double.class) {
                                                                                                        return ig3.c;
                                                                                                    }
                                                                                                    if (type == BigInteger.class) {
                                                                                                        return df3.c;
                                                                                                    }
                                                                                                    if (type == BigDecimal.class) {
                                                                                                        return wf3.d;
                                                                                                    }
                                                                                                    if (type == BitSet.class) {
                                                                                                        return xf3.b;
                                                                                                    }
                                                                                                    if (type == OptionalInt.class) {
                                                                                                        return nh3.b;
                                                                                                    }
                                                                                                    if (type == OptionalLong.class) {
                                                                                                        return oh3.b;
                                                                                                    }
                                                                                                    if (type == OptionalDouble.class) {
                                                                                                        return mh3.b;
                                                                                                    }
                                                                                                    if (type == Optional.class) {
                                                                                                        return lh3.f;
                                                                                                    }
                                                                                                    if (type == Boolean.class) {
                                                                                                        return ag3.b;
                                                                                                    }
                                                                                                    if (type == AtomicBoolean.class) {
                                                                                                        return qf3.b;
                                                                                                    }
                                                                                                    if (type == AtomicIntegerArray.class) {
                                                                                                        return sf3.b;
                                                                                                    }
                                                                                                    if (type == AtomicLongArray.class) {
                                                                                                        return uf3.b;
                                                                                                    }
                                                                                                    if (type == Character.class) {
                                                                                                        return dg3.b;
                                                                                                    }
                                                                                                    if (type instanceof Class) {
                                                                                                        Class cls2 = (Class) type;
                                                                                                        if (TimeUnit.class.isAssignableFrom(cls2)) {
                                                                                                            return new kg3(null, TimeUnit.class, null, null, 0L);
                                                                                                        }
                                                                                                        if (Enum.class.isAssignableFrom(cls2) && (be3VarB = b(cls2)) != null) {
                                                                                                            return be3VarB;
                                                                                                        }
                                                                                                        if (oe2.class.isAssignableFrom(cls2)) {
                                                                                                            return sh3.c;
                                                                                                        }
                                                                                                        if (cls2 == boolean[].class) {
                                                                                                            return yf3.c;
                                                                                                        }
                                                                                                        if (cls2 == char[].class) {
                                                                                                            return cg3.c;
                                                                                                        }
                                                                                                        if (cls2 == StringBuffer.class || cls2 == StringBuilder.class) {
                                                                                                            return sh3.c;
                                                                                                        }
                                                                                                        if (cls2 == byte[].class) {
                                                                                                            return yg3.c;
                                                                                                        }
                                                                                                        if (cls2 == short[].class) {
                                                                                                            return pg3.c;
                                                                                                        }
                                                                                                        if (cls2 == int[].class) {
                                                                                                            return sg3.c;
                                                                                                        }
                                                                                                        if (cls2 == long[].class) {
                                                                                                            return vg3.c;
                                                                                                        }
                                                                                                        if (cls2 == float[].class) {
                                                                                                            return mg3.d;
                                                                                                        }
                                                                                                        if (cls2 == double[].class) {
                                                                                                            return jg3.d;
                                                                                                        }
                                                                                                        if (cls2 == Byte[].class) {
                                                                                                            return xg3.b;
                                                                                                        }
                                                                                                        if (cls2 == Integer[].class) {
                                                                                                            return rg3.b;
                                                                                                        }
                                                                                                        if (cls2 == Long[].class) {
                                                                                                            return ug3.b;
                                                                                                        }
                                                                                                        if (String[].class == cls2) {
                                                                                                            return qh3.d;
                                                                                                        }
                                                                                                        if (BigDecimal[].class == cls2) {
                                                                                                            return pf3.b;
                                                                                                        }
                                                                                                        if (Object[].class.isAssignableFrom(cls2)) {
                                                                                                            if (cls2 == Object[].class) {
                                                                                                                return ee3.e;
                                                                                                            }
                                                                                                            Class<?> componentType = cls2.getComponentType();
                                                                                                            return Modifier.isFinal(componentType.getModifiers()) ? new fe3(componentType, null) : new ee3(componentType);
                                                                                                        }
                                                                                                        if (cls2 == UUID.class) {
                                                                                                            return th3.b;
                                                                                                        }
                                                                                                        if (cls2 == Locale.class) {
                                                                                                            return gh3.b;
                                                                                                        }
                                                                                                        if (cls2 == Currency.class) {
                                                                                                            return gg3.c;
                                                                                                        }
                                                                                                        if (TimeZone.class.isAssignableFrom(cls2)) {
                                                                                                            return rh3.b;
                                                                                                        }
                                                                                                        if (ke2.class.isAssignableFrom(cls2)) {
                                                                                                            return new zg3();
                                                                                                        }
                                                                                                        if (cls2 == URI.class || cls2 == URL.class || cls2 == File.class || ZoneId.class.isAssignableFrom(cls2) || Charset.class.isAssignableFrom(cls2)) {
                                                                                                            return sh3.c;
                                                                                                        }
                                                                                                        be3 be3VarC2 = c(cls2.getName(), cls2);
                                                                                                        if (be3VarC2 != null) {
                                                                                                            return be3VarC2;
                                                                                                        }
                                                                                                        ip ipVar = new ip();
                                                                                                        Class clsA = this.a.a(cls2);
                                                                                                        if (clsA != null) {
                                                                                                            this.b.getBeanInfo(ipVar, clsA);
                                                                                                        }
                                                                                                        if (Date.class.isAssignableFrom(cls2)) {
                                                                                                            return (ipVar.z == null && ipVar.A == null) ? hg3.p : new hg3(ipVar.z, ipVar.A);
                                                                                                        }
                                                                                                        if (Calendar.class.isAssignableFrom(cls2)) {
                                                                                                            return (ipVar.z == null && ipVar.A == null) ? bg3.p : new bg3(ipVar.z, ipVar.A);
                                                                                                        }
                                                                                                        if (ZonedDateTime.class == cls2) {
                                                                                                            return (ipVar.z == null && ipVar.A == null) ? uh3.q : new uh3(ipVar.z, ipVar.A);
                                                                                                        }
                                                                                                        if (OffsetDateTime.class == cls2) {
                                                                                                            return jh3.c(ipVar.z, ipVar.A);
                                                                                                        }
                                                                                                        if (LocalDateTime.class == cls2) {
                                                                                                            return (ipVar.z == null && ipVar.A == null) ? eh3.p : new eh3(ipVar.z, ipVar.A);
                                                                                                        }
                                                                                                        if (LocalDate.class == cls2) {
                                                                                                            return dh3.c(ipVar.z, ipVar.A);
                                                                                                        }
                                                                                                        if (LocalTime.class == cls2) {
                                                                                                            return (ipVar.z == null && ipVar.A == null) ? fh3.p : new fh3(ipVar.z, ipVar.A);
                                                                                                        }
                                                                                                        if (OffsetTime.class == cls2) {
                                                                                                            return (ipVar.z == null && ipVar.A == null) ? kh3.p : new kh3(ipVar.z, ipVar.A);
                                                                                                        }
                                                                                                        if (Instant.class == cls2) {
                                                                                                            return (ipVar.z == null && ipVar.A == null) ? ng3.p : new ng3(ipVar.z, ipVar.A);
                                                                                                        }
                                                                                                        if (Duration.class == cls2) {
                                                                                                            return sh3.c;
                                                                                                        }
                                                                                                        if (StackTraceElement.class == cls2) {
                                                                                                            ce3 ce3Var = c;
                                                                                                            if (ce3Var != null) {
                                                                                                                return ce3Var;
                                                                                                            }
                                                                                                            ce3 ce3Var2 = new ce3(StackTraceElement.class, null, null, 0L, Arrays.asList(ai3.b("fileName", String.class, new ne3()), ai3.e("lineNumber", new oe3()), ai3.b("className", String.class, new pe3()), ai3.b("methodName", String.class, new qe3())));
                                                                                                            c = ce3Var2;
                                                                                                            return ce3Var2;
                                                                                                        }
                                                                                                        if (Class.class == cls2) {
                                                                                                            return eg3.b;
                                                                                                        }
                                                                                                        if (Method.class == cls2) {
                                                                                                            return new ce3(Method.class, null, null, 0L, Arrays.asList(ai3.b("declaringClass", Class.class, new re3()), ai3.b("name", String.class, new se3()), ai3.b("parameterTypes", Class[].class, new he3())));
                                                                                                        }
                                                                                                        if (Field.class == cls2) {
                                                                                                            return new ce3(Method.class, null, null, 0L, Arrays.asList(ai3.b("declaringClass", Class.class, new ie3()), ai3.b("name", String.class, new je3())));
                                                                                                        }
                                                                                                        if (ParameterizedType.class.isAssignableFrom(cls2)) {
                                                                                                            return ai3.f(ParameterizedType.class, ai3.b("actualTypeArguments", Type[].class, new ke3()), ai3.b("ownerType", Type.class, new le3()), ai3.b("rawType", Type.class, new me3()));
                                                                                                        }
                                                                                                    }
                                                                                                    return null;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return new na(cls);
                                }
                            }
                        }
                    }
                    return new yg3(new ge3());
                }
                return ri2.k(type, cls);
            }
            return null;
        }
        return vh3.b;
    }
}
