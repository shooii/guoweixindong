package com.tencent.rtmp.video.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class m implements Runnable {
    private final f a;

    private m(f fVar) {
        this.a = fVar;
    }

    public static Runnable a(f fVar) {
        return new m(fVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f$1.a(this.a);
    }
}
