package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum br5$c {
    Unknow(-1),
    NotAgree(0),
    DidAgree(1);

    private int d;

    br5$c(int i) {
        this.d = i;
    }

    public static br5$c a(int i) {
        br5$c br5_c = NotAgree;
        if (i == br5_c.a()) {
            return br5_c;
        }
        br5$c br5_c2 = DidAgree;
        return i == br5_c2.a() ? br5_c2 : Unknow;
    }

    public final int a() {
        return this.d;
    }
}
