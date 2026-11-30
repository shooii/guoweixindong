package com.tencent.liteav.videoconsumer.renderer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class l implements Runnable {
    private final j a;

    private l(j jVar) {
        this.a = jVar;
    }

    public static Runnable a(j jVar) {
        return new l(jVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.f(this.a);
    }
}
