package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i9$a {
    public final long a;
    public final iz4 b;
    public final int c;
    public final cv2$b d;
    public final long e;
    public final iz4 f;
    public final int g;
    public final cv2$b h;
    public final long i;
    public final long j;

    public i9$a(long j, iz4 iz4Var, int i, cv2$b cv2_b, long j2, iz4 iz4Var2, int i2, cv2$b cv2_b2, long j3, long j4) {
        this.a = j;
        this.b = iz4Var;
        this.c = i;
        this.d = cv2_b;
        this.e = j2;
        this.f = iz4Var2;
        this.g = i2;
        this.h = cv2_b2;
        this.i = j3;
        this.j = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i9$a.class == obj.getClass()) {
            i9$a i9_a = (i9$a) obj;
            if (this.a == i9_a.a && this.c == i9_a.c && this.e == i9_a.e && this.g == i9_a.g && this.i == i9_a.i && this.j == i9_a.j && Objects.equals(this.b, i9_a.b) && Objects.equals(this.d, i9_a.d) && Objects.equals(this.f, i9_a.f) && Objects.equals(this.h, i9_a.h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
