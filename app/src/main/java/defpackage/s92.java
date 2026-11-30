package defpackage;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s92 {
    public static final s92 e = new s92(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public s92(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static s92 a(s92 s92Var, s92 s92Var2) {
        return b(Math.max(s92Var.a, s92Var2.a), Math.max(s92Var.b, s92Var2.b), Math.max(s92Var.c, s92Var2.c), Math.max(s92Var.d, s92Var2.d));
    }

    public static s92 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new s92(i, i2, i3, i4);
    }

    public static s92 c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static s92 d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return s92$a.a(this.a, this.b, this.c, this.d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s92.class != obj.getClass()) {
            return false;
        }
        s92 s92Var = (s92) obj;
        return this.d == s92Var.d && this.a == s92Var.a && this.c == s92Var.c && this.b == s92Var.b;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
