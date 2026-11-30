package com.tencent.liteav.sdkcommon;

import android.widget.ScrollView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class l implements Runnable {
    private final g a;

    private l(g gVar) {
        this.a = gVar;
    }

    public static Runnable a(g gVar) {
        return new l(gVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScrollView scrollView = this.a.k;
        if (scrollView != null) {
            scrollView.fullScroll(130);
        }
    }
}
