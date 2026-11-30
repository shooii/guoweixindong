package com.huawei.hms.update.note;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ui.AbstractPromptDialog;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AppSpoofResolution$b extends AbstractPromptDialog {
    private AppSpoofResolution$b() {
    }

    @Override // com.huawei.hms.ui.AbstractDialog
    public String onGetMessageString(Context context) {
        String applicationName = new PackageManagerHelper(context).getApplicationName("com.huawei.hwid");
        String str = TextUtils.isEmpty(applicationName) ? "com.huawei.hwid" : applicationName;
        if (ResourceLoaderUtil.getmContext() == null) {
            ResourceLoaderUtil.setmContext(context);
        }
        return ResourceLoaderUtil.getString("hms_is_spoof", str);
    }

    @Override // com.huawei.hms.ui.AbstractDialog
    public String onGetPositiveButtonString(Context context) {
        if (ResourceLoaderUtil.getmContext() == null) {
            ResourceLoaderUtil.setmContext(context);
        }
        return ResourceLoaderUtil.getString("hms_confirm");
    }

    @Override // com.huawei.hms.ui.AbstractPromptDialog, com.huawei.hms.ui.AbstractDialog
    public String onGetTitleString(Context context) {
        if (ResourceLoaderUtil.getmContext() == null) {
            ResourceLoaderUtil.setmContext(context);
        }
        return ResourceLoaderUtil.getString("hms_spoof_hints");
    }

    public /* synthetic */ AppSpoofResolution$b(AppSpoofResolution$a appSpoofResolution$a) {
        this();
    }
}
