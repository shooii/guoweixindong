package com.tencent.liteav.base.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class o implements Runnable {
    private final m$a a;
    private final Runnable b;

    private o(m$a m_a, Runnable runnable) {
        this.a = m_a;
        this.b = runnable;
    }

    public static Runnable a(m$a m_a, Runnable runnable) {
        return new o(m_a, runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        m$a m_a = this.a;
        this.b.run();
        synchronized (m_a.b) {
            m_a.b.c.remove(m_a);
        }
    }
}
