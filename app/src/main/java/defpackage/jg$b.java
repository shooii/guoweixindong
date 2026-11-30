package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jg$b {
    public boolean a;
    public boolean b;
    public boolean c;

    public static /* synthetic */ boolean a(jg$b jg_b) {
        return jg_b.a;
    }

    public static /* synthetic */ boolean b(jg$b jg_b) {
        return jg_b.b;
    }

    public static /* synthetic */ boolean c(jg$b jg_b) {
        return jg_b.c;
    }

    public jg d() {
        if (this.a || !(this.b || this.c)) {
            return new jg(this, null);
        }
        uk5.a("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public jg$b e(boolean z) {
        this.a = z;
        return this;
    }

    public jg$b f(boolean z) {
        this.b = z;
        return this;
    }

    public jg$b g(boolean z) {
        this.c = z;
        return this;
    }
}
