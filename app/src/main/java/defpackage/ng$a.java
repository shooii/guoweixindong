package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ng$a {
    public static final ng$a e = new ng$a(-1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public ng$a(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f85.E0(i3) ? f85.i0(i3, i2) : -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ng$a)) {
            return false;
        }
        ng$a ng_a = (ng$a) obj;
        return this.a == ng_a.a && this.b == ng_a.b && this.c == ng_a.c;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    public String toString() {
        return "AudioFormat[sampleRate=" + this.a + ", channelCount=" + this.b + ", encoding=" + this.c + ']';
    }

    public ng$a(zr1 zr1Var) {
        this(zr1Var.H, zr1Var.G, zr1Var.I);
    }
}
