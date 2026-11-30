package com.tencent.liteav.audio2;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class h implements Executor {
    private final e a;

    private h(e eVar) {
        this.a = eVar;
    }

    public static Executor a(e eVar) {
        return new h(eVar);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        e.a(this.a, runnable);
    }
}
