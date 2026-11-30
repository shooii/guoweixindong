package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ha5 {
    public static final ha5 e = new ha5(0, 0);
    public static final String f = f85.A0(0);
    public static final String g = f85.A0(1);
    public static final String h = f85.A0(3);
    public final int a;
    public final int b;
    public final int c;
    public final float d;

    public ha5(int i, int i2, float f2) {
        this.a = i;
        this.b = i2;
        this.c = 0;
        this.d = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ha5) {
            ha5 ha5Var = (ha5) obj;
            if (this.a == ha5Var.a && this.b == ha5Var.b && this.d == ha5Var.d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((217 + this.a) * 31) + this.b) * 31) + Float.floatToRawIntBits(this.d);
    }

    public ha5(int i, int i2) {
        this(i, i2, 1.0f);
    }
}
