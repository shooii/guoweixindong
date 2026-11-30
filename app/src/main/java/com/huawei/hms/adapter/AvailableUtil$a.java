package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.adapter.ui.UpdateAdapter;
import com.huawei.hms.common.HmsCheckedState;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.AgHmsUpdateState;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AvailableUtil$a implements Runnable {
    final /* synthetic */ Context a;

    public AvailableUtil$a(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        HMSLog.i("AvailableUtil", "enter asyncCheckHmsV3UpdateInfo");
        if (AvailableUtil.isInstallerLibExist(this.a)) {
            UpdateAdapter.invokeMethod("com.huawei.hms.adapter.ui.InstallerAdapter", "checkHmsUpdateInfo", new Object[]{this.a});
            HMSLog.i("AvailableUtil", "quit asyncCheckHmsV3UpdateInfo");
        } else {
            AgHmsUpdateState.getInstance().setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
            HMSLog.e("AvailableUtil", "asyncCheckHmsV3UpdateInfo installer is not exist");
        }
    }
}
