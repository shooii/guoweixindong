package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rf0$b {
    public int a;
    public int b;
    public int c;
    public byte[] d;
    public int e;
    public int f;

    public rf0$b(rf0 rf0Var) {
        this.a = rf0Var.a;
        this.b = rf0Var.b;
        this.c = rf0Var.c;
        this.d = rf0Var.d;
        this.e = rf0Var.e;
        this.f = rf0Var.f;
    }

    public rf0 a() {
        return new rf0(this.a, this.b, this.c, this.d, this.e, this.f, null);
    }

    public rf0$b b(int i) {
        this.f = i;
        return this;
    }

    public rf0$b c(int i) {
        this.b = i;
        return this;
    }

    public rf0$b d(int i) {
        this.a = i;
        return this;
    }

    public rf0$b e(int i) {
        this.c = i;
        return this;
    }

    public rf0$b f(byte[] bArr) {
        this.d = bArr;
        return this;
    }

    public rf0$b g(int i) {
        this.e = i;
        return this;
    }

    public rf0$b() {
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.e = -1;
        this.f = -1;
    }

    public /* synthetic */ rf0$b(rf0 rf0Var, rf0$a rf0_a) {
        this(rf0Var);
    }
}
