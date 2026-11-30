package com.tencent.liteav.base.util;

import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SoLoader {
    private static final String TAG = "SoLoader";
    private static SoLoader$ExternalSoLoader mExternalSoLoader = null;
    private static boolean mHasLoaded = false;
    private static String mLibraryPath = "";
    private static final Object mLoadLock = new Object();

    public static String getLibraryPath() {
        return mLibraryPath;
    }

    public static boolean loadAllLibraries() {
        boolean zLoadLibraryDefault;
        synchronized (mLoadLock) {
            try {
                zLoadLibraryDefault = mHasLoaded;
                if (!zLoadLibraryDefault) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("txsoundtouch");
                    arrayList.add("txffmpeg");
                    arrayList.add("liteavsdk");
                    if (mExternalSoLoader != null) {
                        zLoadLibraryDefault = loadLibraryByExternal((String[]) arrayList.toArray(new String[arrayList.size()]));
                        mHasLoaded = zLoadLibraryDefault;
                    } else if (TextUtils.isEmpty(mLibraryPath)) {
                        zLoadLibraryDefault = loadLibraryDefault((String[]) arrayList.toArray(new String[arrayList.size()]));
                        mHasLoaded = zLoadLibraryDefault;
                    } else {
                        zLoadLibraryDefault = loadLibraryInCustomerPath((String[]) arrayList.toArray(new String[arrayList.size()]));
                        mHasLoaded = zLoadLibraryDefault;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zLoadLibraryDefault;
    }

    public static boolean loadLibrary(String str) {
        try {
            synchronized (mLoadLock) {
                try {
                    SoLoader$ExternalSoLoader soLoader$ExternalSoLoader = mExternalSoLoader;
                    if (soLoader$ExternalSoLoader != null) {
                        return soLoader$ExternalSoLoader.loadLibrary(new String[]{str});
                    }
                    if (TextUtils.isEmpty(mLibraryPath)) {
                        Log.w(TAG, "load library " + str + " from system path ");
                        System.loadLibrary(str);
                        return true;
                    }
                    boolean zLoadLibrary = loadLibrary(mLibraryPath, str);
                    Log.w(TAG, "load library " + str + " in customer path:" + zLoadLibrary);
                    return zLoadLibrary;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            Log.w(TAG, "load library " + str + " failed: " + th2);
            return false;
        }
    }

    private static boolean loadLibraryByExternal(String[] strArr) {
        SoLoader$ExternalSoLoader soLoader$ExternalSoLoader = mExternalSoLoader;
        if (soLoader$ExternalSoLoader != null && strArr != null && strArr.length != 0) {
            try {
                boolean zLoadLibrary = soLoader$ExternalSoLoader.loadLibrary(strArr);
                Arrays.toString(strArr);
                return zLoadLibrary;
            } catch (Throwable th) {
                Log.w(TAG, "load libraries " + Arrays.toString(strArr) + " by external: " + th);
            }
        }
        return false;
    }

    private static boolean loadLibraryDefault(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            try {
                for (String str : strArr) {
                    System.loadLibrary(str);
                }
                return true;
            } catch (Throwable th) {
                Log.w(TAG, "load libraries " + Arrays.toString(strArr) + " in default path error: " + th);
            }
        }
        return false;
    }

    private static boolean loadLibraryInCustomerPath(String[] strArr) {
        if (strArr == null || strArr.length == 0 || TextUtils.isEmpty(mLibraryPath)) {
            return false;
        }
        boolean zLoadLibrary = false;
        for (String str : strArr) {
            zLoadLibrary = loadLibrary(mLibraryPath, str);
            if (!zLoadLibrary) {
                break;
            }
        }
        return zLoadLibrary;
    }

    public static void setExternalSoLoader(SoLoader$ExternalSoLoader soLoader$ExternalSoLoader) {
        synchronized (mLoadLock) {
            mExternalSoLoader = soLoader$ExternalSoLoader;
        }
    }

    public static void setLibraryPath(String str) {
        Log.w(TAG, "setLibraryPath ".concat(String.valueOf(str)));
        mLibraryPath = str;
    }

    private static boolean loadLibrary(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Log.w(TAG, "load library " + str2 + " from path " + str);
            System.load(str + "/lib" + str2 + ".so");
            return true;
        } catch (Throwable th) {
            Log.w(TAG, "load library " + str2 + "in path" + str + " failed: " + th);
            return false;
        }
    }
}
