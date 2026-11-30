package com.umeng.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dw$a implements ef {
    protected boolean a;
    protected boolean b;
    protected int c;

    public dw$a(boolean z, boolean z2, int i) {
        this.a = z;
        this.b = z2;
        this.c = i;
    }

    @Override // com.umeng.analytics.pro.ef
    public ed a(er erVar) {
        dw dwVar = new dw(erVar, this.a, this.b);
        int i = this.c;
        if (i != 0) {
            dwVar.c(i);
        }
        return dwVar;
    }

    public dw$a(boolean z, boolean z2) {
        this(z, z2, 0);
    }

    public dw$a() {
        this(false, true);
    }
}
