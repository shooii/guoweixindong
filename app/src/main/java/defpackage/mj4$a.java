package defpackage;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mj4$a {
    public static final Comparator d = new lj4();
    public final long a;
    public final long b;
    public final int c;

    public mj4$a(long j, long j2, int i) {
        fw3.d(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public static /* synthetic */ int a(mj4$a mj4_a, mj4$a mj4_a2) {
        return jg0.k().e(mj4_a.a, mj4_a2.a).e(mj4_a.b, mj4_a2.b).d(mj4_a.c, mj4_a2.c).j();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mj4$a.class == obj.getClass()) {
            mj4$a mj4_a = (mj4$a) obj;
            if (this.a == mj4_a.a && this.b == mj4_a.b && this.c == mj4_a.c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public String toString() {
        return f85.F("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }
}
