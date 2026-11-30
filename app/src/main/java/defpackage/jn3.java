package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jn3 implements fi2 {
    public final nd b = new vv();

    public static void g(cn3 cn3Var, Object obj, MessageDigest messageDigest) {
        cn3Var.g(obj, messageDigest);
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        for (int i = 0; i < this.b.size(); i++) {
            g((cn3) this.b.f(i), this.b.j(i), messageDigest);
        }
    }

    public Object c(cn3 cn3Var) {
        return this.b.containsKey(cn3Var) ? this.b.get(cn3Var) : cn3Var.c();
    }

    public void d(jn3 jn3Var) {
        this.b.g(jn3Var.b);
    }

    public jn3 e(cn3 cn3Var) {
        this.b.remove(cn3Var);
        return this;
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof jn3) {
            return this.b.equals(((jn3) obj).b);
        }
        return false;
    }

    public jn3 f(cn3 cn3Var, Object obj) {
        this.b.put(cn3Var, obj);
        return this;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.b + '}';
    }
}
