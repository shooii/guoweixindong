package com.huawei.hms.adapter.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.DialogInterface$OnClickListener;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NotInstalledHmsAdapter$b implements DialogInterface$OnClickListener {
    private final Activity a;

    public NotInstalledHmsAdapter$b(Activity activity) {
        this.a = activity;
    }

    @Override // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        HMSLog.i("NotInstalledHmsAdapter", "<Dialog onClick>");
        SystemManager.getInstance().notifyUpdateResult(30);
        this.a.finish();
    }
}
