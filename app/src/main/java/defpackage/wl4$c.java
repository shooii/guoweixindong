package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class wl4$c extends v0 {
    public final CharSequence c;
    public final v90 d;
    public final boolean e;
    public int f = 0;
    public int g;

    public wl4$c(wl4 wl4Var, CharSequence charSequence) {
        this.d = wl4.a(wl4Var);
        this.e = wl4.b(wl4Var);
        this.g = wl4.c(wl4Var);
        this.c = charSequence;
    }

    @Override // defpackage.v0
    public /* bridge */ /* synthetic */ Object a() {
        return d();
    }

    public String d() {
        int iE;
        int i = this.f;
        while (true) {
            int i2 = this.f;
            if (i2 == -1) {
                return (String) b();
            }
            int iF = f(i2);
            if (iF == -1) {
                iF = this.c.length();
                this.f = -1;
                iE = -1;
            } else {
                iE = e(iF);
                this.f = iE;
            }
            if (iE == i) {
                int i3 = iE + 1;
                this.f = i3;
                if (i3 > this.c.length()) {
                    this.f = -1;
                }
            } else {
                while (i < iF && this.d.m(this.c.charAt(i))) {
                    i++;
                }
                while (iF > i && this.d.m(this.c.charAt(iF - 1))) {
                    iF--;
                }
                if (!this.e || i != iF) {
                    int i4 = this.g;
                    if (i4 == 1) {
                        iF = this.c.length();
                        this.f = -1;
                        while (iF > i && this.d.m(this.c.charAt(iF - 1))) {
                            iF--;
                        }
                    } else {
                        this.g = i4 - 1;
                    }
                    return this.c.subSequence(i, iF).toString();
                }
                i = this.f;
            }
        }
    }

    public abstract int e(int i);

    public abstract int f(int i);
}
