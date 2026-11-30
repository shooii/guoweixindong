package com.huawei.hms.update.note;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.DialogInterface$OnClickListener;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NotInstalledHmsResolution$a implements DialogInterface$OnClickListener {
    private final Activity a;

    public NotInstalledHmsResolution$a(Activity activity) {
        this.a = activity;
    }

    @Override // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        HMSLog.i("NotInstalledHmsResolution", "<Dialog onClick>");
        this.a.finish();
    }
}
