package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yi4 {
    public static final yi4 c = new yi4(-1, -1);
    public static final yi4 d = new yi4(0, 0);
    public static final String e = f85.A0(0);
    public static final String f = f85.A0(1);
    public final int a;
    public final int b;

    public yi4(int i, int i2) {
        fw3.d((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof yi4) {
            yi4 yi4Var = (yi4) obj;
            if (this.a == yi4Var.a && this.b == yi4Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.b;
        int i2 = this.a;
        return ((i2 >>> 16) | (i2 << 16)) ^ i;
    }

    public String toString() {
        return this.a + "x" + this.b;
    }
}
