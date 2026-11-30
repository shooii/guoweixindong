package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j63 implements fi2 {
    public final Object b;

    public j63(Object obj) {
        this.b = cw3.d(obj);
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(fi2.a));
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof j63) {
            return this.b.equals(((j63) obj).b);
        }
        return false;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }
}
