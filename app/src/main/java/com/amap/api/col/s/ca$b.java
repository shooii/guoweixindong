package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum ca$b {
    Unknow(-1),
    NotContain(0),
    DidContain(1);

    private int d;

    ca$b(int i) {
        this.d = i;
    }

    public static ca$b a(int i) {
        ca$b ca_b = NotContain;
        if (i == ca_b.a()) {
            return ca_b;
        }
        ca$b ca_b2 = DidContain;
        return i == ca_b2.a() ? ca_b2 : Unknow;
    }

    public final int a() {
        return this.d;
    }
}
