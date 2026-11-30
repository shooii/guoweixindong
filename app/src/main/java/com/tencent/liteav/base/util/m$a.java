package com.tencent.liteav.base.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class m$a {
    final Runnable a;
    final /* synthetic */ m b;
    private final Runnable c;
    private final Runnable d = p.a(this);
    private final long e;

    public m$a(m mVar, Runnable runnable, long j) {
        this.b = mVar;
        this.c = runnable;
        this.a = o.a(this, runnable);
        this.e = j;
    }

    public final void a() {
        this.b.b.postDelayed(this.d, this.e);
    }
}
