package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessController;
import java.time.ZoneId;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ce2 {
    public static final AtomicReferenceFieldUpdater A;
    public static final Properties B;
    public static final yh3 C;
    public static final hd3 D;
    public static final ce2$b E;
    public static final ThreadLocal F;
    public static final ThreadLocal G;
    public static final ThreadLocal H;
    public static final ThreadLocal I;
    public static final w63 J;
    public static final w63 K;
    public static final char[] L;
    public static final byte[] M;
    public static volatile Throwable a;
    public static final String b;
    public static boolean c;
    public static long d;
    public static String e;
    public static ZoneId f;
    public static long g;
    public static String h;
    public static ZoneId i;
    public static Supplier j;
    public static Supplier k;
    public static final Function n;
    public static final Function o;
    public static final ce2$a[] y;
    public static final AtomicReferenceFieldUpdater z;
    public static final ce2$d[] l = new ce2$d[8192];
    public static final ce2$c[] m = new ce2$c[8192];
    public static final BigDecimal p = BigDecimal.valueOf(-9007199254740991L);
    public static final BigDecimal q = BigDecimal.valueOf(9007199254740991L);
    public static final BigInteger r = BigInteger.valueOf(-9007199254740991L);
    public static final BigInteger s = BigInteger.valueOf(9007199254740991L);
    public static final char[] t = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
    public static final int[] u = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15};
    public static final float[] v = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
    public static final double[] w = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};
    public static final Double x = Double.valueOf(0.0d);

    static {
        boolean z2;
        Function function;
        Function function2;
        Properties properties = new Properties();
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new be2());
        if (inputStream != null) {
            try {
                properties.load(inputStream);
            } catch (IOException unused) {
            } finally {
                h52.a(inputStream);
            }
        }
        B = properties;
        String property = System.getProperty("fastjson2.creator");
        if (property != null) {
            property = property.trim();
        }
        if ((property == null || property.isEmpty()) && (property = properties.getProperty("fastjson2.creator")) != null) {
            property = property.trim();
        }
        if (property == null) {
            property = "asm";
        }
        b = property;
        String property2 = System.getProperty("fastjson2.useJacksonAnnotation");
        if (property2 != null) {
            property2 = property2.trim();
        }
        if ((property2 == null || property2.isEmpty()) && (property2 = properties.getProperty("fastjson2.useJacksonAnnotation")) != null) {
            property2 = property2.trim();
        }
        c = !"false".equals(property2);
        String property3 = System.getProperty("fastjson2.readerVector");
        if (property3 != null) {
            String strTrim = property3.trim();
            if (strTrim.isEmpty() && (strTrim = properties.getProperty("fastjson2.readerVector")) != null) {
                strTrim = strTrim.trim();
            }
            z2 = !"false".equals(strTrim);
        } else {
            z2 = false;
        }
        pe2 pe2Var = null;
        if (md2.u) {
            if (md2.v >= 64) {
                try {
                    function = (Function) Class.forName("com.alibaba.fastjson2.JSONWriterUTF8Vector$Factory").newInstance();
                } catch (Throwable th) {
                    a = th;
                    function = null;
                }
                try {
                    function2 = (Function) Class.forName("com.alibaba.fastjson2.JSONWriterUTF16Vector$Factory").newInstance();
                } catch (Throwable th2) {
                    a = th2;
                    function2 = null;
                }
                if (z2) {
                    try {
                        ch5.a(Class.forName("com.alibaba.fastjson2.JSONReaderASCIIVector$Factory").newInstance());
                    } catch (Throwable th3) {
                        a = th3;
                    }
                    try {
                        ch5.a(Class.forName("com.alibaba.fastjson2.JSONReaderUTF8Vector$Factory").newInstance());
                    } catch (Throwable th4) {
                        a = th4;
                    }
                }
            } else {
                function = null;
                function2 = null;
            }
            if (md2.v >= 128 && z2) {
                try {
                    ch5.a(Class.forName("com.alibaba.fastjson2.JSONReaderUTF16Vector$Factory").newInstance());
                } catch (Throwable th5) {
                    a = th5;
                }
            }
        } else {
            function = null;
            function2 = null;
        }
        n = function;
        o = function2;
        ce2$a[] ce2_aArr = new ce2$a[16];
        for (int i2 = 0; i2 < 16; i2++) {
            ce2_aArr[i2] = new ce2$a();
        }
        y = ce2_aArr;
        z = AtomicReferenceFieldUpdater.newUpdater(ce2$a.class, char[].class, "a");
        A = AtomicReferenceFieldUpdater.newUpdater(ce2$a.class, byte[].class, "b");
        C = new yh3();
        D = new hd3();
        String str = b;
        str.getClass();
        if (str.equals("lambda") || str.equals("reflect")) {
            pe2Var = pe2.a;
        } else {
            try {
                if (!md2.p && !md2.q) {
                    pe2Var = qe2.d;
                }
            } catch (Throwable unused2) {
            }
            if (pe2Var == null) {
                pe2Var = pe2.a;
            }
        }
        E = pe2Var;
        F = new ThreadLocal();
        G = new ThreadLocal();
        H = new ThreadLocal();
        I = new ThreadLocal();
        J = i().p(vd2.class);
        K = i().p(ie2.class);
        L = new char[256];
        M = new byte[55];
        for (int i3 = 0; i3 < 256; i3++) {
            int i4 = (i3 >> 4) & 15;
            int i5 = i3 & 15;
            L[i3] = (char) (((i4 < 10 ? i4 + 48 : i4 + 87) << 8) + (i5 < 10 ? i5 + 48 : i5 + 87));
        }
        for (char c2 = '0'; c2 <= '9'; c2 = (char) (c2 + 1)) {
            int i6 = c2 - '0';
            M[i6] = (byte) i6;
        }
        for (char c3 = 'a'; c3 <= 'f'; c3 = (char) (c3 + 1)) {
            M[c3 - '0'] = (byte) (c3 - 'W');
        }
        for (char c4 = 'A'; c4 <= 'F'; c4 = (char) (c4 + 1)) {
            M[c4 - '0'] = (byte) (c4 - '7');
        }
    }

    public static /* synthetic */ InputStream a() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader != null ? contextClassLoader.getResourceAsStream("fastjson2.properties") : ClassLoader.getSystemResourceAsStream("fastjson2.properties");
    }

    public static xf2$c b() {
        return new xf2$c(i());
    }

    public static xf2$c c(hd3 hd3Var, xf2$d... xf2_dArr) {
        if (hd3Var == null) {
            hd3Var = i();
        }
        xf2$c xf2_c = new xf2$c(hd3Var);
        xf2_c.c(xf2_dArr);
        return xf2_c;
    }

    public static xf2$c d(xf2$d... xf2_dArr) {
        xf2$c xf2_c = new xf2$c(i());
        for (xf2$d xf2_d : xf2_dArr) {
            xf2_c.p |= xf2_d.mask;
        }
        return xf2_c;
    }

    public static ig2$a e() {
        return new ig2$a(C);
    }

    public static ig2$a f(ig2$b... ig2_bArr) {
        return new ig2$a(C, ig2_bArr);
    }

    public static x83 g() {
        return (x83) F.get();
    }

    public static if3 h() {
        return (if3) H.get();
    }

    public static hd3 i() {
        hd3 hd3Var = (hd3) G.get();
        return hd3Var != null ? hd3Var : D;
    }

    public static yh3 j() {
        return C;
    }

    public static String k(String str) {
        return B.getProperty(str);
    }

    public static boolean l() {
        return c;
    }
}
