package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ct2$c$a implements Comparable {
    public final long a;
    public final long b;
    public final long c;

    public ct2$c$a(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public static /* synthetic */ long a(ct2$c$a ct2_c_a) {
        return ct2_c_a.b;
    }

    public static /* synthetic */ long b(ct2$c$a ct2_c_a) {
        return ct2_c_a.c;
    }

    public static /* synthetic */ long c(ct2$c$a ct2_c_a) {
        return ct2_c_a.a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return d((ct2$c$a) obj);
    }

    public int d(ct2$c$a ct2_c_a) {
        return Long.compare(this.a, ct2_c_a.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ct2$c$a)) {
            return false;
        }
        ct2$c$a ct2_c_a = (ct2$c$a) obj;
        return this.a == ct2_c_a.a && this.b == ct2_c_a.b && this.c == ct2_c_a.c;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c));
    }

    public /* synthetic */ ct2$c$a(long j, long j2, long j3, ct2$a ct2_a) {
        this(j, j2, j3);
    }
}
