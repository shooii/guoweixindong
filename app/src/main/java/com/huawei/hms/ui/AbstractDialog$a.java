package com.huawei.hms.ui;

import android.content.DialogInterface;
import android.content.DialogInterface$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractDialog$a implements DialogInterface$OnClickListener {
    final /* synthetic */ AbstractDialog a;

    public AbstractDialog$a(AbstractDialog abstractDialog) {
        this.a = abstractDialog;
    }

    @Override // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.fireDoWork();
    }
}
