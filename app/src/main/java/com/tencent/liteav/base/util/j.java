package com.tencent.liteav.base.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class j implements Runnable {
    private final i a;
    private final i$a b;
    private final boolean c;

    private j(i iVar, i$a i_a, boolean z) {
        this.a = iVar;
        this.b = i_a;
        this.c = z;
    }

    public static Runnable a(i iVar, i$a i_a, boolean z) {
        return new j(iVar, i_a, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        i.a(this.a, this.b, this.c);
    }
}
