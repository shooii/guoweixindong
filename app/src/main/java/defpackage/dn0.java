package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dn0 implements fi2 {
    public final fi2 b;
    public final fi2 c;

    public dn0(fi2 fi2Var, fi2 fi2Var2) {
        this.b = fi2Var;
        this.c = fi2Var2;
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
        this.c.b(messageDigest);
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof dn0) {
            dn0 dn0Var = (dn0) obj;
            if (this.b.equals(dn0Var.b) && this.c.equals(dn0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }
}
