package com.huawei.hms.utils;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.DialogInterface$OnShowListener;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UIUtil$a implements DialogInterface$OnShowListener {
    @Override // android.content.DialogInterface$OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        if (!(dialogInterface instanceof AlertDialog)) {
            HMSLog.e("UIUtil", "In enableFocusedForButtonsInTV, DialogInterface is invalid, dialog = " + dialogInterface);
        } else {
            AlertDialog alertDialog = (AlertDialog) dialogInterface;
            UIUtil.a(alertDialog, -2, false);
            UIUtil.a(alertDialog, -3, false);
            UIUtil.a(alertDialog, -1, true);
        }
    }
}
