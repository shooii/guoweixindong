package com.tencent.liteav.videobase.videobase;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class a implements Runnable {
    private final View a;
    private final int b;

    private a(View view, int i) {
        this.a = view;
        this.b = i;
    }

    public static Runnable a(View view, int i) {
        return new a(view, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        DisplayTarget.lambda$setVisibility$0(this.a, this.b);
    }
}
