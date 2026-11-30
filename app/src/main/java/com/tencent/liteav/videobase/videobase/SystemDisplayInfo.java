package com.tencent.liteav.videobase.videobase;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.i;
import com.tencent.liteav.base.util.l;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class SystemDisplayInfo {
    private static final String TAG = "SystemDisplayInfo";

    private static Display getDefaultDisplayByWindowManager(Context context) {
        if (context == null) {
            LiteavLog.e(TAG, "context is null.");
            return null;
        }
        try {
            return ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        } catch (Throwable th) {
            LiteavLog.e(TAG, "error getting display from window service.", th);
            return null;
        }
    }

    public static Display getDisplay() {
        if (nativeGetDisplayRotationObtainMethod() == 0) {
            return getDisplayByDisplayManager();
        }
        Display defaultDisplayByWindowManager = getDefaultDisplayByWindowManager();
        return defaultDisplayByWindowManager != null ? defaultDisplayByWindowManager : getDisplayByDisplayManager();
    }

    private static Display getDisplayByDisplayManager() {
        Context contextC = i.a().c();
        if (contextC == null) {
            contextC = ContextUtils.getApplicationContext();
        }
        if (contextC == null) {
            LiteavLog.e(TAG, "context is null.");
            return null;
        }
        if (LiteavSystemInfo.getSystemOSVersionInt() < 32) {
            return getDefaultDisplayByWindowManager(contextC);
        }
        try {
            return ((DisplayManager) contextC.getSystemService("display")).getDisplay(0);
        } catch (Throwable th) {
            LiteavLog.e(TAG, "error getting display from display service.", th);
            return getDefaultDisplayByWindowManager(contextC);
        }
    }

    public static l getDisplayRotation() {
        l displayRotationCorrection = getDisplayRotationCorrection();
        if (displayRotationCorrection != null) {
            return displayRotationCorrection;
        }
        try {
            Display display = getDisplay();
            if (display != null) {
                return surfaceRotationEnumToRotation(display.getRotation());
            }
        } catch (Exception e) {
            LiteavLog.e(TAG, "error getting display rotation.", e);
        }
        return l.NORMAL;
    }

    private static l getDisplayRotationCorrection() {
        int iNativeGetDisplayRotationCorrection = nativeGetDisplayRotationCorrection();
        if (l.b(iNativeGetDisplayRotationCorrection)) {
            return l.a(iNativeGetDisplayRotationCorrection);
        }
        return null;
    }

    public static int getDisplayRotationDegree() {
        return getDisplayRotation().mValue;
    }

    public static Size getDisplaySize() {
        try {
            Display display = getDisplay();
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getRealMetrics(displayMetrics);
                return new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
        } catch (Exception e) {
            LiteavLog.e(TAG, "error getting display size.", e);
        }
        return new Size(720, 1280);
    }

    private static native synchronized int nativeGetDisplayRotationCorrection();

    private static native synchronized int nativeGetDisplayRotationObtainMethod();

    private static l surfaceRotationEnumToRotation(int i) {
        if (i == 1) {
            return l.ROTATION_90;
        }
        if (i != 2) {
            return i != 3 ? l.NORMAL : l.ROTATION_270;
        }
        return l.ROTATION_180;
    }

    private static Display getDefaultDisplayByWindowManager() {
        return getDefaultDisplayByWindowManager(ContextUtils.getApplicationContext());
    }
}
