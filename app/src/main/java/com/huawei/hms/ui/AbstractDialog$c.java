package com.huawei.hms.ui;

import android.content.DialogInterface;
import android.content.DialogInterface$OnCancelListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractDialog$c implements DialogInterface$OnCancelListener {
    final /* synthetic */ AbstractDialog a;

    public AbstractDialog$c(AbstractDialog abstractDialog) {
        this.a = abstractDialog;
    }

    @Override // android.content.DialogInterface$OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.a.fireCancel();
    }
}
