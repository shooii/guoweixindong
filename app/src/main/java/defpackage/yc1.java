package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class yc1 {
    public final fn0 a;
    public final fn0 b;
    public final qp1 c;

    public yc1(fn0 fn0Var, fn0 fn0Var2, qp1 qp1Var) {
        this.a = fn0Var;
        this.b = fn0Var2;
        this.c = qp1Var;
    }

    public qp1 a() {
        return this.c;
    }

    public fn0 b() {
        return this.a;
    }

    public fn0 c() {
        return this.b;
    }

    public boolean d() {
        return this.b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof yc1)) {
            return false;
        }
        yc1 yc1Var = (yc1) obj;
        return Objects.equals(this.a, yc1Var.a) && Objects.equals(this.b, yc1Var.b) && Objects.equals(this.c, yc1Var.c);
    }

    public int hashCode() {
        return Objects.hashCode(this.c) ^ (Objects.hashCode(this.a) ^ Objects.hashCode(this.b));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.a);
        sb.append(" , ");
        sb.append(this.b);
        sb.append(" : ");
        qp1 qp1Var = this.c;
        sb.append(qp1Var == null ? "null" : Integer.valueOf(qp1Var.c()));
        sb.append(" ]");
        return sb.toString();
    }
}
