package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cn3 {
    public static final cn3$b e = new cn3$a();
    public final Object a;
    public final cn3$b b;
    public final String c;
    public volatile byte[] d;

    public cn3(String str, Object obj, cn3$b cn3_b) {
        this.c = cw3.b(str);
        this.a = obj;
        this.b = (cn3$b) cw3.d(cn3_b);
    }

    public static cn3 a(String str, Object obj, cn3$b cn3_b) {
        return new cn3(str, obj, cn3_b);
    }

    public static cn3$b b() {
        return e;
    }

    public static cn3 e(String str) {
        return new cn3(str, null, b());
    }

    public static cn3 f(String str, Object obj) {
        return new cn3(str, obj, b());
    }

    public Object c() {
        return this.a;
    }

    public final byte[] d() {
        if (this.d == null) {
            this.d = this.c.getBytes(fi2.a);
        }
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof cn3) {
            return this.c.equals(((cn3) obj).c);
        }
        return false;
    }

    public void g(Object obj, MessageDigest messageDigest) {
        this.b.a(d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.c + "'}";
    }
}
