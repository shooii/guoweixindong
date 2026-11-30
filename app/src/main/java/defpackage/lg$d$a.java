package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lg$d$a {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d = 0;

    public static /* synthetic */ boolean a(lg$d$a lg_d_a) {
        return lg_d_a.a;
    }

    public static /* synthetic */ boolean b(lg$d$a lg_d_a) {
        return lg_d_a.b;
    }

    public static /* synthetic */ boolean c(lg$d$a lg_d_a) {
        return lg_d_a.c;
    }

    public static /* synthetic */ int d(lg$d$a lg_d_a) {
        return lg_d_a.d;
    }

    public lg$d e() {
        if (this.a || !(this.b || this.c)) {
            return new lg$d(this, null);
        }
        uk5.a("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
        return null;
    }

    public lg$d$a f(int i) {
        this.d = i;
        return this;
    }

    public lg$d$a g(boolean z) {
        this.a = z;
        return this;
    }

    public lg$d$a h(boolean z) {
        this.b = z;
        return this;
    }

    public lg$d$a i(boolean z) {
        this.c = z;
        return this;
    }
}
