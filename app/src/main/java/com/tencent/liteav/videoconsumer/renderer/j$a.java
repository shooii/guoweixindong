package com.tencent.liteav.videoconsumer.renderer;

import android.view.ViewTreeObserver$OnPreDrawListener;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class j$a implements ViewTreeObserver$OnPreDrawListener {
    private final WeakReference<j> a;

    public j$a(j jVar) {
        this.a = new WeakReference<>(jVar);
    }

    @Override // android.view.ViewTreeObserver$OnPreDrawListener
    public final boolean onPreDraw() {
        j jVar = this.a.get();
        if (jVar == null) {
            return true;
        }
        j.d(jVar);
        return true;
    }
}
