package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wi extends im {
    public final im$a a;
    public final long b;

    public wi(im$a im_a, long j) {
        if (im_a == null) {
            lj5.a("Null status");
            throw null;
        }
        this.a = im_a;
        this.b = j;
    }

    @Override // defpackage.im
    public long b() {
        return this.b;
    }

    @Override // defpackage.im
    public im$a c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof im) {
            im imVar = (im) obj;
            if (this.a.equals(imVar.c()) && this.b == imVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return ((int) (j ^ (j >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "BackendResponse{status=" + this.a + ", nextRequestWaitMillis=" + this.b + "}";
    }
}
