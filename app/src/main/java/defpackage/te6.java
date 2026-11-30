package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class te6 implements j85 {
    public boolean a = false;
    public boolean b = false;
    public oi1 c;
    public final he6 d;

    public te6(he6 he6Var) {
        this.d = he6Var;
    }

    public final void a(oi1 oi1Var, boolean z) {
        this.a = false;
        this.c = oi1Var;
        this.b = z;
    }

    @Override // defpackage.j85
    public final j85 b(String str) {
        d();
        this.d.e(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.j85
    public final j85 c(boolean z) {
        d();
        this.d.f(this.c, z ? 1 : 0, this.b);
        return this;
    }

    public final void d() {
        if (this.a) {
            throw new k81("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }
}
