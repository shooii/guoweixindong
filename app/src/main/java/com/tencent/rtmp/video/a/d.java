package com.tencent.rtmp.video.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class d implements Runnable {
    private final a$a a;
    private final Runnable b;

    private d(a$a a_a, Runnable runnable) {
        this.a = a_a;
        this.b = runnable;
    }

    public static Runnable a(a$a a_a, Runnable runnable) {
        return new d(a_a, runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a$a a_a = this.a;
        this.b.run();
        synchronized (a_a.e) {
            a_a.e.c.remove(a_a);
        }
    }
}
