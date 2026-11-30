package com.umeng.umzid;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Spy {
    public static boolean initSuccess = false;

    static {
        try {
            System.loadLibrary("umeng-spy");
            initSuccess = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String getID() {
        if (initSuccess) {
            return getNativeID(true);
        }
        return null;
    }

    public static native String getNativeID(boolean z);

    public static native String getNativeLibraryVersion();

    public static native String getNativeTag(boolean z, boolean z2, boolean z3);

    public static synchronized String getTag(Context context) {
        boolean zJ;
        if (context != null) {
            try {
                zJ = d.j(context);
            } catch (Throwable th) {
                throw th;
            }
        } else {
            zJ = false;
        }
        return getNativeTag(zJ, context != null ? d.i(context) : false, true);
    }

    public static String getVersion() {
        if (initSuccess) {
            return getNativeLibraryVersion();
        }
        return null;
    }
}
