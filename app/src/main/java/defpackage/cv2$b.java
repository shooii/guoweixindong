package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cv2$b {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public cv2$b(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public cv2$b a(Object obj) {
        return this.a.equals(obj) ? this : new cv2$b(obj, this.b, this.c, this.d, this.e);
    }

    public boolean b() {
        return this.b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv2$b)) {
            return false;
        }
        cv2$b cv2_b = (cv2$b) obj;
        return this.a.equals(cv2_b.a) && this.b == cv2_b.b && this.c == cv2_b.c && this.d == cv2_b.d && this.e == cv2_b.e;
    }

    public int hashCode() {
        return ((((((((527 + this.a.hashCode()) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public cv2$b(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public cv2$b(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public cv2$b(Object obj, int i, int i2, long j) {
        this(obj, i, i2, j, -1);
    }

    public cv2$b(Object obj) {
        this(obj, -1L);
    }
}
