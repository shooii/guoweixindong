package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qt0$b implements pn0$a {
    public s25 b;
    public jw3 c;
    public String d;
    public boolean g;
    public boolean h;
    public boolean i;
    public final i42 a = new i42();
    public int e = 8000;
    public int f = 8000;

    @Override // defpackage.pn0$a
    public /* bridge */ /* synthetic */ pn0 a() {
        return b();
    }

    public qt0 b() {
        qt0 qt0Var = new qt0(this.d, this.e, this.f, this.g, this.h, this.a, this.c, this.i, null);
        s25 s25Var = this.b;
        if (s25Var != null) {
            qt0Var.i(s25Var);
        }
        return qt0Var;
    }

    public qt0$b c(boolean z) {
        this.g = z;
        return this;
    }

    public qt0$b d(String str) {
        this.d = str;
        return this;
    }
}
