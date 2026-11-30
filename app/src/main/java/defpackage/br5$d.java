package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum br5$d {
    Unknow(-1),
    NotContain(0),
    DidContain(1);

    private int d;

    br5$d(int i) {
        this.d = i;
    }

    public static br5$d a(int i) {
        br5$d br5_d = NotContain;
        if (i == br5_d.a()) {
            return br5_d;
        }
        br5$d br5_d2 = DidContain;
        return i == br5_d2.a() ? br5_d2 : Unknow;
    }

    public final int a() {
        return this.d;
    }
}
