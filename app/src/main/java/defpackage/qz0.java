package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qz0 {
    public static final qz0 e = new qz0$b(0).e();
    public static final String f = f85.A0(0);
    public static final String g = f85.A0(1);
    public static final String h = f85.A0(2);
    public static final String i = f85.A0(3);
    public final int a;
    public final int b;
    public final int c;
    public final String d;

    public qz0(qz0$b qz0_b) {
        this.a = qz0$b.a(qz0_b);
        this.b = qz0$b.b(qz0_b);
        this.c = qz0$b.c(qz0_b);
        this.d = qz0$b.d(qz0_b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz0)) {
            return false;
        }
        qz0 qz0Var = (qz0) obj;
        return this.a == qz0Var.a && this.b == qz0Var.b && this.c == qz0Var.c && Objects.equals(this.d, qz0Var.d);
    }

    public int hashCode() {
        int i2 = (((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31;
        String str = this.d;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public /* synthetic */ qz0(qz0$b qz0_b, qz0$a qz0_a) {
        this(qz0_b);
    }
}
