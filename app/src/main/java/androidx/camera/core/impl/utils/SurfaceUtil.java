package androidx.camera.core.impl.utils;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class SurfaceUtil {
    static {
        System.loadLibrary("surface_util_jni");
    }

    public static SurfaceUtil$a a(Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        SurfaceUtil$a surfaceUtil$a = new SurfaceUtil$a();
        surfaceUtil$a.a = iArrNativeGetSurfaceInfo[0];
        surfaceUtil$a.b = iArrNativeGetSurfaceInfo[1];
        surfaceUtil$a.c = iArrNativeGetSurfaceInfo[2];
        return surfaceUtil$a;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}
