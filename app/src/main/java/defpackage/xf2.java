package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.Closeable;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class xf2 implements Closeable {
    public final xf2$c a;
    public List b;
    public int c;
    public char d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public byte k;
    public short l;
    public byte m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public String s;
    public Object t;
    public boolean u;
    public char[] v;

    public xf2(xf2$c xf2_c) {
        this.a = xf2_c;
    }

    public static char R(int i, int i2) {
        int[] iArr = ce2.u;
        return (char) ((iArr[i] * 16) + iArr[i2]);
    }

    public static char S(int i, int i2, int i3, int i4) {
        int[] iArr = ce2.u;
        return (char) ((iArr[i] * 4096) + (iArr[i2] * 256) + (iArr[i3] * 16) + iArr[i4]);
    }

    public static xf2 e1(InputStream inputStream, Charset charset, xf2$c xf2_c) {
        if (charset == StandardCharsets.UTF_8 || charset == null) {
            return new dg2(xf2_c, inputStream);
        }
        if (charset == StandardCharsets.UTF_16) {
            return new bg2(xf2_c, inputStream);
        }
        me2.a("not support charset ", charset);
        return null;
    }

    public static xf2 f1(Reader reader, xf2$c xf2_c) {
        return new bg2(xf2_c, reader);
    }

    public static xf2 g1(String str) {
        ToIntFunction toIntFunction;
        Predicate predicate;
        str.getClass();
        xf2$c xf2_cB = ce2.b();
        Function function = md2.z;
        if (function != null && (toIntFunction = md2.y) != null && (predicate = md2.B) != null) {
            try {
                if (toIntFunction.applyAsInt(str) == 0) {
                    byte[] bArr = (byte[]) function.apply(str);
                    if (predicate.test(bArr)) {
                        return new yf2(xf2_cB, str, bArr, 0, bArr.length);
                    }
                }
            } catch (Exception unused) {
                he2.a("unsafe get String.coder error");
                return null;
            }
        }
        int length = str.length();
        return md2.c == 8 ? new bg2(xf2_cB, str, md2.b(str), 0, length) : new bg2(xf2_cB, str, 0, length);
    }

    public static xf2 h1(String str, xf2$c xf2_c) {
        ToIntFunction toIntFunction;
        if (str == null || xf2_c == null) {
            throw null;
        }
        Function function = md2.z;
        if (function != null && (toIntFunction = md2.y) != null) {
            try {
                if (toIntFunction.applyAsInt(str) == 0) {
                    byte[] bArr = (byte[]) function.apply(str);
                    Throwable th = ce2.a;
                    return new yf2(xf2_c, str, bArr, 0, bArr.length);
                }
            } catch (Exception unused) {
                he2.a("unsafe get String.coder error");
                return null;
            }
        }
        int length = str.length();
        char[] cArrB = md2.c == 8 ? md2.b(str) : str.toCharArray();
        Throwable th2 = ce2.a;
        return new bg2(xf2_c, str, cArrB, 0, length);
    }

    public static xf2 i1(byte[] bArr) {
        Predicate predicate = md2.B;
        boolean zTest = predicate != null ? predicate.test(bArr) : false;
        xf2$c xf2_cB = ce2.b();
        return zTest ? new yf2(xf2_cB, null, bArr, 0, bArr.length) : new dg2(xf2_cB, null, bArr, 0, bArr.length);
    }

    public static xf2 j1(byte[] bArr, int i, int i2, Charset charset) {
        xf2$c xf2_cB = ce2.b();
        if (charset == StandardCharsets.UTF_8) {
            return new dg2(xf2_cB, null, bArr, i, i2);
        }
        if (charset == StandardCharsets.UTF_16) {
            return new bg2(xf2_cB, bArr, i, i2);
        }
        if (charset == StandardCharsets.US_ASCII || charset == StandardCharsets.ISO_8859_1) {
            return new yf2(xf2_cB, null, bArr, i, i2);
        }
        me2.a("not support charset ", charset);
        return null;
    }

    public static xf2 k1(byte[] bArr, int i, int i2, Charset charset, xf2$c xf2_c) {
        boolean zBooleanValue;
        if (charset != StandardCharsets.UTF_8) {
            if (charset == StandardCharsets.UTF_16) {
                return new bg2(xf2_c, bArr, i, i2);
            }
            if (charset == StandardCharsets.US_ASCII || charset == StandardCharsets.ISO_8859_1) {
                Throwable th = ce2.a;
                return new yf2(xf2_c, null, bArr, i, i2);
            }
            me2.a("not support charset ", charset);
            return null;
        }
        if (i == 0 && bArr.length == i2) {
            return l1(bArr, xf2_c);
        }
        MethodHandle methodHandle = md2.A;
        if (methodHandle != null) {
            try {
                zBooleanValue = (Boolean) methodHandle.invoke(bArr, 0, bArr.length).booleanValue();
            } catch (Throwable unused) {
                zBooleanValue = true;
            }
        } else {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            Throwable th2 = ce2.a;
            return new dg2(xf2_c, null, bArr, i, i2);
        }
        Throwable th3 = ce2.a;
        return new yf2(xf2_c, null, bArr, i, i2);
    }

    public static xf2 l1(byte[] bArr, xf2$c xf2_c) {
        Predicate predicate = md2.B;
        if (predicate != null ? predicate.test(bArr) : false) {
            Throwable th = ce2.a;
            return new yf2(xf2_c, null, bArr, 0, bArr.length);
        }
        Throwable th2 = ce2.a;
        return new dg2(xf2_c, null, bArr, 0, bArr.length);
    }

    public static xf2 m1(char[] cArr, int i, int i2) {
        return new bg2(ce2.b(), null, cArr, i, i2);
    }

    public static xf2 n1(char[] cArr, int i, int i2, xf2$c xf2_c) {
        Throwable th = ce2.a;
        return new bg2(xf2_c, null, cArr, i, i2);
    }

    public static xf2 o1(char[] cArr, xf2$c xf2_c) {
        return new bg2(xf2_c, null, cArr, 0, cArr.length);
    }

    public static xf2 p1(byte[] bArr) {
        return new ag2(ce2.b(), bArr, 0, bArr.length);
    }

    public static boolean x0(char c) {
        if (c >= 'A' && c <= 'Z') {
            return true;
        }
        if ((c >= 'a' && c <= 'z') || c == '_' || c == '$') {
            return true;
        }
        return (c >= '0' && c <= '9') || c > 127;
    }

    public boolean A0() {
        return false;
    }

    public final Object[] A1(Type[] typeArr) {
        if (Z0()) {
            return null;
        }
        if (!P0()) {
            he2.a(s0("syntax error"));
            return null;
        }
        Object[] objArr = new Object[typeArr.length];
        boolean z = false;
        for (int i = 0; i < typeArr.length; i++) {
            if (i != 0) {
                if (O0()) {
                    z = true;
                    break;
                }
                if (w0()) {
                    break;
                }
            }
            objArr[i] = r1(typeArr[i]);
            if (i == typeArr.length - 1) {
                z = true;
            }
        }
        if (z) {
            return objArr;
        }
        he2.a(s0("syntax error"));
        return null;
    }

    public final void A2(Object obj, xf2$d... xf2_dArr) {
        long j = 0;
        for (xf2$d xf2_d : xf2_dArr) {
            j |= xf2_d.mask;
        }
        z2(obj, j);
    }

    public abstract boolean B0();

    public abstract BigDecimal B1();

    public abstract OffsetDateTime B2();

    public boolean C0() {
        char c = this.d;
        if (c == '+' || c == '-') {
            return true;
        }
        switch (c) {
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
                return true;
            default:
                return false;
        }
    }

    public BigInteger C1() {
        x2();
        return a0();
    }

    public abstract String C2();

    public boolean D0() {
        return this.d == '{';
    }

    public byte[] D1() {
        if (this.d == 'x') {
            return P1();
        }
        if (F0()) {
            String strE2 = E2();
            if (strE2.isEmpty()) {
                return null;
            }
            if ((this.a.p & xf2$d.Base64StringAsByteArray.mask) != 0) {
                return Base64.getDecoder().decode(strE2);
            }
            he2.a(s0("not support input ".concat(strE2)));
            return null;
        }
        if (!P0()) {
            he2.a(s0("not support read binary"));
            return null;
        }
        byte[] bArrCopyOf = new byte[64];
        int i = 0;
        while (this.d != ']') {
            if (i == bArrCopyOf.length) {
                int length = bArrCopyOf.length;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, length + (length >> 1));
            }
            bArrCopyOf[i] = (byte) T1();
            i++;
        }
        N0();
        Q0();
        return Arrays.copyOf(bArrCopyOf, i);
    }

    public abstract String D2();

    public abstract boolean E0();

    public Boolean E1() {
        if (B0()) {
            u2();
            return null;
        }
        boolean zF1 = F1();
        if (zF1 || !this.h) {
            return Boolean.valueOf(zF1);
        }
        return null;
    }

    public abstract String E2();

    public boolean F0() {
        char c = this.d;
        return c == '\"' || c == '\'';
    }

    public abstract boolean F1();

    public String[] F2() {
        if (this.d == 'n' && Z0()) {
            return null;
        }
        if (!P0()) {
            char c = this.d;
            if (c != '\"' && c != '\'') {
                he2.a(s0("not support input"));
                return null;
            }
            String strE2 = E2();
            if (strE2.isEmpty()) {
                return null;
            }
            he2.a(s0("not support input ".concat(strE2)));
            return null;
        }
        int i = 0;
        String[] strArr = null;
        while (!O0()) {
            if (w0()) {
                he2.a(s0("input end"));
                return null;
            }
            if (strArr == null) {
                strArr = new String[16];
            } else if (i == strArr.length) {
                strArr = (String[]) Arrays.copyOf(strArr, strArr.length << 1);
            }
            strArr[i] = E2();
            i++;
        }
        if (strArr == null) {
            strArr = new String[0];
        }
        Q0();
        return strArr.length == i ? strArr : (String[]) Arrays.copyOf(strArr, i);
    }

    public final boolean G0(long j) {
        return ((this.a.p | j) & xf2$d.SupportAutoType.mask) != 0;
    }

    public char G1() {
        String strE2 = E2();
        if (strE2 != null && !strE2.isEmpty()) {
            return strE2.charAt(0);
        }
        this.h = true;
        return (char) 0;
    }

    public long G2() {
        return I2();
    }

    public final boolean H0() {
        return (this.a.p & xf2$d.SupportArrayToBean.mask) != 0;
    }

    public final Double H1() {
        if (Z0()) {
            return null;
        }
        this.h = false;
        double dI1 = I1();
        if (this.h) {
            return null;
        }
        return Double.valueOf(dI1);
    }

    public abstract UUID H2();

    public final boolean I0(long j) {
        return ((this.a.p | j) & xf2$d.SupportArrayToBean.mask) != 0;
    }

    public abstract double I1();

    public abstract long I2();

    public final boolean J0() {
        return (this.a.p & xf2$d.SupportSmartMatch.mask) != 0;
    }

    public abstract String J1();

    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    public ZonedDateTime J2() {
        LocalDateTime localDateTimeOf;
        if (z0()) {
            long jV1 = V1();
            if (this.a.g) {
                jV1 *= 1000;
            }
            return Instant.ofEpochMilli(jV1).atZone(this.a.q());
        }
        if (!F0()) {
            ne2.a("TODO : ", this.d);
            return null;
        }
        xf2$c xf2_c = this.a;
        if (xf2_c.a == null || xf2_c.b || xf2_c.c || xf2_c.e || xf2_c.h) {
            int iN0 = n0();
            switch (iN0) {
                case 8:
                    LocalDate localDateA2 = a2();
                    if (localDateA2 == null) {
                        localDateTimeOf = null;
                    } else {
                        localDateTimeOf = LocalDateTime.of(localDateA2, LocalTime.MIN);
                    }
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
                case 9:
                    LocalDate localDateB2 = b2();
                    if (localDateB2 == null) {
                        localDateTimeOf = null;
                    } else {
                        localDateTimeOf = LocalDateTime.of(localDateB2, LocalTime.MIN);
                    }
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
                case 10:
                    LocalDate localDateY1 = Y1();
                    if (localDateY1 == null) {
                        localDateTimeOf = null;
                    } else {
                        localDateTimeOf = LocalDateTime.of(localDateY1, LocalTime.MIN);
                    }
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
                case 11:
                    localDateTimeOf = LocalDateTime.of(Z1(), LocalTime.MIN);
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
                case 12:
                case 13:
                case 14:
                case 15:
                default:
                    ZonedDateTime zonedDateTimeK2 = K2(iN0);
                    if (zonedDateTimeK2 != null) {
                        return zonedDateTimeK2;
                    }
                    localDateTimeOf = null;
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
                case 16:
                    localDateTimeOf = f2();
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
                case 17:
                    localDateTimeOf = g2();
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
                case 18:
                    localDateTimeOf = h2();
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
                case 19:
                    localDateTimeOf = i2();
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
                case 20:
                    localDateTimeOf = j2();
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    }
                    break;
            }
        }
        String strE2 = E2();
        if (strE2.isEmpty() || "null".equals(strE2)) {
            return null;
        }
        DateTimeFormatter dateTimeFormatterF = this.a.f();
        if (dateTimeFormatterF != null) {
            return !this.a.j ? ZonedDateTime.of(LocalDate.parse(strE2, dateTimeFormatterF), LocalTime.MIN, this.a.q()) : ZonedDateTime.of(LocalDateTime.parse(strE2, dateTimeFormatterF), this.a.q());
        }
        if (!h52.i(strE2)) {
            return ZonedDateTime.parse(strE2);
        }
        long j = Long.parseLong(strE2);
        if (this.a.g) {
            j *= 1000;
        }
        return Instant.ofEpochMilli(j).atZone(this.a.q());
    }

    public final boolean K0(long j) {
        return ((this.a.p | j) & xf2$d.SupportSmartMatch.mask) != 0;
    }

    public abstract long K1();

    public abstract ZonedDateTime K2(int i);

    public final boolean L0() {
        return this.u;
    }

    public abstract long L1();

    public void L2(xf2$f xf2_f) {
        this.c = xf2_f.a;
        this.d = (char) xf2_f.b;
    }

    public xf2$f M0() {
        return new xf2$f(this.c, this.d);
    }

    public final String M1() {
        L1();
        return c0();
    }

    public final void M2(boolean z) {
        this.u = z;
    }

    public abstract void N0();

    public Float N1() {
        if (Z0()) {
            return null;
        }
        this.h = false;
        float fO1 = O1();
        if (this.h) {
            return null;
        }
        return Float.valueOf(fO1);
    }

    public abstract void N2();

    public abstract boolean O0();

    public abstract float O1();

    public abstract boolean O2();

    public abstract boolean P0();

    public abstract byte[] P1();

    public abstract void P2();

    public abstract boolean Q0();

    public abstract boolean Q1();

    public int Q2() {
        if (P0()) {
            return Integer.MAX_VALUE;
        }
        he2.a(s0("illegal input, expect '[', but " + this.d));
        return 0;
    }

    public abstract boolean R0();

    public Instant R1() {
        if (Z0()) {
            return null;
        }
        if (C0()) {
            long jV1 = V1();
            if (this.a.g) {
                jV1 *= 1000;
            }
            return Instant.ofEpochMilli(jV1);
        }
        if (D0()) {
            return (Instant) j0(Instant.class).createInstance(y2(), 0L);
        }
        ZonedDateTime zonedDateTimeJ2 = J2();
        if (zonedDateTimeJ2 == null) {
            return null;
        }
        return Instant.ofEpochSecond(zonedDateTimeJ2.toEpochSecond(), zonedDateTimeJ2.toLocalTime().getNano());
    }

    public final int R2(List list) {
        if (list.size() == 1) {
            Object obj = list.get(0);
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
        }
        me2.a("parseLong error, field : value ", list);
        return 0;
    }

    public boolean S0(byte b) {
        throw new ae2("UnsupportedOperation");
    }

    public abstract Integer S1();

    public final int S2(String str) {
        if (h52.i(str)) {
            return Integer.parseInt(str);
        }
        me2.a("parseInt error, value : ", str);
        return 0;
    }

    public w63 T(Class cls, long j, long j2) {
        return null;
    }

    public abstract boolean T0(char c);

    public abstract int T1();

    public final long T2(String str) {
        if (h52.i(str)) {
            return Long.parseLong(str);
        }
        if (str.length() > 10 && str.length() < 40) {
            try {
                return bo0.v0(str, this.a.o);
            } catch (ae2 | DateTimeException unused) {
            }
        }
        he2.a("parseLong error, value : ".concat(str));
        return 0L;
    }

    public final char U() {
        return this.d;
    }

    public abstract boolean U0(char c, char c2, char c3);

    public abstract Long U1();

    public final long U2(Map map) {
        Object obj = map.get("val");
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        me2.a("parseLong error, value : ", map);
        return 0L;
    }

    public final BigDecimal V(ie2 ie2Var) {
        BigDecimal bigDecimal = ie2Var.getBigDecimal("value");
        if (bigDecimal == null) {
            bigDecimal = ie2Var.getBigDecimal("$numberDecimal");
        }
        if (bigDecimal != null) {
            return bigDecimal;
        }
        me2.a("can not cast to decimal ", ie2Var);
        return null;
    }

    public abstract boolean V0(char c, char c2, char c3, char c4);

    public abstract long V1();

    public final Number V2(List list) {
        if (list.size() != 1) {
            return null;
        }
        Object obj = list.get(0);
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return c55.M((String) obj);
        }
        return null;
    }

    public void W() {
        N0();
    }

    public abstract boolean W0(char c, char c2, char c3, char c4, char c5);

    public long[] W1() {
        if (Z0()) {
            return null;
        }
        if (!P0()) {
            if (!F0()) {
                he2.a(s0("TODO"));
                return null;
            }
            String strE2 = E2();
            if (strE2.isEmpty()) {
                return null;
            }
            he2.a(s0("not support input ".concat(strE2)));
            return null;
        }
        long[] jArrCopyOf = new long[8];
        int i = 0;
        while (!O0()) {
            if (w0()) {
                he2.a(s0("input end"));
                return null;
            }
            if (i == jArrCopyOf.length) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, jArrCopyOf.length << 1);
            }
            jArrCopyOf[i] = V1();
            i++;
        }
        Q0();
        return i == jArrCopyOf.length ? jArrCopyOf : Arrays.copyOf(jArrCopyOf, i);
    }

    public final Number W2(Map map) {
        Object obj = map.get("val");
        if (obj instanceof Number) {
            return (Number) obj;
        }
        return null;
    }

    public final void X(Class cls) {
        if ((this.a.p & xf2$d.ErrorOnNoneSerializable.mask) == 0 || Serializable.class.isAssignableFrom(cls)) {
            return;
        }
        he2.a("not support none-Serializable, class ".concat(cls.getName()));
    }

    public abstract boolean X0(char c, char c2, char c3, char c4, char c5, char c6);

    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    public LocalDate X1() {
        LocalDateTime localDateTimeI2;
        if (Z0()) {
            return null;
        }
        if (z0()) {
            long jV1 = V1();
            if (this.a.g) {
                jV1 *= 1000;
            }
            return Instant.ofEpochMilli(jV1).atZone(this.a.q()).toLocalDate();
        }
        xf2$c xf2_c = this.a;
        if (xf2_c.a == null || xf2_c.b || xf2_c.c || xf2_c.e || xf2_c.h) {
            int iN0 = n0();
            if (iN0 == 19) {
                localDateTimeI2 = i2();
            } else if (iN0 != 20) {
                switch (iN0) {
                    case 8:
                        LocalDate localDateA2 = a2();
                        if (localDateA2 != null) {
                            localDateTimeI2 = LocalDateTime.of(localDateA2, LocalTime.MIN);
                        } else {
                            localDateTimeI2 = null;
                        }
                        break;
                    case 9:
                        LocalDate localDateB2 = b2();
                        if (localDateB2 != null) {
                            localDateTimeI2 = LocalDateTime.of(localDateB2, LocalTime.MIN);
                        } else {
                            localDateTimeI2 = null;
                        }
                        break;
                    case 10:
                        LocalDate localDateY1 = Y1();
                        if (localDateY1 != null) {
                            localDateTimeI2 = LocalDateTime.of(localDateY1, LocalTime.MIN);
                        } else {
                            localDateTimeI2 = null;
                        }
                        break;
                    case 11:
                        LocalDate localDateZ1 = Z1();
                        if (localDateZ1 != null) {
                            localDateTimeI2 = LocalDateTime.of(localDateZ1, LocalTime.MIN);
                        } else {
                            localDateTimeI2 = null;
                        }
                        break;
                    default:
                        if (iN0 <= 20) {
                            localDateTimeI2 = null;
                        } else {
                            localDateTimeI2 = k2(iN0);
                        }
                        break;
                }
            } else {
                localDateTimeI2 = j2();
            }
            if (localDateTimeI2 != null) {
                return localDateTimeI2.toLocalDate();
            }
        }
        String strE2 = E2();
        if (!strE2.isEmpty() && !"null".equals(strE2)) {
            DateTimeFormatter dateTimeFormatterF = this.a.f();
            if (dateTimeFormatterF != null) {
                return this.a.j ? LocalDateTime.parse(strE2, dateTimeFormatterF).toLocalDate() : LocalDate.parse(strE2, dateTimeFormatterF);
            }
            if (h52.i(strE2)) {
                return Instant.ofEpochMilli(Long.parseLong(strE2)).atZone(this.a.q()).toLocalDate();
            }
            he2.a("not support input : ".concat(strE2));
        }
        return null;
    }

    public final String X2(List list) {
        ig2 ig2VarQ0 = ig2.q0();
        ig2VarQ0.B0(list);
        ig2VarQ0.G0(list);
        return ig2VarQ0.toString();
    }

    public final long Y(long j) {
        return this.a.p | j;
    }

    public boolean Y0() {
        throw new ae2("UnsupportedOperation");
    }

    public abstract LocalDate Y1();

    public final String Y2(Map map) {
        ig2 ig2VarQ0 = ig2.q0();
        ig2VarQ0.B0(map);
        ig2VarQ0.H0(map);
        return ig2VarQ0.toString();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    public final BigDecimal Z() {
        int[] iArr;
        int i;
        BigDecimal bigDecimal;
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        if (this.h) {
            return null;
        }
        byte b = this.k;
        if (b == 1) {
            int i4 = this.o;
            if (i4 == 0 && this.p == 0 && (i = this.q) >= 0) {
                return BigDecimal.valueOf(this.j ? -i : i);
            }
            int i5 = this.n;
            if (i5 != 0) {
                iArr = new int[]{i5, i4, this.p, this.q};
            } else if (i4 == 0) {
                int i6 = this.q;
                long j = ((long) i6) & 4294967295L;
                int i7 = this.p;
                long j2 = 4294967295L & ((long) i7);
                if (j2 <= 2147483647L) {
                    long j3 = (j2 << 32) + j;
                    if (this.j) {
                        j3 = -j3;
                    }
                    return BigDecimal.valueOf(j3);
                }
                iArr = new int[]{i7, i6};
            } else {
                iArr = new int[]{i4, this.p, this.q};
            }
            return new BigDecimal((BigInteger) xf2$b.a.apply(Integer.valueOf(this.j ? -1 : 1), iArr));
        }
        if (b != 2) {
            if (b == 3) {
                try {
                    return c55.M(this.s);
                } catch (NumberFormatException e) {
                    od2.a(s0("read decimal error, value " + this.s), e);
                    return null;
                }
            }
            if (b == 4) {
                return this.i ? BigDecimal.ONE : BigDecimal.ZERO;
            }
            if (b != 6) {
                if (b == 8) {
                    return c55.M(this.s);
                }
                tf2.a("TODO : ", this.k);
                return null;
            }
            ie2 ie2Var = (ie2) this.t;
            BigDecimal bigDecimal2 = ie2Var.getBigDecimal("value");
            if (bigDecimal2 == null) {
                bigDecimal2 = ie2Var.getBigDecimal("$numberDecimal");
            }
            if (bigDecimal2 != null) {
                return bigDecimal2;
            }
            tf2.a("TODO : ", this.k);
            return null;
        }
        if (this.l == 0 && this.n == 0 && this.o == 0) {
            int i8 = this.p;
            if (i8 != 0 || (i3 = this.q) < 0) {
                long j4 = ((long) this.q) & 4294967295L;
                long j5 = ((long) i8) & 4294967295L;
                if (j5 <= 2147483647L) {
                    long j6 = (j5 << 32) + j4;
                    if (this.j) {
                        j6 = -j6;
                    }
                    bigDecimal = BigDecimal.valueOf(j6, this.m);
                } else {
                    bigDecimal = null;
                }
            } else {
                if (this.j) {
                    i3 = -i3;
                }
                bigDecimal = BigDecimal.valueOf(i3, this.m);
            }
        } else {
            bigDecimal = null;
        }
        if (bigDecimal == null) {
            int i9 = this.n;
            if (i9 == 0) {
                int i10 = this.o;
                if (i10 == 0) {
                    int i11 = this.p;
                    if (i11 == 0) {
                        iArr3 = new int[]{this.q};
                    } else {
                        iArr2 = new int[]{i11, this.q};
                    }
                    if (this.j) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                    bigDecimal = new BigDecimal((BigInteger) xf2$b.a.apply(Integer.valueOf(i2), iArr3), this.m);
                } else {
                    iArr2 = new int[]{i10, this.p, this.q};
                }
            } else {
                iArr2 = new int[]{i9, this.o, this.p, this.q};
            }
            iArr3 = iArr2;
            if (this.j) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            bigDecimal = new BigDecimal((BigInteger) xf2$b.a.apply(Integer.valueOf(i2), iArr3), this.m);
        }
        if (this.l == 0) {
            return bigDecimal;
        }
        return c55.J(Double.parseDouble(bigDecimal.toPlainString() + "E" + ((int) this.l)));
    }

    public abstract boolean Z0();

    public abstract LocalDate Z1();

    public final void a(ri1 ri1Var, Object obj, oe2 oe2Var) {
        List arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        arrayList.add(new xf2$e(ri1Var, obj, ri1Var.b, oe2Var));
    }

    public final BigInteger a0() {
        Number numberI0 = i0();
        if (numberI0 == null) {
            return null;
        }
        return numberI0 instanceof BigInteger ? (BigInteger) numberI0 : BigInteger.valueOf(numberI0.longValue());
    }

    public abstract boolean a1();

    public abstract LocalDate a2();

    public final void b(Collection collection, int i, oe2 oe2Var) {
        List arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        arrayList.add(new xf2$e(null, collection, Integer.valueOf(i), oe2Var));
    }

    public final xf2$c b0() {
        return this.a;
    }

    public abstract boolean b1();

    public abstract LocalDate b2();

    public abstract String c0();

    public abstract boolean c1();

    /* JADX WARN: Type inference failed for: r4v10, types: [java.time.LocalDateTime] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.time.LocalDateTime] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.time.LocalDateTime] */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.time.LocalDateTime] */
    public LocalDateTime c2() {
        if (z0()) {
            return Instant.ofEpochMilli(V1()).atZone(this.a.q()).toLocalDateTime();
        }
        xf2$c xf2_c = this.a;
        if (xf2_c.a == null || xf2_c.b || xf2_c.c || xf2_c.e || xf2_c.h) {
            int iN0 = n0();
            switch (iN0) {
                case 8:
                    LocalDate localDateA2 = a2();
                    if (localDateA2 == null) {
                        return null;
                    }
                    return LocalDateTime.of(localDateA2, LocalTime.MIN);
                case 9:
                    LocalDate localDateB2 = b2();
                    if (localDateB2 == null) {
                        return null;
                    }
                    return LocalDateTime.of(localDateB2, LocalTime.MIN);
                case 10:
                    LocalDate localDateY1 = Y1();
                    if (localDateY1 == null) {
                        return null;
                    }
                    return LocalDateTime.of(localDateY1, LocalTime.MIN);
                case 11:
                    LocalDate localDateZ1 = Z1();
                    if (localDateZ1 == null) {
                        return null;
                    }
                    return LocalDateTime.of(localDateZ1, LocalTime.MIN);
                case 16:
                    return f2();
                case 17:
                    LocalDateTime localDateTimeG2 = g2();
                    if (localDateTimeG2 != null) {
                        return localDateTimeG2;
                    }
                    break;
                case 18:
                    LocalDateTime localDateTimeH2 = h2();
                    if (localDateTimeH2 != null) {
                        return localDateTimeH2;
                    }
                    break;
                case 19:
                    LocalDateTime localDateTimeI2 = i2();
                    if (localDateTimeI2 != null) {
                        return localDateTimeI2;
                    }
                    break;
                case 20:
                    LocalDateTime localDateTimeJ2 = j2();
                    if (localDateTimeJ2 != null) {
                        return localDateTimeJ2;
                    }
                    ZonedDateTime zonedDateTimeK2 = K2(iN0);
                    if (zonedDateTimeK2 != null) {
                        return zonedDateTimeK2.toLocalDateTime();
                    }
                    break;
                case JSONToken.SET /* 21 */:
                case JSONToken.TREE_SET /* 22 */:
                case JSONToken.UNDEFINED /* 23 */:
                case JSONToken.SEMI /* 24 */:
                case JSONToken.DOT /* 25 */:
                case JSONToken.HEX /* 26 */:
                case 27:
                case 28:
                case 29:
                    LocalDateTime localDateTimeK2 = k2(iN0);
                    if (localDateTimeK2 != null) {
                        return localDateTimeK2;
                    }
                    ZonedDateTime zonedDateTimeK3 = K2(iN0);
                    if (zonedDateTimeK3 != null) {
                        ZoneId zoneIdQ = this.a.q();
                        return !zonedDateTimeK3.getZone().equals(zoneIdQ) ? zonedDateTimeK3.toInstant().atZone(zoneIdQ).toLocalDateTime() : zonedDateTimeK3.toLocalDateTime();
                    }
                    break;
            }
        }
        String strE2 = E2();
        if (strE2.isEmpty() || "null".equals(strE2)) {
            this.h = true;
            return null;
        }
        DateTimeFormatter dateTimeFormatterF = this.a.f();
        if (dateTimeFormatterF != null) {
            return !this.a.j ? LocalDateTime.of(LocalDate.parse(strE2, dateTimeFormatterF), LocalTime.MIN) : LocalDateTime.parse(strE2, dateTimeFormatterF);
        }
        if (h52.i(strE2)) {
            long j = Long.parseLong(strE2);
            if (this.a.g) {
                j *= 1000;
            }
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(j), this.a.q());
        }
        if (!strE2.startsWith("/Date(") || !strE2.endsWith(")/")) {
            if (strE2.equals("0000-00-00 00:00:00")) {
                this.h = true;
                return null;
            }
            he2.a(s0("read LocalDateTime error ".concat(strE2)));
            return null;
        }
        String strSubstring = strE2.substring(6, strE2.length() - 2);
        int iIndexOf = strSubstring.indexOf(43);
        if (iIndexOf == -1) {
            iIndexOf = strSubstring.indexOf(45);
        }
        if (iIndexOf != -1) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(strSubstring)), this.a.q());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public final int d0() {
        int i;
        switch (this.k) {
            case 1:
                if (this.o == 0 && this.p == 0 && (i = this.q) != Integer.MIN_VALUE) {
                    return this.j ? -i : i;
                }
                Number numberI0 = i0();
                if (!(numberI0 instanceof Long)) {
                    return numberI0.intValue();
                }
                long jLongValue = numberI0.longValue();
                if (jLongValue >= -2147483648L && jLongValue <= 2147483647L) {
                    return (int) jLongValue;
                }
                he2.a(s0("integer overflow " + jLongValue));
                return 0;
            case 2:
                return i0().intValue();
            case 3:
                return S2(this.s);
            case 4:
                return this.i ? 1 : 0;
            case 5:
                if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) == 0) {
                    return 0;
                }
                he2.a(s0("int value not support input null"));
                return 0;
            case 6:
                Number numberW2 = W2((Map) this.t);
                if (numberW2 != null) {
                    return numberW2.intValue();
                }
                return 0;
            case 7:
                return R2((List) this.t);
            default:
                tf2.a("TODO : ", this.k);
                return 0;
        }
    }

    public abstract boolean d1();

    public abstract LocalDateTime d2();

    public final void e(Map map, Object obj, oe2 oe2Var) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (map instanceof LinkedHashMap) {
            map.put(obj, null);
        }
        this.b.add(new xf2$e(null, map, obj, oe2Var));
    }

    public final Long e0() {
        int[] iArr;
        int i;
        switch (this.k) {
            case 1:
                int i2 = this.o;
                if (i2 == 0 && this.p == 0 && (i = this.q) != Integer.MIN_VALUE) {
                    if (this.j) {
                        i = -i;
                    }
                    return Long.valueOf(i);
                }
                int i3 = this.n;
                if (i3 != 0) {
                    iArr = new int[]{i3, i2, this.p, this.q};
                } else if (i2 == 0) {
                    int i4 = this.p;
                    if (i4 == Integer.MIN_VALUE && this.q == 0 && !this.j) {
                        return Long.MIN_VALUE;
                    }
                    int i5 = this.q;
                    long j = ((long) i5) & 4294967295L;
                    long j2 = 4294967295L & ((long) i4);
                    if (j2 <= 2147483647L) {
                        long j3 = (j2 << 32) + j;
                        if (this.j) {
                            j3 = -j3;
                        }
                        return Long.valueOf(j3);
                    }
                    iArr = new int[]{i4, i5};
                } else {
                    iArr = new int[]{i2, this.p, this.q};
                }
                return Long.valueOf(((BigInteger) xf2$b.a.apply(Integer.valueOf(this.j ? -1 : 1), iArr)).longValue());
            case 2:
                return Long.valueOf(i0().longValue());
            case 3:
                return Long.valueOf(T2(this.s));
            case 4:
                return Long.valueOf(this.i ? 1L : 0L);
            case 6:
                Number numberW2 = W2((Map) this.t);
                if (numberW2 != null) {
                    return Long.valueOf(numberW2.longValue());
                }
            case 5:
                return null;
            default:
                he2.a("TODO");
                return null;
        }
    }

    public abstract LocalDateTime e2();

    public final long f0() {
        int i;
        switch (this.k) {
            case 1:
                if (this.o == 0 && this.p == 0 && (i = this.q) != Integer.MIN_VALUE) {
                    return this.j ? -i : i;
                }
                return i0().longValue();
            case 2:
                return i0().longValue();
            case 3:
                return T2(this.s);
            case 4:
                return this.i ? 1L : 0L;
            case 5:
                if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) == 0) {
                    return 0L;
                }
                he2.a(s0("long value not support input null"));
                return 0L;
            case 6:
                return U2((Map) this.t);
            case 7:
                return R2((List) this.t);
            default:
                he2.a("TODO");
                return 0L;
        }
    }

    public abstract LocalDateTime f2();

    public final Locale g0() {
        return this.a.i();
    }

    public abstract LocalDateTime g2();

    public abstract long h0();

    public abstract LocalDateTime h2();

    public final void i(Object[] objArr, int i, oe2 oe2Var) {
        List arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        arrayList.add(new xf2$e(null, objArr, Integer.valueOf(i), oe2Var));
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0280  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:182:0x02de  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0082, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00aa, please report this as an issue */
    public final Number i0() {
        int[] iArr;
        int i;
        BigDecimal bigDecimalValueOf;
        int[] iArr2;
        int[] iArr3;
        BigDecimal bigDecimal;
        long j;
        byte b;
        int i2;
        int i3;
        int i4;
        int[] iArr4;
        int[] iArr5;
        BigDecimal bigDecimal2;
        byte b2;
        short s;
        if (this.h) {
            return null;
        }
        byte b3 = this.k;
        boolean z = false;
        switch (b3) {
            case 1:
            case 11:
                int i5 = this.n;
                if (i5 == 0 && this.o == 0 && this.p == 0 && (i = this.q) != Integer.MIN_VALUE) {
                    if (this.j) {
                        if (i < 0) {
                            return Long.valueOf(-(((long) i) & 4294967295L));
                        }
                        i = -i;
                    } else if (i < 0) {
                        return Long.valueOf(((long) i) & 4294967295L);
                    }
                    return b3 == 11 ? Long.valueOf(i) : Integer.valueOf(i);
                }
                if (i5 == 0) {
                    int i6 = this.o;
                    if (i6 == 0) {
                        int i7 = this.q;
                        long j2 = ((long) i7) & 4294967295L;
                        int i8 = this.p;
                        long j3 = ((long) i8) & 4294967295L;
                        if (j3 <= 2147483647L) {
                            long j4 = (j3 << 32) + j2;
                            if (this.j) {
                                j4 = -j4;
                            }
                            return Long.valueOf(j4);
                        }
                        iArr = new int[]{i8, i7};
                    } else {
                        iArr = new int[]{i6, this.p, this.q};
                    }
                } else {
                    iArr = new int[]{i5, this.o, this.p, this.q};
                }
                return (Number) xf2$b.a.apply(Integer.valueOf(this.j ? -1 : 1), iArr);
            case 2:
                if (this.n == 0 && this.o == 0) {
                    int i9 = this.p;
                    if (i9 != 0 || (i2 = this.q) < 0) {
                        long j5 = ((long) this.q) & 4294967295L;
                        long j6 = ((long) i9) & 4294967295L;
                        if (j6 <= 2147483647L) {
                            long j7 = (j6 << 32) + j5;
                            if (this.j) {
                                j7 = -j7;
                            }
                            if (this.l == 0) {
                                long j8 = this.a.p;
                                if ((xf2$d.UseBigDecimalForFloats.mask & j8) != 0) {
                                    if (j7 < 0) {
                                        j7 = -j7;
                                        z = true;
                                    }
                                    int iM = h52.m(j7);
                                    char[] cArr = this.v;
                                    if (cArr == null) {
                                        cArr = new char[20];
                                        this.v = cArr;
                                    }
                                    h52.h(j7, iM, cArr);
                                    return Float.valueOf(c55.h(z, iM - this.m, this.v, iM));
                                }
                                if ((j8 & xf2$d.UseBigDecimalForDoubles.mask) != 0) {
                                    if (j7 < 0) {
                                        j = -j7;
                                        z = true;
                                    } else {
                                        j = j7;
                                    }
                                    if (j < 4503599627370496L) {
                                        byte b4 = this.m;
                                        if (b4 > 0) {
                                            double[] dArr = ce2.w;
                                            if (b4 < dArr.length) {
                                                return Double.valueOf(j7 / dArr[b4]);
                                            }
                                        }
                                        if (b4 < 0) {
                                            double[] dArr2 = ce2.w;
                                            if (b4 > (-dArr2.length)) {
                                                return Double.valueOf(j7 * dArr2[-b4]);
                                            }
                                        }
                                    }
                                    if (j < 10000000000000000L) {
                                        b = Command.INFO_FW_CHECKSUM;
                                    } else if (j < 100000000000000000L) {
                                        b = 17;
                                    } else {
                                        b = j < 1000000000000000000L ? (byte) 18 : Command.INFO_ANC_GAIN_NUM;
                                    }
                                    char[] cArr2 = this.v;
                                    if (cArr2 == null) {
                                        cArr2 = new char[20];
                                        this.v = cArr2;
                                    }
                                    h52.h(j, b, cArr2);
                                    return Double.valueOf(c55.f(z, b - this.m, this.v, b));
                                }
                            }
                            bigDecimalValueOf = BigDecimal.valueOf(j7, this.m);
                        } else {
                            bigDecimalValueOf = null;
                        }
                    } else {
                        if (this.j) {
                            i2 = -i2;
                        }
                        if (this.l == 0) {
                            long j9 = this.a.p;
                            if ((xf2$d.UseBigDecimalForFloats.mask & j9) != 0) {
                                byte b5 = this.m;
                                switch (b5) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                        return Float.valueOf((float) (((double) i2) / ce2.w[b5]));
                                }
                            }
                            if ((j9 & xf2$d.UseBigDecimalForDoubles.mask) != 0) {
                                if (i2 == 0) {
                                    return ce2.x;
                                }
                                byte b6 = this.m;
                                switch (b6) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                        return Double.valueOf(((double) i2) / ce2.w[b6]);
                                }
                            }
                        }
                        bigDecimalValueOf = BigDecimal.valueOf(i2, this.m);
                    }
                } else {
                    bigDecimalValueOf = null;
                }
                if (bigDecimalValueOf == null) {
                    int i10 = this.n;
                    if (i10 == 0) {
                        int i11 = this.o;
                        if (i11 == 0) {
                            iArr3 = new int[]{this.p, this.q};
                        } else {
                            iArr2 = new int[]{i11, this.p, this.q};
                        }
                        bigDecimal = new BigDecimal((BigInteger) xf2$b.a.apply(Integer.valueOf(this.j ? -1 : 1), iArr3), this.m - this.l);
                        if (this.l != 0) {
                            return Double.valueOf(bigDecimal.doubleValue());
                        }
                        bigDecimalValueOf = bigDecimal;
                    } else {
                        iArr2 = new int[]{i10, this.o, this.p, this.q};
                    }
                    iArr3 = iArr2;
                    bigDecimal = new BigDecimal((BigInteger) xf2$b.a.apply(Integer.valueOf(this.j ? -1 : 1), iArr3), this.m - this.l);
                    if (this.l != 0) {
                        return Double.valueOf(bigDecimal.doubleValue());
                    }
                    bigDecimalValueOf = bigDecimal;
                }
                if (this.l == 0) {
                    long j10 = this.a.p;
                    if ((xf2$d.UseBigDecimalForFloats.mask & j10) != 0) {
                        return Float.valueOf(bigDecimalValueOf.floatValue());
                    }
                    return (j10 & xf2$d.UseBigDecimalForDoubles.mask) != 0 ? Double.valueOf(bigDecimalValueOf.doubleValue()) : bigDecimalValueOf;
                }
                return Double.valueOf(Double.parseDouble(bigDecimalValueOf.toPlainString() + "E" + ((int) this.l)));
            case 3:
                return Long.valueOf(T2(this.s));
            case 4:
                return Integer.valueOf(this.i ? 1 : 0);
            case 5:
                return null;
            case 6:
                return W2((Map) this.t);
            case 7:
                return V2((List) this.t);
            case 8:
                return this.m > 0 ? c55.M(this.s) : new BigInteger(this.s);
            case 9:
                if (this.n != 0 || this.o != 0 || this.p != 0 || (i3 = this.q) < 0) {
                    he2.a(s0("shortValue overflow"));
                    return null;
                }
                if (this.j) {
                    i3 = -i3;
                }
                return Byte.valueOf((byte) i3);
            case 10:
                if (this.n != 0 || this.o != 0 || this.p != 0 || (i4 = this.q) < 0) {
                    he2.a(s0("shortValue overflow"));
                    return null;
                }
                if (this.j) {
                    i4 = -i4;
                }
                return Short.valueOf((short) i4);
            case 12:
            case 13:
                int i12 = this.n;
                if (i12 == 0) {
                    int i13 = this.o;
                    if (i13 == 0) {
                        int i14 = this.p;
                        if (i14 == 0) {
                            iArr5 = new int[]{this.q};
                        } else {
                            iArr4 = new int[]{i14, this.q};
                        }
                        bigDecimal2 = new BigDecimal((BigInteger) xf2$b.a.apply(Integer.valueOf(this.j ? -1 : 1), iArr5), this.m);
                        b2 = this.k;
                        s = this.l;
                        if (b2 == 12) {
                            if (s != 0) {
                                return Float.valueOf(bigDecimal2.floatValue());
                            }
                            return Float.valueOf(Float.parseFloat(bigDecimal2 + "E" + ((int) this.l)));
                        }
                        if (s != 0) {
                            return Double.valueOf(bigDecimal2.doubleValue());
                        }
                        return Double.valueOf(Double.parseDouble(bigDecimal2 + "E" + ((int) this.l)));
                    }
                    iArr4 = new int[]{i13, this.p, this.q};
                } else {
                    iArr4 = new int[]{i12, this.o, this.p, this.q};
                }
                iArr5 = iArr4;
                bigDecimal2 = new BigDecimal((BigInteger) xf2$b.a.apply(Integer.valueOf(this.j ? -1 : 1), iArr5), this.m);
                b2 = this.k;
                s = this.l;
                if (b2 == 12) {
                    if (s != 0) {
                        return Float.valueOf(bigDecimal2.floatValue());
                    }
                    return Float.valueOf(Float.parseFloat(bigDecimal2 + "E" + ((int) this.l)));
                }
                if (s != 0) {
                    return Double.valueOf(bigDecimal2.doubleValue());
                }
                return Double.valueOf(Double.parseDouble(bigDecimal2 + "E" + ((int) this.l)));
            default:
                tf2.a("TODO : ", this.k);
                return null;
        }
    }

    public abstract LocalDateTime i2();

    public final void j(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        long j2;
        long j3;
        int i4 = i2 - i;
        if (this.m > 0) {
            i4--;
        }
        if (i4 > 38) {
            he2.a("number too large : ".concat(new String(bArr, i, i4)));
            return;
        }
        int i5 = i4 % 9;
        int i6 = i + (i5 != 0 ? i5 : 9);
        int i7 = i + 1;
        char c = (char) bArr[i];
        if (c == '.') {
            c = (char) bArr[i7];
            i7 = i + 2;
            i3 = i6 + 1;
        } else {
            i3 = i6;
        }
        int i8 = c - '0';
        while (i7 < i6) {
            char c2 = (char) bArr[i7];
            if (c2 == '.') {
                i7++;
                c2 = (char) bArr[i7];
                i3++;
                if (i6 < i2) {
                    i6++;
                }
            }
            i8 = (i8 * 10) + (c2 - '0');
            i7++;
        }
        this.q = i8;
        while (i3 < i2) {
            int i9 = i3 + 9;
            int i10 = i3 + 1;
            char c3 = (char) bArr[i3];
            if (c3 == '.') {
                int i11 = i3 + 2;
                c3 = (char) bArr[i10];
                i3 += 10;
                i10 = i11;
                i9 = i3;
            } else {
                i3 = i9;
            }
            int i12 = c3 - '0';
            while (i10 < i9) {
                char c4 = (char) bArr[i10];
                if (c4 == '.') {
                    i10++;
                    c4 = (char) bArr[i10];
                    i3++;
                    i9++;
                }
                i12 = (i12 * 10) + (c4 - '0');
                i10++;
            }
            long j4 = 4294967295L;
            long j5 = ((long) i12) & 4294967295L;
            long j6 = 0;
            int i13 = 3;
            while (i13 >= 0) {
                if (i13 == 0) {
                    j2 = j4;
                    j3 = (1000000000 * (((long) this.n) & j2)) + j6;
                    this.n = (int) j3;
                } else if (i13 == 1) {
                    j2 = j4;
                    j3 = (1000000000 * (((long) this.o) & j2)) + j6;
                    this.o = (int) j3;
                } else if (i13 == 2) {
                    j2 = j4;
                    j3 = (1000000000 * (((long) this.p) & j2)) + j6;
                    this.p = (int) j3;
                } else {
                    if (i13 != 3) {
                        throw new ArithmeticException("BigInteger would overflow supported range");
                    }
                    j2 = j4;
                    j3 = (1000000000 * (((long) this.q) & j2)) + j6;
                    this.q = (int) j3;
                }
                j6 = j3 >>> 32;
                i13--;
                j4 = j2;
            }
            long j7 = j4;
            long j8 = (((long) this.q) & j7) + j5;
            this.q = (int) j8;
            long j9 = j8 >>> 32;
            for (int i14 = 2; i14 >= 0; i14--) {
                if (i14 == 0) {
                    j = (((long) this.n) & j7) + j9;
                    this.n = (int) j;
                } else if (i14 == 1) {
                    j = (((long) this.o) & j7) + j9;
                    this.o = (int) j;
                } else if (i14 == 2) {
                    j = (((long) this.p) & j7) + j9;
                    this.p = (int) j;
                } else {
                    if (i14 != 3) {
                        throw new ArithmeticException("BigInteger would overflow supported range");
                    }
                    j = (((long) this.q) & j7) + j9;
                    this.q = (int) j;
                }
                j9 = j >>> 32;
            }
        }
    }

    public final w63 j0(Type type) {
        xf2$c xf2_c = this.a;
        return xf2_c.w.q(type, (xf2_c.p & xf2$d.FieldBased.mask) != 0);
    }

    public abstract LocalDateTime j2();

    public final void k(char[] cArr, int i, int i2) {
        int i3;
        long j;
        char c;
        long j2;
        int i4 = i2 - i;
        if (this.m > 0) {
            i4--;
        }
        if (i4 > 38) {
            he2.a("number too large : ".concat(new String(cArr, i, i4)));
            return;
        }
        int i5 = i4 % 9;
        int i6 = i + (i5 != 0 ? i5 : 9);
        int i7 = i + 1;
        char c2 = cArr[i];
        if (c2 == '.') {
            c2 = cArr[i7];
            i7 = i + 2;
            i3 = i6 + 1;
        } else {
            i3 = i6;
        }
        int i8 = c2 - '0';
        while (i7 < i6) {
            char c3 = cArr[i7];
            if (c3 == '.') {
                i7++;
                c3 = cArr[i7];
                i3++;
                if (i6 < i2) {
                    i6++;
                }
            }
            i8 = (i8 * 10) + (c3 - '0');
            i7++;
        }
        this.q = i8;
        while (i3 < i2) {
            int i9 = i3 + 9;
            int i10 = i3 + 1;
            char c4 = cArr[i3];
            if (c4 == '.') {
                int i11 = i3 + 2;
                c4 = cArr[i10];
                i3 += 10;
                i10 = i11;
                i9 = i3;
            } else {
                i3 = i9;
            }
            int i12 = c4 - '0';
            while (i10 < i9) {
                char c5 = cArr[i10];
                if (c5 == '.') {
                    i10++;
                    c5 = cArr[i10];
                    i3++;
                    i9++;
                }
                i12 = (i12 * 10) + (c5 - '0');
                i10++;
            }
            long j3 = 0;
            for (int i13 = 3; i13 >= 0; i13--) {
                if (i13 == 0) {
                    c = ' ';
                    j2 = j3 + (1000000000 * (((long) this.n) & 4294967295L));
                    this.n = (int) j2;
                } else if (i13 == 1) {
                    c = ' ';
                    j2 = j3 + (1000000000 * (((long) this.o) & 4294967295L));
                    this.o = (int) j2;
                } else if (i13 == 2) {
                    c = ' ';
                    j2 = j3 + (1000000000 * (((long) this.p) & 4294967295L));
                    this.p = (int) j2;
                } else {
                    if (i13 != 3) {
                        throw new ArithmeticException("BigInteger would overflow supported range");
                    }
                    c = ' ';
                    j2 = j3 + (1000000000 * (((long) this.q) & 4294967295L));
                    this.q = (int) j2;
                }
                j3 = j2 >>> c;
            }
            long j4 = (((long) this.q) & 4294967295L) + (((long) i12) & 4294967295L);
            this.q = (int) j4;
            long j5 = j4 >>> 32;
            for (int i14 = 2; i14 >= 0; i14--) {
                if (i14 == 0) {
                    j = (((long) this.n) & 4294967295L) + j5;
                    this.n = (int) j;
                } else if (i14 == 1) {
                    j = (((long) this.o) & 4294967295L) + j5;
                    this.o = (int) j;
                } else if (i14 == 2) {
                    j = (((long) this.p) & 4294967295L) + j5;
                    this.p = (int) j;
                } else {
                    if (i14 != 3) {
                        throw new ArithmeticException("BigInteger would overflow supported range");
                    }
                    j = (((long) this.q) & 4294967295L) + j5;
                    this.q = (int) j;
                }
                j5 = j >>> 32;
            }
        }
    }

    public w63 k0(long j, Class cls, long j2) {
        Class clsApply;
        w63 w63VarK = this.a.k(j);
        if (w63VarK != null) {
            return w63VarK;
        }
        String strM0 = m0();
        xf2$a xf2_a = this.a.u;
        if (xf2_a != null && (clsApply = xf2_a.apply(strM0, cls, j2)) != null) {
            return this.a.w.q(clsApply, (j2 & xf2$d.FieldBased.mask) != 0);
        }
        xf2$c xf2_c = this.a;
        return xf2_c.w.o(strM0, cls, j2 | xf2_c.p);
    }

    public abstract LocalDateTime k2(int i);

    public final char l(int i) {
        if (i != 34 && i != 35 && i != 64) {
            if (i == 70) {
                return '\f';
            }
            if (i != 95) {
                if (i == 98) {
                    return '\b';
                }
                if (i == 102) {
                    return '\f';
                }
                if (i == 110) {
                    return '\n';
                }
                if (i == 114) {
                    return '\r';
                }
                if (i == 116) {
                    return '\t';
                }
                if (i == 118) {
                    return (char) 11;
                }
                switch (i) {
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                        break;
                    default:
                        switch (i) {
                            case 46:
                            case 47:
                                break;
                            case 48:
                                return (char) 0;
                            case 49:
                                return (char) 1;
                            case 50:
                                return (char) 2;
                            case 51:
                                return (char) 3;
                            case 52:
                                return (char) 4;
                            case 53:
                                return (char) 5;
                            case 54:
                                return (char) 6;
                            case 55:
                                return (char) 7;
                            default:
                                switch (i) {
                                    case 91:
                                    case 92:
                                    case 93:
                                        break;
                                    default:
                                        he2.a(s0("unclosed.str '\\" + ((char) i)));
                                        return (char) 0;
                                }
                                break;
                        }
                        break;
                }
            }
        }
        return (char) i;
    }

    public final int l0() {
        return this.c;
    }

    public LocalTime l2() {
        if (Z0()) {
            return null;
        }
        if (z0()) {
            return Instant.ofEpochMilli(V1()).atZone(this.a.q()).toLocalTime();
        }
        int iN0 = n0();
        if (iN0 == 5) {
            return q2();
        }
        if (iN0 == 8) {
            return r2();
        }
        switch (iN0) {
            case 10:
                return m2();
            case 11:
                return n2();
            case 12:
                return o2();
            default:
                switch (iN0) {
                    case 18:
                        return p2();
                    case 19:
                        return i2().toLocalTime();
                    case 20:
                        return j2().toLocalTime();
                    default:
                        String strE2 = E2();
                        if (!strE2.isEmpty() && !"null".equals(strE2)) {
                            if (h52.i(strE2)) {
                                return Instant.ofEpochMilli(Long.parseLong(strE2)).atZone(this.a.q()).toLocalTime();
                            }
                            he2.a("not support len : ".concat(strE2));
                        }
                        return null;
                }
        }
    }

    public abstract String m0();

    public abstract LocalTime m2();

    public abstract int n0();

    public abstract LocalTime n2();

    public byte o0() {
        return (byte) -128;
    }

    public abstract LocalTime o2();

    public final void p0(Object obj) {
        List<xf2$e> list = this.b;
        if (list == null) {
            return;
        }
        Object objC = null;
        for (xf2$e xf2_e : list) {
            oe2 oe2Var = xf2_e.d;
            ri1 ri1Var = xf2_e.a;
            if (!oe2Var.h()) {
                if (!oe2Var.i()) {
                    me2.a("reference path invalid : ", oe2Var);
                    return;
                }
                oe2Var.p(this.a);
                if ((this.a.p & xf2$d.FieldBased.mask) != 0) {
                    ig2$a ig2_aE = ce2.e();
                    ig2_aE.k |= ig2$b.FieldBased.mask;
                    oe2Var.q(ig2_aE);
                }
                objC = oe2Var.c(obj);
            }
            Object obj2 = xf2_e.c;
            Object obj3 = xf2_e.b;
            if (obj2 != null) {
                if (obj3 instanceof Map) {
                    Map map = (Map) obj3;
                    if (!(obj2 instanceof q44)) {
                        map.put(obj2, objC);
                    } else if (map instanceof LinkedHashMap) {
                        int size = map.size();
                        if (size != 0) {
                            Object[] objArr = new Object[size];
                            Object[] objArr2 = new Object[size];
                            int i = 0;
                            for (Map$Entry map$Entry : map.entrySet()) {
                                Object key = map$Entry.getKey();
                                if (obj2 == key) {
                                    objArr[i] = objC;
                                } else {
                                    objArr[i] = key;
                                }
                                objArr2[i] = map$Entry.getValue();
                                i++;
                            }
                            map.clear();
                            for (int i2 = 0; i2 < size; i2++) {
                                map.put(objArr[i2], objArr2[i2]);
                            }
                        }
                    } else {
                        map.put(objC, map.remove(obj2));
                    }
                } else if (obj2 instanceof Integer) {
                    if (obj3 instanceof List) {
                        int iIntValue = ((Integer) obj2).intValue();
                        List list2 = (List) obj3;
                        if (iIntValue == list2.size()) {
                            list2.add(objC);
                        } else {
                            list2.set(iIntValue, objC);
                        }
                    } else if (obj3 instanceof Object[]) {
                        ((Object[]) obj3)[((Integer) obj2).intValue()] = objC;
                    } else if (obj3 instanceof Collection) {
                        ((Collection) obj3).add(objC);
                    }
                }
            }
            ri1Var.c(obj3, objC);
        }
    }

    public abstract LocalTime p2();

    public final boolean q0() {
        return this.e;
    }

    public Object q1(Class cls) {
        xf2$c xf2_c = this.a;
        return xf2_c.w.q(cls, (xf2_c.p & xf2$d.FieldBased.mask) != 0).readObject(this, null, null, 0L);
    }

    public abstract LocalTime q2();

    public final String r0() {
        return s0(null);
    }

    public Object r1(Type type) {
        xf2$c xf2_c = this.a;
        return xf2_c.w.q(type, (xf2_c.p & xf2$d.FieldBased.mask) != 0).readObject(this, null, null, 0L);
    }

    public abstract LocalTime r2();

    public String s0(String str) {
        if (str == null || str.isEmpty()) {
            return "offset " + this.c;
        }
        return str + ", offset " + this.c;
    }

    public final void s1(Collection collection) {
        if (!P0()) {
            vf2.a("illegal input, offset ", this.c, this.d);
            return;
        }
        int i = this.r + 1;
        this.r = i;
        if (i >= this.a.l) {
            tf2.a("level too large : ", this.r);
            return;
        }
        while (!O0()) {
            collection.add(w1());
            Q0();
        }
        this.r--;
        Q0();
    }

    public abstract long s2();

    public boolean t0() {
        return this.d == '[';
    }

    public final void t1(List list) {
        if (!P0()) {
            vf2.a("illegal input, offset ", this.c, this.d);
            return;
        }
        int i = this.r + 1;
        this.r = i;
        if (i >= this.a.l) {
            tf2.a("level too large : ", this.r);
            return;
        }
        while (!this.O0()) {
            xf2 xf2Var = this;
            list.add(oc3.c.readObject(xf2Var, null, null, 0L));
            xf2Var.Q0();
            this = xf2Var;
        }
        this.r--;
        this.Q0();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00db  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x00fa  */
    public final long t2() {
        LocalDateTime localDateTimeOf;
        ZonedDateTime zonedDateTimeE0;
        ZonedDateTime zonedDateTimeK2;
        long epochSecond;
        int nano;
        long j;
        int i;
        this.h = false;
        xf2$c xf2_c = this.a;
        String str = xf2_c.a;
        if (str == null || xf2_c.b || xf2_c.c || xf2_c.e || xf2_c.h) {
            int iN0 = n0();
            switch (iN0) {
                case 8:
                    LocalDate localDateA2 = a2();
                    if (localDateA2 == null) {
                        le2.a("TODO : ", E2());
                        return 0L;
                    }
                    localDateTimeOf = LocalDateTime.of(localDateA2, LocalTime.MIN);
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null || iN0 < 32 || iN0 > 35) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = bo0.E0(E2(), null);
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0 || nano <= 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = (epochSecond + 1) * 1000;
                            i = (nano / wt3.CUSTOM_ERROR_CODE_BASE) - 1000;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 9:
                    LocalDate localDateB2 = b2();
                    localDateTimeOf = localDateB2 != null ? LocalDateTime.of(localDateB2, LocalTime.MIN) : null;
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 10:
                    LocalDate localDateY1 = Y1();
                    if (localDateY1 == null) {
                        String strE2 = E2();
                        if ("0000-00-00".equals(strE2)) {
                            this.h = true;
                            return 0L;
                        }
                        if (h52.i(strE2)) {
                            return Long.parseLong(strE2);
                        }
                        me2.a("TODO : ", strE2);
                        return 0L;
                    }
                    localDateTimeOf = LocalDateTime.of(localDateY1, LocalTime.MIN);
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 11:
                    LocalDate localDateZ1 = Z1();
                    localDateTimeOf = localDateZ1 != null ? LocalDateTime.of(localDateZ1, LocalTime.MIN) : null;
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 12:
                    localDateTimeOf = d2();
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 13:
                case 15:
                default:
                    localDateTimeOf = null;
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 14:
                    localDateTimeOf = e2();
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 16:
                    localDateTimeOf = f2();
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 17:
                    localDateTimeOf = g2();
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 18:
                    localDateTimeOf = h2();
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
                case 19:
                    long jS2 = s2();
                    if (jS2 != 0 || !this.h) {
                        return jS2;
                    }
                    i2();
                    break;
                case 20:
                    localDateTimeOf = j2();
                    if (localDateTimeOf != null) {
                        zonedDateTimeE0 = ZonedDateTime.ofLocal(localDateTimeOf, this.a.q(), null);
                    } else if (iN0 >= 20) {
                        zonedDateTimeK2 = K2(iN0);
                        if (zonedDateTimeK2 == null) {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        } else {
                            zonedDateTimeE0 = zonedDateTimeK2;
                        }
                    } else {
                        zonedDateTimeE0 = null;
                    }
                    if (zonedDateTimeE0 != null) {
                        epochSecond = zonedDateTimeE0.toEpochSecond();
                        nano = zonedDateTimeE0.toLocalTime().getNano();
                        if (epochSecond < 0) {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        } else {
                            j = epochSecond * 1000;
                            i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
                        }
                        return j + ((long) i);
                    }
                    break;
            }
        }
        String strE3 = E2();
        if (strE3.isEmpty() || "null".equals(strE3)) {
            this.h = true;
            return 0L;
        }
        xf2$c xf2_c2 = this.a;
        if (xf2_c2.f || xf2_c2.g) {
            long j2 = Long.parseLong(strE3);
            return this.a.g ? j2 * 1000 : j2;
        }
        if (str != null && !str.isEmpty()) {
            if ("yyyy-MM-dd HH:mm:ss".equals(str)) {
                return ((strE3.length() < 4 || strE3.charAt(4) != '-') && h52.i(strE3)) ? Long.parseLong(strE3) : bo0.z0(strE3, null);
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
            try {
                return simpleDateFormat.parse(strE3).getTime();
            } catch (ParseException unused) {
                uf2.a("parse date error, ", strE3, ", expect format ", simpleDateFormat.toPattern());
                return 0L;
            }
        }
        if (!"0000-00-00T00:00:00".equals(strE3) && !"0001-01-01T00:00:00+08:00".equals(strE3)) {
            if (strE3.startsWith("/Date(") && strE3.endsWith(")/")) {
                String strSubstring = strE3.substring(6, strE3.length() - 2);
                int iIndexOf = strSubstring.indexOf(43);
                if (iIndexOf == -1) {
                    iIndexOf = strSubstring.indexOf(45);
                }
                if (iIndexOf != -1) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
                return Long.parseLong(strSubstring);
            }
            if (h52.i(strE3)) {
                return Long.parseLong(strE3);
            }
            he2.a(s0("format " + str + " not support, input " + strE3));
        }
        return 0L;
    }

    public boolean u0() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x0183 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x015d  */
    public void u1(Map map, long j) {
        boolean z;
        Object objJ1;
        Object obj;
        Object objE2;
        Object objPut;
        Map map2 = map;
        boolean zC1 = c1();
        if (zC1) {
            z = false;
        } else {
            boolean zL0 = L0();
            if (!zL0) {
                if (F0() && E2().isEmpty()) {
                    return;
                }
                vf2.a("illegal input， offset ", this.c, this.d);
                return;
            }
            M2(false);
            z = zL0;
        }
        if (map2 instanceof ph5) {
            map2 = (Map) ((ph5) map2).unwrap(Map.class);
        }
        Map map3 = map2;
        int i = 0;
        while (true) {
            if (this.d == '/') {
                N2();
            }
            if (b1()) {
                Q0();
                return;
            }
            if (i != 0 && !this.e) {
                he2.a(r0());
                return;
            }
            if (zC1 || z) {
                char c = this.d;
                objJ1 = (c < '1' || c > '9') ? J1() : null;
            } else {
                objJ1 = c0();
                zC1 = true;
            }
            boolean z2 = zC1;
            if (objJ1 == null) {
                if (C0()) {
                    objJ1 = w2();
                    if ((this.a.p & xf2$d.NonStringKeyAsString.mask) != 0) {
                        objJ1 = objJ1.toString();
                    }
                } else {
                    if ((this.a.p & xf2$d.AllowUnQuotedFieldNames.mask) == 0) {
                        he2.a(s0("not allow unquoted fieldName"));
                        return;
                    }
                    objJ1 = M1();
                }
                if (this.d == ':') {
                    N0();
                }
            }
            this.e = false;
            char c2 = this.d;
            switch (c2) {
                case '\"':
                case '\'':
                    obj = objJ1;
                    objE2 = E2();
                    objPut = map3.put(obj, objE2);
                    if (objPut == null && ((j | this.a.h()) & xf2$d.DuplicateKeyValueAsArray.mask) != 0) {
                        if (objPut instanceof Collection) {
                            ((Collection) objPut).add(objE2);
                            map3.put(obj, objPut);
                        } else {
                            map3.put(obj, vd2.of(objPut, objE2));
                        }
                    }
                    i++;
                    zC1 = z2;
                    break;
                case '+':
                    obj = objJ1;
                    objE2 = w2();
                    objPut = map3.put(obj, objE2);
                    if (objPut == null) {
                    }
                    i++;
                    zC1 = z2;
                    break;
                case 'I':
                    obj = objJ1;
                    if (!R0()) {
                        vf2.a("FASTJSON2.0.37error, offset ", this.c, this.d);
                    } else {
                        objE2 = Double.valueOf(Double.POSITIVE_INFINITY);
                        objPut = map3.put(obj, objE2);
                        if (objPut == null) {
                        }
                        i++;
                        zC1 = z2;
                    }
                    break;
                case 'S':
                    obj = objJ1;
                    if (!d1()) {
                        vf2.a("FASTJSON2.0.37error, offset ", this.c, this.d);
                    } else {
                        objE2 = q1(HashSet.class);
                        objPut = map3.put(obj, objE2);
                        if (objPut == null) {
                        }
                        i++;
                        zC1 = z2;
                    }
                    break;
                case '[':
                    obj = objJ1;
                    objE2 = x1();
                    objPut = map3.put(obj, objE2);
                    if (objPut == null) {
                    }
                    i++;
                    zC1 = z2;
                    break;
                case 'f':
                case 't':
                    obj = objJ1;
                    objE2 = Boolean.valueOf(F1());
                    objPut = map3.put(obj, objE2);
                    if (objPut == null) {
                    }
                    i++;
                    zC1 = z2;
                    break;
                case 'n':
                    obj = objJ1;
                    objE2 = v2();
                    objPut = map3.put(obj, objE2);
                    if (objPut == null) {
                    }
                    i++;
                    zC1 = z2;
                    break;
                case 'x':
                    obj = objJ1;
                    objE2 = D1();
                    objPut = map3.put(obj, objE2);
                    if (objPut == null) {
                    }
                    i++;
                    zC1 = z2;
                    break;
                case '{':
                    if (z) {
                        obj = objJ1;
                        objE2 = oc3.c.readObject(this, null, obj, j);
                    } else {
                        obj = objJ1;
                        objE2 = y2();
                    }
                    objPut = map3.put(obj, objE2);
                    if (objPut == null) {
                    }
                    i++;
                    zC1 = z2;
                    break;
                default:
                    switch (c2) {
                        case '-':
                        case '.':
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            obj = objJ1;
                            objE2 = w2();
                            break;
                        case '/':
                            N0();
                            if (this.d != '/') {
                                wf2.a("FASTJSON2.0.37input not support ", this.d, this.c);
                            } else {
                                N2();
                                continue;
                                i++;
                                zC1 = z2;
                            }
                            break;
                        default:
                            vf2.a("FASTJSON2.0.37error, offset ", this.c, this.d);
                            break;
                    }
                    objPut = map3.put(obj, objE2);
                    if (objPut == null) {
                    }
                    i++;
                    zC1 = z2;
                    break;
            }
            return;
        }
    }

    public abstract void u2();

    public final boolean v0(xf2$d xf2_d) {
        return (xf2_d.mask & this.a.p) != 0;
    }

    public final void v1(Map map, Type type, Type type2, long j) {
        xf2 xf2Var;
        Object object;
        if (!c1()) {
            vf2.a("illegal input， offset ", this.c, this.d);
            return;
        }
        w63 w63VarJ = this.a.j(type);
        w63 w63VarJ2 = this.a.j(type2);
        int i = 0;
        while (true) {
            if (this.d == '/') {
                this.N2();
            }
            if (this.b1()) {
                this.Q0();
                return;
            }
            if (i != 0 && !this.e) {
                he2.a(this.r0());
                return;
            }
            if (type == String.class) {
                xf2Var = this;
                object = this.J1();
            } else {
                xf2Var = this;
                object = w63VarJ.readObject(xf2Var, null, null, 0L);
                xf2Var.T0(':');
            }
            xf2 xf2Var2 = xf2Var;
            w63 w63Var = w63VarJ2;
            Object object2 = w63Var.readObject(xf2Var2, null, null, 0L);
            Object objPut = map.put(object, object2);
            if (objPut != null && ((xf2Var2.a.h() | j) & xf2$d.DuplicateKeyValueAsArray.mask) != 0) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(object2);
                    map.put(object, objPut);
                } else {
                    map.put(object, vd2.of(objPut, object2));
                }
            }
            i++;
            this = xf2Var2;
            w63VarJ2 = w63Var;
        }
    }

    public abstract Date v2();

    public boolean w0() {
        return this.d == 26;
    }

    public Object w1() {
        return q1(Object.class);
    }

    public Number w2() {
        x2();
        return i0();
    }

    public boolean wasNull() {
        return this.h;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e1  */
    public List x1() {
        Object objE2;
        vd2 vd2Var;
        ArrayList arrayList;
        List list;
        N0();
        int i = this.r + 1;
        this.r = i;
        if (i >= this.a.l) {
            tf2.a("level too large : ", this.r);
            return null;
        }
        List vd2Var2 = null;
        Object obj = null;
        Object obj2 = null;
        int i2 = 0;
        while (true) {
            char c = this.d;
            if (c == '\"' || c == '\'') {
                objE2 = E2();
            } else {
                if (c == '+' || c == '-') {
                    x2();
                    objE2 = i0();
                } else if (c == '[') {
                    objE2 = x1();
                } else {
                    if (c == ']') {
                        N0();
                        List list2 = vd2Var2;
                        if (vd2Var2 == null) {
                            xf2$c xf2_c = this.a;
                            Supplier supplier = xf2_c.t;
                            if (supplier != null) {
                                list = (List) supplier.get();
                            } else if (xf2_c.r(xf2$d.UseNativeObject)) {
                                if (i2 == 2) {
                                    list = arrayList;
                                    arrayList = new ArrayList(2);
                                } else {
                                    list = arrayList;
                                    arrayList = new ArrayList(1);
                                }
                            } else if (i2 == 2) {
                                list = vd2Var;
                                vd2Var = new vd2(2);
                            } else {
                                list = vd2Var;
                                vd2Var = new vd2(1);
                            }
                            List list3 = list;
                            list2 = list3;
                            if (i2 == 1) {
                                list3.add(obj);
                                list2 = list3;
                            } else if (i2 == 2) {
                                list3.add(obj);
                                list3.add(obj2);
                                list2 = list3;
                            }
                        }
                        boolean z = this.d == ',';
                        this.e = z;
                        if (z) {
                            N0();
                        }
                        this.r--;
                        return list2;
                    }
                    if (c == 'f') {
                        objE2 = Boolean.valueOf(F1());
                    } else if (c == 'n') {
                        u2();
                        objE2 = null;
                    } else if (c == 't') {
                        objE2 = Boolean.valueOf(F1());
                    } else if (c != '{') {
                        switch (c) {
                            case '/':
                                N2();
                                continue;
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                x2();
                                objE2 = i0();
                                break;
                            default:
                                ne2.a("TODO : ", this.d);
                                return null;
                        }
                    } else {
                        xf2$c xf2_c2 = this.a;
                        objE2 = (xf2_c2.u == null && (xf2_c2.p & xf2$d.SupportAutoType.mask) == 0) ? y2() : oc3.c.readObject(this, null, null, 0L);
                    }
                }
                i2++;
                vd2Var2 = vd2Var2;
            }
            if (i2 == 0) {
                obj = objE2;
            } else if (i2 == 1) {
                obj2 = objE2;
            } else if (i2 == 2) {
                Supplier supplier2 = this.a.t;
                vd2Var2 = supplier2 != null ? (List) supplier2.get() : new vd2();
                vd2Var2.add(obj);
                vd2Var2.add(obj2);
                vd2Var2.add(objE2);
            } else {
                vd2Var2.add(objE2);
            }
            i2++;
            vd2Var2 = vd2Var2;
        }
    }

    public abstract void x2();

    public final boolean y0() {
        return (this.a.p & xf2$d.InitStringFieldAsEmpty.mask) != 0;
    }

    public List y1(Type type) {
        if (Z0()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!P0()) {
            he2.a(s0("syntax error : " + this.d));
            return null;
        }
        xf2$c xf2_c = this.a;
        w63 w63VarQ = xf2_c.w.q(type, (xf2_c.p & xf2$d.FieldBased.mask) != 0);
        while (!this.O0()) {
            xf2 xf2Var = this;
            arrayList.add(w63VarQ.readObject(xf2Var, null, null, 0L));
            char c = xf2Var.d;
            if (c == '}' || c == 26) {
                wf2.a("illegal input : ", xf2Var.d, xf2Var.l0());
                return null;
            }
            this = xf2Var;
        }
        xf2 xf2Var2 = this;
        boolean z = xf2Var2.d == ',';
        xf2Var2.e = z;
        if (z) {
            xf2Var2.N0();
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:68:0x0131  */
    public Map y2() {
        Map map;
        Object objE2;
        c1();
        int i = this.r + 1;
        this.r = i;
        xf2$c xf2_c = this.a;
        if (i >= xf2_c.l) {
            tf2.a("level too large : ", this.r);
            return null;
        }
        Supplier supplier = xf2_c.s;
        if (supplier == null) {
            map = (xf2_c.p & xf2$d.UseNativeObject.mask) != 0 ? new HashMap() : new ie2();
        } else {
            map = (Map) supplier.get();
        }
        int i2 = 0;
        while (this.d != '}') {
            Object objJ1 = J1();
            if (objJ1 == null) {
                char c = this.d;
                if (c == 26) {
                    he2.a("input end");
                    return null;
                }
                if (c == '-' || (c >= '0' && c <= '9')) {
                    x2();
                    objJ1 = i0();
                } else {
                    objJ1 = M1();
                }
                T0(':');
            }
            if (i2 != 0 || (this.a.p & xf2$d.ErrorOnNotSupportAutoType.mask) == 0 || !"@type".equals(objJ1)) {
                char c2 = this.d;
                switch (c2) {
                    case '\"':
                    case '\'':
                        objE2 = E2();
                        map.put(objJ1, objE2);
                        i2++;
                        break;
                    case '+':
                    case '-':
                        x2();
                        objE2 = i0();
                        map.put(objJ1, objE2);
                        i2++;
                        break;
                    case 'I':
                        if (!R0()) {
                            he2.a(s0("illegal input " + this.d));
                            return null;
                        }
                        objE2 = Double.valueOf(Double.POSITIVE_INFINITY);
                        map.put(objJ1, objE2);
                        i2++;
                        break;
                        break;
                    case 'S':
                        if (!d1()) {
                            he2.a(s0("illegal input " + this.d));
                            return null;
                        }
                        objE2 = q1(Set.class);
                        map.put(objJ1, objE2);
                        i2++;
                        break;
                        break;
                    case '[':
                        objE2 = x1();
                        map.put(objJ1, objE2);
                        i2++;
                        break;
                    case 'f':
                    case 't':
                        objE2 = Boolean.valueOf(F1());
                        map.put(objJ1, objE2);
                        i2++;
                        break;
                    case 'n':
                        u2();
                        objE2 = null;
                        map.put(objJ1, objE2);
                        i2++;
                        break;
                    case '{':
                        objE2 = y2();
                        map.put(objJ1, objE2);
                        i2++;
                        break;
                    default:
                        switch (c2) {
                            case '/':
                                N0();
                                if (this.d == '/') {
                                    N2();
                                } else {
                                    continue;
                                }
                                i2++;
                                break;
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                x2();
                                objE2 = i0();
                                break;
                            default:
                                he2.a(s0("illegal input " + this.d));
                                return null;
                        }
                        map.put(objJ1, objE2);
                        i2++;
                        break;
                }
            } else {
                me2.a("autoType not support : ", E2());
                return null;
            }
        }
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        this.r--;
        return map;
    }

    public boolean z0() {
        char c = this.d;
        if (c == '-' || c == '+') {
            return true;
        }
        return c >= '0' && c <= '9';
    }

    public final void z1(Collection collection, Type type) {
        if (P0()) {
            while (!O0()) {
                collection.add(r1(type));
            }
            return;
        }
        if (F0()) {
            String strE2 = E2();
            if (type == String.class) {
                collection.add(strE2);
            } else {
                Function functionT = this.a.o().t(String.class, type);
                if (functionT == null) {
                    he2.a(s0("not support input " + strE2));
                    return;
                } else if (strE2.indexOf(44) != -1) {
                    for (String str : strE2.split(",")) {
                        collection.add(functionT.apply(str));
                    }
                } else {
                    collection.add(functionT.apply(strE2));
                }
            }
        } else {
            collection.add(r1(type));
        }
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
    }

    public final void z2(Object obj, long j) {
        if (obj == null) {
            he2.a("object is null");
            return;
        }
        Class<?> cls = obj.getClass();
        xf2$c xf2_c = this.a;
        w63 w63VarQ = xf2_c.w.q(cls, ((xf2_c.p | j) & xf2$d.FieldBased.mask) != 0);
        if (w63VarQ instanceof m83) {
            ((m83) w63VarQ).e(this, obj, j);
        } else if (obj instanceof Map) {
            u1((Map) obj, j);
        } else {
            he2.a("read object not support");
        }
    }
}
