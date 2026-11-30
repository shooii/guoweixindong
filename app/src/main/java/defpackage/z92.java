package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class z92 implements Iterable, yh2 {
    public static final z92$a d = new z92$a(null);
    public final int a;
    public final int b;
    public final int c;

    public z92(int i, int i2, int i3) {
        if (i3 == 0) {
            xm5.a("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            xm5.a("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = py3.c(i, i2, i3);
        this.c = i3;
    }

    public final int a() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof z92)) {
            return false;
        }
        if (isEmpty() && ((z92) obj).isEmpty()) {
            return true;
        }
        z92 z92Var = (z92) obj;
        return this.a == z92Var.a && this.b == z92Var.b && this.c == z92Var.c;
    }

    public x92 f() {
        return new aa2(this.a, this.b, this.c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public boolean isEmpty() {
        int i = this.c;
        int i2 = this.a;
        int i3 = this.b;
        if (i > 0) {
            return i2 > i3;
        }
        return i2 < i3;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return f();
    }

    public String toString() {
        StringBuilder sb;
        int i;
        int i2 = this.c;
        int i3 = this.a;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(this.b);
            sb.append(" step ");
            i = this.c;
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(this.b);
            sb.append(" step ");
            i = -this.c;
        }
        sb.append(i);
        return sb.toString();
    }
}
