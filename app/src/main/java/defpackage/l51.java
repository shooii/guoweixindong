package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l51 {
    public static final l51 c = new l51(0, 0);
    public static final l51 d = new l51(1, 8);
    public static final l51 e = new l51(2, 10);
    public static final l51 f = new l51(3, 10);
    public static final l51 g = new l51(4, 10);
    public static final l51 h = new l51(5, 10);
    public static final l51 i = new l51(6, 10);
    public static final l51 j = new l51(6, 8);
    public final int a;
    public final int b;

    public l51(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    public static String c(int i2) {
        switch (i2) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public boolean d() {
        return e() && b() != 1 && a() == 10;
    }

    public boolean e() {
        return (b() == 0 || b() == 2 || a() == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l51) {
            l51 l51Var = (l51) obj;
            if (this.a == l51Var.b() && this.b == l51Var.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + c(this.a) + ", bitDepth=" + this.b + "}";
    }
}
