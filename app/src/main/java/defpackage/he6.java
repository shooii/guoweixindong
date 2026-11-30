package defpackage;

import com.umeng.analytics.pro.bc;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class he6 implements h63 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final oi1 g;
    public static final oi1 h;
    public static final g63 i;
    public OutputStream a;
    public final Map b;
    public final Map c;
    public final g63 d;
    public final te6 e = new te6(this);

    static {
        oi1$b oi1_bA = oi1.a("key");
        qd6 qd6Var = new qd6();
        qd6Var.a(1);
        g = oi1_bA.b(qd6Var.b()).a();
        oi1$b oi1_bA2 = oi1.a("value");
        qd6 qd6Var2 = new qd6();
        qd6Var2.a(2);
        h = oi1_bA2.b(qd6Var2.b()).a();
        i = new ee6();
    }

    public he6(OutputStream outputStream, Map map, Map map2, g63 g63Var) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = g63Var;
    }

    public static /* synthetic */ void i(Map$Entry map$Entry, h63 h63Var) {
        h63Var.a(g, map$Entry.getKey());
        h63Var.a(h, map$Entry.getValue());
    }

    public static int j(oi1 oi1Var) {
        ce6 ce6Var = (ce6) oi1Var.c(ce6.class);
        if (ce6Var != null) {
            return ce6Var.zza();
        }
        throw new k81("Field has no @Protobuf config");
    }

    public static ce6 l(oi1 oi1Var) {
        ce6 ce6Var = (ce6) oi1Var.c(ce6.class);
        if (ce6Var != null) {
            return ce6Var;
        }
        throw new k81("Field has no @Protobuf config");
    }

    public static ByteBuffer o(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    public final h63 a(oi1 oi1Var, Object obj) {
        e(oi1Var, obj, true);
        return this;
    }

    public final h63 b(oi1 oi1Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        p((j(oi1Var) << 3) | 1);
        this.a.write(o(8).putDouble(d).array());
        return this;
    }

    public final h63 c(oi1 oi1Var, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        p((j(oi1Var) << 3) | 5);
        this.a.write(o(4).putFloat(f2).array());
        return this;
    }

    public final /* synthetic */ h63 d(oi1 oi1Var, long j) throws IOException {
        g(oi1Var, j, true);
        return this;
    }

    public final h63 e(oi1 oi1Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    p((j(oi1Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    p(bytes.length);
                    this.a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    e(oi1Var, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m(i, oi1Var, (Map$Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    b(oi1Var, ((Double) obj).doubleValue(), z);
                    return this;
                }
                if (obj instanceof Float) {
                    c(oi1Var, ((Float) obj).floatValue(), z);
                    return this;
                }
                if (obj instanceof Number) {
                    g(oi1Var, ((Number) obj).longValue(), z);
                    return this;
                }
                if (obj instanceof Boolean) {
                    f(oi1Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    g63 g63Var = (g63) this.b.get(obj.getClass());
                    if (g63Var != null) {
                        m(g63Var, oi1Var, obj, z);
                        return this;
                    }
                    i85 i85Var = (i85) this.c.get(obj.getClass());
                    if (i85Var != null) {
                        n(i85Var, oi1Var, obj, z);
                        return this;
                    }
                    if (obj instanceof wd6) {
                        f(oi1Var, ((wd6) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        f(oi1Var, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    m(this.d, oi1Var, obj, z);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    p((j(oi1Var) << 3) | 2);
                    p(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final he6 f(oi1 oi1Var, int i2, boolean z) {
        if (!z || i2 != 0) {
            ce6 ce6VarL = l(oi1Var);
            int iOrdinal = ce6VarL.zzb().ordinal();
            if (iOrdinal == 0) {
                p(ce6VarL.zza() << 3);
                p(i2);
                return this;
            }
            if (iOrdinal == 1) {
                p(ce6VarL.zza() << 3);
                p((i2 + i2) ^ (i2 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                p((ce6VarL.zza() << 3) | 5);
                this.a.write(o(4).putInt(i2).array());
                return this;
            }
        }
        return this;
    }

    public final he6 g(oi1 oi1Var, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            ce6 ce6VarL = l(oi1Var);
            int iOrdinal = ce6VarL.zzb().ordinal();
            if (iOrdinal == 0) {
                p(ce6VarL.zza() << 3);
                q(j);
                return this;
            }
            if (iOrdinal == 1) {
                p(ce6VarL.zza() << 3);
                q((j >> 63) ^ (j + j));
                return this;
            }
            if (iOrdinal == 2) {
                p((ce6VarL.zza() << 3) | 1);
                this.a.write(o(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    public final he6 h(Object obj) {
        if (obj == null) {
            return this;
        }
        g63 g63Var = (g63) this.b.get(obj.getClass());
        if (g63Var == null) {
            throw new k81("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        g63Var.a(obj, this);
        return this;
    }

    public final long k(g63 g63Var, Object obj) throws IOException {
        td6 td6Var = new td6();
        try {
            OutputStream outputStream = this.a;
            this.a = td6Var;
            try {
                g63Var.a(obj, this);
                this.a = outputStream;
                long jA = td6Var.a();
                td6Var.close();
                return jA;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                td6Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final he6 m(g63 g63Var, oi1 oi1Var, Object obj, boolean z) throws IOException {
        long jK = k(g63Var, obj);
        if (z && jK == 0) {
            return this;
        }
        p((j(oi1Var) << 3) | 2);
        q(jK);
        g63Var.a(obj, this);
        return this;
    }

    public final he6 n(i85 i85Var, oi1 oi1Var, Object obj, boolean z) {
        this.e.a(oi1Var, z);
        i85Var.a(obj, this.e);
        return this;
    }

    public final void p(int i2) throws IOException {
        while (true) {
            long j = i2 & (-128);
            int i3 = i2 & 127;
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i3);
                return;
            } else {
                outputStream.write(i3 | bc.d);
                i2 >>>= 7;
            }
        }
    }

    public final void q(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            int i2 = ((int) j) & 127;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(i2);
                return;
            } else {
                outputStream.write(i2 | bc.d);
                j >>>= 7;
            }
        }
    }
}
