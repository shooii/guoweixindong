package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f90$b extends aq4 implements Comparable {
    public long k;

    public f90$b() {
    }

    public static /* synthetic */ long z(f90$b f90_b, long j) {
        f90_b.k = j;
        return j;
    }

    public int A(f90$b f90_b) {
        if (i() != f90_b.i()) {
            return i() ? 1 : -1;
        }
        long j = this.f - f90_b.f;
        if (j == 0) {
            j = this.k - f90_b.k;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return A((f90$b) obj);
    }

    public /* synthetic */ f90$b(f90$a f90_a) {
        this();
    }
}
