package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ji1$d implements ji1 {
    public final String a;
    public final wy1 b;

    public ji1$d(String str, wy1 wy1Var) {
        str.getClass();
        wy1Var.getClass();
        this.a = str;
        this.b = wy1Var;
    }

    public final wy1 a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji1$d)) {
            return false;
        }
        ji1$d ji1_d = (ji1$d) obj;
        return nc2.a(this.a, ji1_d.a) && nc2.a(this.b, ji1_d.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "UseCaseMissing(requiredUseCases=" + this.a + ", featureRequiring=" + this.b + ')';
    }
}
