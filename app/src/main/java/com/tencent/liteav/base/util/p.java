package com.tencent.liteav.base.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class p implements Runnable {
    private final m$a a;

    private p(m$a m_a) {
        this.a = m_a;
    }

    public static Runnable a(m$a m_a) {
        return new p(m_a);
    }

    @Override // java.lang.Runnable
    public final void run() {
        m$a m_a = this.a;
        m_a.b.a.execute(m_a.a);
    }
}
