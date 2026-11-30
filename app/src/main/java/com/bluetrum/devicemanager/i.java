package com.bluetrum.devicemanager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ ABBlockDb a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;

    public /* synthetic */ i(ABBlockDb aBBlockDb, String str, long j) {
        this.a = aBBlockDb;
        this.b = str;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b, this.c);
    }
}
