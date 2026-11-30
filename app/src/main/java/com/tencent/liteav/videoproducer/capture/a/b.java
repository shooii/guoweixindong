package com.tencent.liteav.videoproducer.capture.a;

import android.hardware.Camera;
import android.hardware.Camera$AutoFocusCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class b implements Camera$AutoFocusCallback {
    private static final b a = new b();

    private b() {
    }

    public static Camera$AutoFocusCallback a() {
        return a;
    }

    @Override // android.hardware.Camera$AutoFocusCallback
    public final void onAutoFocus(boolean z, Camera camera) {
        a.a(z);
    }
}
