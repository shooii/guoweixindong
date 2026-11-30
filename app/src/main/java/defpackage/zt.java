package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zt {
    public int a;

    public final void e(int i) {
        this.a = i | this.a;
    }

    public void f() {
        this.a = 0;
    }

    public final boolean g(int i) {
        return (this.a & i) == i;
    }

    public final boolean h() {
        return g(268435456);
    }

    public final boolean i() {
        return g(4);
    }

    public final boolean j() {
        return g(134217728);
    }

    public final boolean k() {
        return g(1);
    }

    public final boolean l() {
        return g(536870912);
    }

    public final boolean m() {
        return g(67108864);
    }

    public final void n(int i) {
        this.a = i;
    }
}
