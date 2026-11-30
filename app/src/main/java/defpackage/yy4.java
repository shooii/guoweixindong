package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yy4 implements wx2$a {
    public final long a;

    public yy4(long j) {
        this.a = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && yy4.class == obj.getClass() && this.a == ((yy4) obj).a;
    }

    public int hashCode() {
        return 527 + jp2.c(this.a);
    }

    public String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }
}
