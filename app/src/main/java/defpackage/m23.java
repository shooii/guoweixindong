package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m23 implements wx2$a {
    public final float a;
    public final float b;

    public m23(float f, float f2) {
        fw3.e(f >= -90.0f && f <= 90.0f && f2 >= -180.0f && f2 <= 180.0f, "Invalid latitude or longitude");
        this.a = f;
        this.b = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m23.class == obj.getClass()) {
            m23 m23Var = (m23) obj;
            if (this.a == m23Var.a && this.b == m23Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + qq1.a(this.a)) * 31) + qq1.a(this.b);
    }

    public String toString() {
        return "xyz: latitude=" + this.a + ", longitude=" + this.b;
    }
}
