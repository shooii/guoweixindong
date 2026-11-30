package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fv4 {
    public static final fv4$a e = new fv4$a(null);
    public final int a;
    public final int b;
    public final int c;
    public final Function1 d;

    public fv4(int i, int i2, int i3, Function1 function1) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = function1;
    }

    public final Function1 a() {
        return this.d;
    }

    public final int b() {
        return this.c;
    }

    public final int c(boolean z) {
        return z ? this.b : this.a;
    }

    public final int d(boolean z) {
        if (this.c == 0) {
            return 0;
        }
        return z ? this.b : this.a;
    }

    public /* synthetic */ fv4(int i, int i2, int i3, Function1 function1, ts0 ts0Var) {
        this(i, i2, i3, function1);
    }
}
