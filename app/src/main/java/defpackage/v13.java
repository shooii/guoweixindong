package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class v13 implements wx2$a {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public v13(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            v13 v13Var = (v13) obj;
            if (this.a == v13Var.a && this.b == v13Var.b && this.c == v13Var.c && this.d == v13Var.d && this.e == v13Var.e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + jp2.c(this.a)) * 31) + jp2.c(this.b)) * 31) + jp2.c(this.c)) * 31) + jp2.c(this.d)) * 31) + jp2.c(this.e);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }
}
