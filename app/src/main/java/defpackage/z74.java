package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class z74 {
    public final float a;
    public final float b;

    public z74(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(z74 z74Var, z74 z74Var2, z74 z74Var3) {
        float f = z74Var2.a;
        float f2 = z74Var2.b;
        return ((z74Var3.a - f) * (z74Var.b - f2)) - ((z74Var3.b - f2) * (z74Var.a - f));
    }

    public static float b(z74 z74Var, z74 z74Var2) {
        return ys2.a(z74Var.a, z74Var.b, z74Var2.a, z74Var2.b);
    }

    public static void e(z74[] z74VarArr) {
        z74 z74Var;
        z74 z74Var2;
        z74 z74Var3;
        float fB = b(z74VarArr[0], z74VarArr[1]);
        float fB2 = b(z74VarArr[1], z74VarArr[2]);
        float fB3 = b(z74VarArr[0], z74VarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            z74Var = z74VarArr[0];
            z74Var2 = z74VarArr[1];
            z74Var3 = z74VarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            z74Var = z74VarArr[2];
            z74Var2 = z74VarArr[0];
            z74Var3 = z74VarArr[1];
        } else {
            z74Var = z74VarArr[1];
            z74Var2 = z74VarArr[0];
            z74Var3 = z74VarArr[2];
        }
        if (a(z74Var2, z74Var, z74Var3) < 0.0f) {
            z74 z74Var4 = z74Var3;
            z74Var3 = z74Var2;
            z74Var2 = z74Var4;
        }
        z74VarArr[0] = z74Var2;
        z74VarArr[1] = z74Var;
        z74VarArr[2] = z74Var3;
    }

    public final float c() {
        return this.a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z74) {
            z74 z74Var = (z74) obj;
            if (this.a == z74Var.a && this.b == z74Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
