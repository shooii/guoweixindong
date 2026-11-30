package com.tencent.liteav.audio2.permission;

import android.os.Process;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::audio")
public class PermissionRequesterAndroid extends PermissionActivity$a {
    private static final String TAG = "PermissionRequesterAndroid";
    private static final List<String> mRequestedPermissions = new ArrayList();
    private final long mNativePermissionRequesterAndroid;

    public PermissionRequesterAndroid(long j) {
        this.mNativePermissionRequesterAndroid = j;
    }

    private void handleRequestPermissionsResult(String[] strArr) {
        for (String str : strArr) {
            nativeNotifyPermissionsResultFromJava(this.mNativePermissionRequesterAndroid, hasPermission(str));
        }
    }

    private boolean hasPermission(String str) {
        if (str == null || str.isEmpty()) {
            Log.w(TAG, "check permission is null.", new Object[0]);
            return true;
        }
        try {
            return LiteavSystemInfo.getSystemOSVersionInt() < 23 || ContextUtils.getApplicationContext().checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th) {
            Log.e(TAG, "check permission exception, " + th.getMessage(), new Object[0]);
            return true;
        }
    }

    private static native void nativeNotifyPermissionsResultFromJava(long j, boolean z);

    @Override // com.tencent.liteav.audio2.permission.PermissionActivity$a
    public void onRequestPermissionsResult(String[] strArr, int[] iArr) {
        handleRequestPermissionsResult(strArr);
        for (String str : strArr) {
            List<String> list = mRequestedPermissions;
            if (!list.contains(str)) {
                list.add(str);
            }
        }
    }

    public void requestPermission(String str) {
        if (str == null || str.isEmpty()) {
            Log.w(TAG, "request permission is null.", new Object[0]);
            return;
        }
        if (LiteavSystemInfo.getSystemOSVersionInt() < 23) {
            handleRequestPermissionsResult(new String[]{str});
            return;
        }
        List<String> list = mRequestedPermissions;
        if (list.contains(str)) {
            handleRequestPermissionsResult((String[]) list.toArray(new String[0]));
        } else {
            PermissionActivity.a(ContextUtils.getApplicationContext(), new String[]{str}, this);
        }
    }
}
