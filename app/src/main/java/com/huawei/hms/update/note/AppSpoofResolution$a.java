package com.huawei.hms.update.note;

import com.huawei.hms.availableupdate.a;
import com.huawei.hms.ui.AbstractDialog;
import com.huawei.hms.ui.AbstractDialog$Callback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AppSpoofResolution$a implements AbstractDialog$Callback {
    final /* synthetic */ AppSpoofResolution a;

    public AppSpoofResolution$a(AppSpoofResolution appSpoofResolution) {
        this.a = appSpoofResolution;
    }

    @Override // com.huawei.hms.ui.AbstractDialog$Callback
    public void onCancel(AbstractDialog abstractDialog) {
        a.c.a(true);
        AppSpoofResolution.a(this.a, null);
        AppSpoofResolution.a(this.a);
    }

    @Override // com.huawei.hms.ui.AbstractDialog$Callback
    public void onDoWork(AbstractDialog abstractDialog) {
        a.c.a(true);
        AppSpoofResolution.a(this.a, null);
        AppSpoofResolution.a(this.a);
    }
}
