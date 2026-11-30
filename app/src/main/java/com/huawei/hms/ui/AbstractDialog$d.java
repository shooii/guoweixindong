package com.huawei.hms.ui;

import android.content.DialogInterface;
import android.content.DialogInterface$OnKeyListener;
import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractDialog$d implements DialogInterface$OnKeyListener {
    final /* synthetic */ AbstractDialog a;

    public AbstractDialog$d(AbstractDialog abstractDialog) {
        this.a = abstractDialog;
    }

    @Override // android.content.DialogInterface$OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (4 != i || keyEvent.getAction() != 1) {
            return false;
        }
        this.a.cancel();
        return true;
    }
}
