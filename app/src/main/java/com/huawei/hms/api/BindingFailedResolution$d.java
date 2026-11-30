package com.huawei.hms.api;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ui.AbstractPromptDialog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.hms.utils.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BindingFailedResolution$d extends AbstractPromptDialog {
    private BindingFailedResolution$d() {
    }

    @Override // com.huawei.hms.ui.AbstractDialog
    public String onGetMessageString(Context context) {
        String appName = Util.getAppName(context, null);
        String appName2 = Util.getAppName(context, HMSPackageManager.getInstance(context).getHMSPackageNameForMultiService());
        if (TextUtils.isEmpty(appName2)) {
            appName2 = "com.huawei.hwid";
        }
        return ResourceLoaderUtil.getString("hms_bindfaildlg_message", appName, appName2);
    }

    @Override // com.huawei.hms.ui.AbstractDialog
    public String onGetPositiveButtonString(Context context) {
        return ResourceLoaderUtil.getString("hms_confirm");
    }

    public /* synthetic */ BindingFailedResolution$d(BindingFailedResolution$a bindingFailedResolution$a) {
        this();
    }
}
