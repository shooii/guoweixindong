package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum br5$f {
    Unknow(-1),
    NotShow(0),
    DidShow(1);

    private int d;

    br5$f(int i) {
        this.d = i;
    }

    public static br5$f a(int i) {
        br5$f br5_f = NotShow;
        if (i == br5_f.a()) {
            return br5_f;
        }
        br5$f br5_f2 = DidShow;
        return i == br5_f2.a() ? br5_f2 : Unknow;
    }

    public final int a() {
        return this.d;
    }
}
