package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r90 extends s52 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final s52[] g;

    public r90(String str, int i, int i2, long j, long j2, s52[] s52VarArr) {
        super("CHAP");
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.g = s52VarArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r90.class == obj.getClass()) {
            r90 r90Var = (r90) obj;
            if (this.c == r90Var.c && this.d == r90Var.d && this.e == r90Var.e && this.f == r90Var.f && Objects.equals(this.b, r90Var.b) && Arrays.equals(this.g, r90Var.g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31;
        String str = this.b;
        return i + (str != null ? str.hashCode() : 0);
    }
}
