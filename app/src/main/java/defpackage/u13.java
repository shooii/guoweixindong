package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u13 {
    public final long a;
    public final List b;

    public u13(long j, List list) {
        this.a = j;
        this.b = list;
    }

    public w13 a(long j) {
        long j2;
        w13 w13Var = null;
        if (this.b.size() < 2) {
            return null;
        }
        boolean z = true;
        int size = this.b.size() - 1;
        long j3 = j;
        long j4 = -1;
        long j5 = -1;
        long j6 = -1;
        long j7 = -1;
        while (size >= 0) {
            u13$a u13_a = (u13$a) this.b.get(size);
            boolean z2 = (u13_a.a.equals("video/mp4") || u13_a.a.equals("video/quicktime")) ? z : false;
            if (size == 0) {
                j3 -= u13_a.d;
                j2 = 0;
            } else {
                j2 = j3 - u13_a.c;
            }
            long j8 = j3;
            j3 = j2;
            if (z2 && j3 != j8) {
                j7 = j8 - j3;
                j6 = j3;
            }
            if (size == 0) {
                j5 = j8;
                j4 = j3;
            }
            size--;
            w13Var = w13Var;
            z = true;
        }
        return (j6 == -1 || j7 == -1 || j4 == -1 || j5 == -1) ? w13Var : new w13(j4, j5, this.a, j6, j7);
    }
}
