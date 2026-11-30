package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum ca$d {
    Unknow(-1),
    NotShow(0),
    DidShow(1);

    private int d;

    ca$d(int i) {
        this.d = i;
    }

    public static ca$d a(int i) {
        ca$d ca_d = NotShow;
        if (i == ca_d.a()) {
            return ca_d;
        }
        ca$d ca_d2 = DidShow;
        return i == ca_d2.a() ? ca_d2 : Unknow;
    }

    public final int a() {
        return this.d;
    }
}
