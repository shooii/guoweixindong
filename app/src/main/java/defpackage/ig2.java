package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.UUID;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ig2 implements Closeable {
    public static final long r = ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask;
    public static final char[] s = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final ig2$a a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final Charset f;
    public final char g;
    public final int h;
    public boolean i;
    public int j;
    public int k;
    public Object l;
    public IdentityHashMap m;
    public ig2$c n;
    public String o;
    public boolean p;
    public int q;

    public ig2(ig2$a ig2_a, iu4 iu4Var, boolean z, Charset charset) {
        this.a = ig2_a;
        this.f = charset;
        this.d = z;
        this.b = !z && charset == StandardCharsets.UTF_8;
        this.c = !z && charset == StandardCharsets.UTF_16;
        boolean z2 = (z || (ig2_a.k & ig2$b.UseSingleQuotes.mask) == 0) ? false : true;
        this.e = z2;
        this.g = z2 ? '\'' : '\"';
        long j = ig2_a.k;
        this.h = (ig2$b.LargeObject.mask & j) != 0 ? 1073741824 : 67108864;
        this.p = (j & ig2$b.PrettyFormat.mask) != 0;
    }

    public static boolean o0(GenericArrayType genericArrayType, Class cls) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof ParameterizedType) {
            genericComponentType = ((ParameterizedType) genericComponentType).getRawType();
        }
        if (cls.isArray()) {
            return cls.getComponentType().equals(genericComponentType);
        }
        return false;
    }

    public static ig2 q0() {
        ig2$a ig2_a = new ig2$a(ce2.C);
        if (md2.c == 8) {
            return (md2.f == null || md2.p || md2.r) ? new lg2(ig2_a) : new mg2(ig2_a);
        }
        if ((ce2.g & ig2$b.OptimizedForAscii.mask) != 0) {
            if (md2.z == null) {
                return new og2(ig2_a);
            }
            Function function = ce2.n;
            return function != null ? (ig2) function.apply(ig2_a) : new pg2(ig2_a);
        }
        Function function2 = ce2.o;
        if (function2 != null) {
            return (ig2) function2.apply(ig2_a);
        }
        return (md2.f == null || md2.y == null || md2.z == null) ? new kg2(ig2_a) : new ng2(ig2_a);
    }

    public static ig2 r0(ig2$a ig2_a) {
        if (ig2_a == null) {
            ig2_a = ce2.e();
        }
        if (md2.c == 8) {
            return (md2.f == null || md2.p || md2.r) ? new lg2(ig2_a) : new mg2(ig2_a);
        }
        if ((ig2_a.k & ig2$b.OptimizedForAscii.mask) == 0) {
            Function function = ce2.o;
            return function != null ? (ig2) function.apply(ig2_a) : new kg2(ig2_a);
        }
        if (md2.z == null) {
            return new og2(ig2_a);
        }
        Function function2 = ce2.n;
        return function2 != null ? (ig2) function2.apply(ig2_a) : new pg2(ig2_a);
    }

    public static ig2 s0(ig2$b... ig2_bArr) {
        ig2$a ig2_aF = ce2.f(ig2_bArr);
        if (md2.c == 8) {
            return (md2.f == null || md2.p || md2.r) ? new lg2(ig2_aF) : new mg2(ig2_aF);
        }
        if ((ig2_aF.k & ig2$b.OptimizedForAscii.mask) == 0) {
            Function function = ce2.o;
            return function != null ? (ig2) function.apply(ig2_aF) : new kg2(ig2_aF);
        }
        if (md2.z == null) {
            return new og2(ig2_aF);
        }
        Function function2 = ce2.n;
        return function2 != null ? (ig2) function2.apply(ig2_aF) : new pg2(ig2_aF);
    }

    public static ig2 t0(ig2$b... ig2_bArr) {
        return new jg2(new ig2$a(ce2.C, ig2_bArr), null);
    }

    public static ig2 u0() {
        ig2$a ig2_aE = ce2.e();
        if (md2.z == null) {
            return new og2(ig2_aE);
        }
        Function function = ce2.n;
        return function != null ? (ig2) function.apply(ig2_aE) : new pg2(ig2_aE);
    }

    public static ig2 v0(ig2$a ig2_a) {
        if (md2.z == null) {
            return new og2(ig2_a);
        }
        Function function = ce2.n;
        return function != null ? (ig2) function.apply(ig2_a) : new pg2(ig2_a);
    }

    public final String A0(String str, Object obj) {
        ig2$c ig2_c;
        ig2$c ig2_c2;
        if ((this.a.k & ig2$b.ReferenceDetection.mask) != 0 && obj != Collections.EMPTY_LIST && obj != Collections.EMPTY_SET) {
            this.n = new ig2$c(this.n, str);
            if (obj == this.l) {
                ig2_c2 = ig2$c.g;
            } else {
                IdentityHashMap identityHashMap = this.m;
                if (identityHashMap == null || (ig2_c = (ig2$c) identityHashMap.get(obj)) == null) {
                    IdentityHashMap identityHashMap2 = this.m;
                    if (identityHashMap2 == null) {
                        identityHashMap2 = new IdentityHashMap(8);
                        this.m = identityHashMap2;
                    }
                    identityHashMap2.put(obj, this.n);
                } else {
                    ig2_c2 = ig2_c;
                }
            }
            return ig2_c2.toString();
        }
        return null;
    }

    public final void A1(long j) {
        if (this.i) {
            this.i = false;
        } else {
            T0();
        }
        q1(j);
    }

    public final void B0(Object obj) {
        this.l = obj;
        this.n = ig2$c.g;
    }

    public void B1(String str) {
        boolean z = false;
        if (this.i) {
            this.i = false;
        } else {
            T0();
        }
        boolean z2 = (this.a.k & ig2$b.UnquoteFieldName.mask) != 0;
        if (!z2 || (str.indexOf(this.g) < 0 && str.indexOf(92) < 0)) {
            z = z2;
        }
        if (z) {
            L1(str);
        } else {
            S1(str);
        }
    }

    public abstract void C0();

    public void C1(Object obj) {
        if (this.i) {
            this.i = false;
        } else {
            T0();
        }
        J0(obj);
    }

    public void D0(int i) {
        throw new ae2("UnsupportedOperation");
    }

    public abstract void D1(byte[] bArr);

    public abstract void E0();

    public void E1(byte[] bArr, long j) {
        throw new ae2("UnsupportedOperation");
    }

    public abstract void F0(ie2 ie2Var);

    public abstract void F1(char[] cArr);

    public abstract void G0(List list);

    public void G1() {
        L1("null");
    }

    public void H0(Map map) {
        if (map == null) {
            G1();
            return;
        }
        long j = ig2$b.ReferenceDetection.mask | ig2$b.PrettyFormat.mask | ig2$b.NotWriteEmptyArray.mask | ig2$b.NotWriteDefaultValue.mask;
        ig2$a ig2_a = this.a;
        if ((j & ig2_a.k) != 0) {
            ig2_a.l(map.getClass()).write(this, map, null, null, 0L);
            return;
        }
        I0('{');
        boolean z = true;
        for (Map$Entry map$Entry : map.entrySet()) {
            if (!z) {
                I0(',');
            }
            J0(map$Entry.getKey());
            I0(':');
            J0(map$Entry.getValue());
            z = false;
        }
        I0('}');
    }

    public final void H1() {
        if ((this.a.k & (ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullNumberAsZero.mask)) != 0) {
            m1(0);
        } else {
            G1();
        }
    }

    public abstract void I0(char c);

    public abstract void I1(OffsetDateTime offsetDateTime);

    public void J0(Object obj) {
        if (obj == null) {
            G1();
        } else {
            Class<?> cls = obj.getClass();
            this.a.m(cls, cls).write(this, obj, null, null, 0L);
        }
    }

    public void J1(byte b) {
        throw new ae2("UnsupportedOperation");
    }

    public void K0() {
        L1((this.a.k & (ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask)) != 0 ? "[]" : "null");
    }

    public abstract void K1(char c);

    public abstract void L0(byte[] bArr);

    public abstract void L1(String str);

    public abstract void M0(BigInteger bigInteger, long j);

    public abstract void M1(byte[] bArr);

    public void N0(byte[] bArr) {
        if (bArr == null) {
            K0();
            return;
        }
        if ((this.a.k & ig2$b.WriteByteArrayAsBase64.mask) != 0) {
            L0(bArr);
            return;
        }
        C0();
        for (int i = 0; i < bArr.length; i++) {
            if (i != 0) {
                T0();
            }
            m1(bArr[i]);
        }
        e();
    }

    public final void N1(char[] cArr) {
        O1(cArr, 0, cArr.length);
    }

    public void O0(boolean z) {
        if ((this.a.k & ig2$b.WriteBooleanAsNumber.mask) != 0) {
            I0(z ? '1' : '0');
        } else {
            L1(z ? "true" : "false");
        }
    }

    public void O1(char[] cArr, int i, int i2) {
        throw new ae2("UnsupportedOperation");
    }

    public void P0(boolean[] zArr) {
        if (zArr == null) {
            K0();
            return;
        }
        C0();
        for (int i = 0; i < zArr.length; i++) {
            if (i != 0) {
                T0();
            }
            O0(zArr[i]);
        }
        e();
    }

    public abstract void P1(String str);

    public final void Q0() {
        if ((this.a.k & (ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullBooleanAsFalse.mask)) != 0) {
            O0(false);
        } else {
            G1();
        }
    }

    public final boolean Q1(int i, Object obj) {
        String strY0 = y0(i, obj);
        if (strY0 == null) {
            return false;
        }
        P1(strY0);
        w0(obj);
        return true;
    }

    public abstract byte[] R(Charset charset);

    public abstract void R0(char c);

    public final void R1(Reader reader) {
        K1(this.g);
        try {
            char[] cArr = new char[2048];
            while (true) {
                int i = reader.read(cArr, 0, 2048);
                if (i < 0) {
                    K1(this.g);
                    return;
                } else if (i > 0) {
                    V1(cArr, 0, i, false);
                }
            }
        } catch (Exception e) {
            od2.a("read string from reader error", e);
        }
    }

    public final ig2$a S() {
        return this.a;
    }

    public abstract void S0();

    public abstract void S1(String str);

    public final long T() {
        return this.a.k;
    }

    public abstract void T0();

    public void T1(List list) {
        C0();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                T0();
            }
            S1((String) list.get(i));
        }
        e();
    }

    public final long U(long j) {
        return this.a.k | j;
    }

    public abstract void U0(int i, int i2, int i3, int i4, int i5, int i6);

    public abstract void U1(char[] cArr, int i, int i2);

    public final be3 V(Class cls) {
        ig2$a ig2_a = this.a;
        return ig2_a.a.j(cls, cls, (ig2_a.k & ig2$b.FieldBased.mask) != 0);
    }

    public abstract void V0(int i, int i2, int i3, int i4, int i5, int i6);

    public abstract void V1(char[] cArr, int i, int i2, boolean z);

    public final be3 W(Type type, Class cls) {
        ig2$a ig2_a = this.a;
        return ig2_a.a.j(type, cls, (ig2_a.k & ig2$b.FieldBased.mask) != 0);
    }

    public abstract void W0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z);

    public abstract void W1(String[] strArr);

    public final boolean X(long j) {
        ig2$a ig2_a = this.a;
        return ig2_a.n || (ig2_a.k & j) != 0;
    }

    public abstract void X0(int i, int i2, int i3);

    public void X1() {
        String str;
        long j = this.a.k;
        if (((ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullStringAsEmpty.mask) & j) != 0) {
            str = (j & ig2$b.UseSingleQuotes.mask) != 0 ? "''" : "\"\"";
        } else {
            str = "null";
        }
        L1(str);
    }

    public final boolean Y(boolean z) {
        ig2$a ig2_a = this.a;
        if (ig2_a.n) {
            return true;
        }
        return z && (ig2_a.k & ig2$b.IgnoreNonFieldGetter.mask) != 0;
    }

    public abstract void Y0(int i, int i2, int i3);

    public void Y1(String str) {
        S1(str);
    }

    public final boolean Z() {
        return (this.a.k & ig2$b.BeanToArray.mask) != 0;
    }

    public abstract void Z0(BigDecimal bigDecimal, long j, DecimalFormat decimalFormat);

    public abstract void Z1(int i, int i2, int i3);

    public final void a(ig2$b ig2_b, boolean z) {
        this.a.a(ig2_b, z);
    }

    public final boolean a0(long j) {
        return (this.a.k & j) != 0;
    }

    public abstract void a1(double d);

    public void a2(String str) {
        throw new ae2("UnsupportedOperation");
    }

    public final boolean b(Object obj) {
        IdentityHashMap identityHashMap = this.m;
        return identityHashMap != null && identityHashMap.containsKey(obj);
    }

    public final boolean b0(ig2$b ig2_b) {
        return (ig2_b.mask & this.a.k) != 0;
    }

    public final void b1(double d, DecimalFormat decimalFormat) {
        if (decimalFormat == null || this.d) {
            a1(d);
        } else if (Double.isNaN(d) || Double.isInfinite(d)) {
            G1();
        } else {
            L1(decimalFormat.format(d));
        }
    }

    public boolean b2(byte[] bArr, long j) {
        throw new ae2("UnsupportedOperation");
    }

    public final boolean c0() {
        return (this.a.k & ig2$b.IgnoreErrorGetter.mask) != 0;
    }

    public abstract void c1(double[] dArr);

    public abstract void c2(UUID uuid);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public final boolean d0() {
        return (this.a.k & ig2$b.ReferenceDetection.mask) != 0;
    }

    public final void d1(double[] dArr, DecimalFormat decimalFormat) {
        if (decimalFormat == null || this.d) {
            c1(dArr);
            return;
        }
        if (dArr == null) {
            G1();
            return;
        }
        C0();
        for (int i = 0; i < dArr.length; i++) {
            if (i != 0) {
                T0();
            }
            L1(decimalFormat.format(dArr[i]));
        }
        e();
    }

    public abstract void d2(ZonedDateTime zonedDateTime);

    public abstract void e();

    public final boolean e0(Object obj) {
        return ((this.a.k & ig2$b.ReferenceDetection.mask) == 0 || obj == null || yh3.n(obj.getClass())) ? false : true;
    }

    public void e1(Enum r7) {
        if (r7 == null) {
            G1();
            return;
        }
        long j = this.a.k;
        if ((ig2$b.WriteEnumUsingToString.mask & j) != 0) {
            S1(r7.toString());
        } else if ((j & ig2$b.WriteEnumsUsingName.mask) != 0) {
            S1(r7.name());
        } else {
            m1(r7.ordinal());
        }
    }

    public final boolean f0() {
        return this.b;
    }

    public abstract void f1(float f);

    public final boolean g0(Object obj, Class cls, long j) {
        Class<?> cls2;
        if (obj == null || (cls2 = obj.getClass()) == cls) {
            return false;
        }
        long j2 = j | this.a.k;
        if ((ig2$b.WriteClassName.mask & j2) == 0) {
            return false;
        }
        if ((ig2$b.NotWriteHashMapArrayListClassName.mask & j2) == 0 || cls2 != HashMap.class) {
            return (j2 & ig2$b.NotWriteRootClassName.mask) == 0 || obj != this.l;
        }
        return false;
    }

    public final void g1(float f, DecimalFormat decimalFormat) {
        if (decimalFormat == null || this.d) {
            f1(f);
        } else if (Float.isNaN(f) || Float.isInfinite(f)) {
            G1();
        } else {
            L1(decimalFormat.format(f));
        }
    }

    public final boolean h0() {
        return (this.a.k & ig2$b.WriteNulls.mask) != 0;
    }

    public abstract void h1(float[] fArr);

    public abstract void i();

    public final boolean i0(Object obj) {
        Class<?> cls;
        long j = this.a.k;
        if ((ig2$b.WriteClassName.mask & j) == 0) {
            return false;
        }
        if ((ig2$b.NotWriteHashMapArrayListClassName.mask & j) == 0 || obj == null || !((cls = obj.getClass()) == HashMap.class || cls == ArrayList.class)) {
            return (j & ig2$b.NotWriteRootClassName.mask) == 0 || obj != this.l;
        }
        return false;
    }

    public final void i1(float[] fArr, DecimalFormat decimalFormat) {
        if (decimalFormat == null || this.d) {
            h1(fArr);
        }
        if (fArr == null) {
            G1();
            return;
        }
        C0();
        for (int i = 0; i < fArr.length; i++) {
            if (i != 0) {
                T0();
            }
            L1(decimalFormat.format(fArr[i]));
        }
        e();
    }

    public abstract int j(OutputStream outputStream, Charset charset);

    public final boolean j0(Object obj, long j) {
        Class<?> cls;
        long j2 = j | this.a.k;
        if ((ig2$b.WriteClassName.mask & j2) == 0) {
            return false;
        }
        if ((ig2$b.NotWriteHashMapArrayListClassName.mask & j2) == 0 || obj == null || !((cls = obj.getClass()) == HashMap.class || cls == ArrayList.class)) {
            return (j2 & ig2$b.NotWriteRootClassName.mask) == 0 || obj != this.l;
        }
        return false;
    }

    public abstract void j1(byte[] bArr);

    public void k(Writer writer) {
        try {
            writer.write(toString());
            this.k = 0;
        } catch (IOException e) {
            od2.a("flushTo error", e);
        }
    }

    public final boolean k0(Object obj, Class cls) {
        Class<?> cls2;
        long j = this.a.k;
        if ((ig2$b.WriteClassName.mask & j) == 0 || obj == null || (cls2 = obj.getClass()) == cls) {
            return false;
        }
        if ((ig2$b.NotWriteHashMapArrayListClassName.mask & j) == 0 || !(cls2 == HashMap.class || cls2 == ArrayList.class)) {
            return (j & ig2$b.NotWriteRootClassName.mask) == 0 || obj != this.l;
        }
        return false;
    }

    public void k1(Instant instant) {
        if (instant == null) {
            G1();
        } else {
            S1(DateTimeFormatter.ISO_INSTANT.format(instant));
        }
    }

    public abstract byte[] l();

    public final boolean l0(Object obj, Class cls, long j) {
        Class<?> cls2;
        if (obj == null || (cls2 = obj.getClass()) == cls) {
            return false;
        }
        long j2 = j | this.a.k;
        if ((ig2$b.WriteClassName.mask & j2) == 0) {
            return false;
        }
        if ((ig2$b.NotWriteHashMapArrayListClassName.mask & j2) != 0) {
            if (cls2 == HashMap.class) {
                if (cls == null || cls == Object.class || cls == Map.class || cls == AbstractMap.class) {
                    return false;
                }
            } else if (cls2 == ArrayList.class) {
                return false;
            }
        }
        return (j2 & ig2$b.NotWriteRootClassName.mask) == 0 || obj != this.l;
    }

    public abstract void l1(short s2);

    public final boolean m0(Object obj, Type type) {
        Class<?> cls;
        long j = this.a.k;
        if ((ig2$b.WriteClassName.mask & j) == 0 || obj == null) {
            return false;
        }
        Class<?> cls2 = obj.getClass();
        if (type instanceof Class) {
            cls = (Class) type;
        } else {
            if (type instanceof GenericArrayType) {
                if (o0((GenericArrayType) type, cls2)) {
                    return false;
                }
            } else if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                if (rawType instanceof Class) {
                    cls = (Class) rawType;
                }
            }
            cls = null;
        }
        if (cls2 == cls) {
            return false;
        }
        if ((ig2$b.NotWriteHashMapArrayListClassName.mask & j) == 0 || !(cls2 == HashMap.class || cls2 == ArrayList.class)) {
            return (j & ig2$b.NotWriteRootClassName.mask) == 0 || obj != this.l;
        }
        return false;
    }

    public abstract void m1(int i);

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    public final boolean n0(Object obj, Type type, long j) {
        Class<?> cls;
        long j2 = j | this.a.k;
        if ((ig2$b.WriteClassName.mask & j2) == 0 || obj == null) {
            return false;
        }
        Class<?> cls2 = obj.getClass();
        if (type instanceof Class) {
            cls = (Class) type;
        } else if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                cls = (Class) rawType;
            } else {
                cls = null;
            }
        } else {
            cls = null;
        }
        if (cls2 == cls) {
            return false;
        }
        if ((ig2$b.NotWriteHashMapArrayListClassName.mask & j2) != 0) {
            if (cls2 == HashMap.class) {
                if (cls == null || cls == Object.class || cls == Map.class || cls == AbstractMap.class) {
                    return false;
                }
            } else if (cls2 == ArrayList.class) {
                return false;
            }
        }
        return (j2 & ig2$b.NotWriteRootClassName.mask) == 0 || obj != this.l;
    }

    public final void n1(int i, String str) {
        if (str == null || this.d) {
            m1(i);
        } else {
            S1(String.format(str, Integer.valueOf(i)));
        }
    }

    public abstract void o1(Integer num);

    public final int p0() {
        return this.j;
    }

    public abstract void p1(int[] iArr);

    public abstract void q1(long j);

    public abstract void r1(Long l);

    public abstract void s1(long[] jArr);

    public abstract void t1(byte b);

    public abstract void u1(LocalDate localDate);

    public abstract void v1(LocalDateTime localDateTime);

    public final void w0(Object obj) {
        ig2$c ig2_c = this.n;
        if (ig2_c == null || (this.a.k & ig2$b.ReferenceDetection.mask) == 0 || obj == Collections.EMPTY_LIST || obj == Collections.EMPTY_SET) {
            return;
        }
        this.n = ig2_c.a;
    }

    public final boolean w1(LocalDate localDate, ig2$a ig2_a) {
        if (ig2_a.g || ig2_a.e) {
            long epochMilli = LocalDateTime.of(localDate, LocalTime.MIN).atZone(ig2_a.q()).toInstant().toEpochMilli();
            if (!ig2_a.e) {
                epochMilli /= 1000;
            }
            q1(epochMilli);
            return true;
        }
        DateTimeFormatter dateTimeFormatterH = ig2_a.h();
        if (dateTimeFormatterH == null) {
            return false;
        }
        S1(ig2_a.s() ? dateTimeFormatterH.format(LocalDateTime.of(localDate, LocalTime.MIN)) : dateTimeFormatterH.format(localDate));
        return true;
    }

    public final boolean x0(Object obj) {
        IdentityHashMap identityHashMap = this.m;
        return (identityHashMap == null || identityHashMap.remove(obj) == null) ? false : true;
    }

    public abstract void x1(LocalTime localTime);

    public final String y0(int i, Object obj) {
        ig2$c ig2_c;
        ig2$c ig2_c2;
        ig2$c ig2_c3;
        if ((this.a.k & ig2$b.ReferenceDetection.mask) != 0 && obj != Collections.EMPTY_LIST && obj != Collections.EMPTY_SET) {
            if (i == 0) {
                ig2$c ig2_c4 = this.n;
                ig2_c = ig2_c4.e;
                if (ig2_c == null) {
                    ig2_c = new ig2$c(this.n, i);
                    ig2_c4.e = ig2_c;
                }
            } else if (i == 1) {
                ig2$c ig2_c5 = this.n;
                ig2_c = ig2_c5.f;
                if (ig2_c == null) {
                    ig2_c = new ig2$c(this.n, i);
                    ig2_c5.f = ig2_c;
                }
            } else {
                ig2_c = new ig2$c(this.n, i);
            }
            this.n = ig2_c;
            if (obj == this.l) {
                ig2_c3 = ig2$c.g;
            } else {
                IdentityHashMap identityHashMap = this.m;
                if (identityHashMap == null || (ig2_c2 = (ig2$c) identityHashMap.get(obj)) == null) {
                    IdentityHashMap identityHashMap2 = this.m;
                    if (identityHashMap2 == null) {
                        identityHashMap2 = new IdentityHashMap(8);
                        this.m = identityHashMap2;
                    }
                    identityHashMap2.put(obj, this.n);
                } else {
                    ig2_c3 = ig2_c2;
                }
            }
            return ig2_c3.toString();
        }
        return null;
    }

    public void y1(long j) {
        q1(j);
    }

    public final String z0(gm1 gm1Var, Object obj) {
        IdentityHashMap identityHashMap;
        if ((this.a.k & ig2$b.ReferenceDetection.mask) != 0 && obj != Collections.EMPTY_LIST && obj != Collections.EMPTY_SET) {
            ig2$c ig2_c = this.n;
            ig2$c ig2_c2 = ig2$c.g;
            this.n = ig2_c == ig2_c2 ? gm1Var.g() : gm1Var.f(ig2_c);
            if (obj == this.l || ((identityHashMap = this.m) != null && (ig2_c2 = (ig2$c) identityHashMap.get(obj)) != null)) {
                return ig2_c2.toString();
            }
            IdentityHashMap identityHashMap2 = this.m;
            if (identityHashMap2 == null) {
                identityHashMap2 = new IdentityHashMap(8);
                this.m = identityHashMap2;
            }
            identityHashMap2.put(obj, this.n);
        }
        return null;
    }

    public final void z1(int i) {
        if (this.i) {
            this.i = false;
        } else {
            T0();
        }
        m1(i);
    }
}
