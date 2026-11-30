package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class p96 extends j76 {
    public static final Logger b = Logger.getLogger(p96.class.getName());
    public static final boolean c = sj6.C();
    public s96 a;

    public /* synthetic */ p96(m96 m96Var) {
    }

    public static int A(xe6 xe6Var) {
        int iA = xe6Var.a();
        return a(iA) + iA;
    }

    public static int B(xe6 xe6Var, ih6 ih6Var) {
        int iG = ((o66) xe6Var).g(ih6Var);
        return a(iG) + iG;
    }

    public static int C(String str) {
        int length;
        try {
            length = rk6.e(str);
        } catch (ok6 unused) {
            length = str.getBytes(jc6.a).length;
        }
        return a(length) + length;
    }

    public static int a(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int b(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static /* bridge */ /* synthetic */ boolean e() {
        return c;
    }

    public static int z(int i, xe6 xe6Var, ih6 ih6Var) {
        int iA = a(i << 3);
        return iA + iA + ((o66) xe6Var).g(ih6Var);
    }

    public final void c() {
        if (f() == 0) {
            return;
        }
        uk5.a("Did not write as much data as expected.");
    }

    public final void d(String str, ok6 ok6Var) throws j96 {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) ok6Var);
        byte[] bytes = str.getBytes(jc6.a);
        try {
            int length = bytes.length;
            w(length);
            p(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new j96(e);
        }
    }

    public abstract int f();

    public abstract void g(byte b2);

    public abstract void h(int i, boolean z);

    public abstract void i(int i, r86 r86Var);

    public abstract void j(int i, int i2);

    public abstract void k(int i);

    public abstract void l(int i, long j);

    public abstract void m(long j);

    public abstract void n(int i, int i2);

    public abstract void o(int i);

    public abstract void p(byte[] bArr, int i, int i2);

    public abstract void q(int i, xe6 xe6Var, ih6 ih6Var);

    public abstract void r(int i, xe6 xe6Var);

    public abstract void s(int i, r86 r86Var);

    public abstract void t(int i, String str);

    public abstract void u(int i, int i2);

    public abstract void v(int i, int i2);

    public abstract void w(int i);

    public abstract void x(int i, long j);

    public abstract void y(long j);
}
