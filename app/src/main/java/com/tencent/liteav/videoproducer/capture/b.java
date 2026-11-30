package com.tencent.liteav.videoproducer.capture;

import android.os.Handler;
import com.tencent.liteav.base.util.r;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class b implements r {
    private final Handler a;

    public b(Handler handler) {
        this.a = handler;
    }

    @Override // com.tencent.liteav.base.util.r
    public final void a(Runnable runnable) {
        this.a.post(runnable);
    }
}
