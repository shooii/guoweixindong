package com.bluetrum.devicemanager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ ABBlockDb a;
    public final /* synthetic */ String b;

    public /* synthetic */ h(ABBlockDb aBBlockDb, String str) {
        this.a = aBBlockDb;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
