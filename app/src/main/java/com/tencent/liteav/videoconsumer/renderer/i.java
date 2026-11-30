package com.tencent.liteav.videoconsumer.renderer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class i implements Runnable {
    private final e a;

    private i(e eVar) {
        this.a = eVar;
    }

    public static Runnable a(e eVar) {
        return new i(eVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.a(this.a);
    }
}
