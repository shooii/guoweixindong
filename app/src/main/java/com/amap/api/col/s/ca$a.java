package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum ca$a {
    Unknow(-1),
    NotAgree(0),
    DidAgree(1);

    private int d;

    ca$a(int i) {
        this.d = i;
    }

    public static ca$a a(int i) {
        ca$a ca_a = NotAgree;
        if (i == ca_a.a()) {
            return ca_a;
        }
        ca$a ca_a2 = DidAgree;
        return i == ca_a2.a() ? ca_a2 : Unknow;
    }

    public final int a() {
        return this.d;
    }
}
