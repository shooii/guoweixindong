package com.huawei.hms.api;

import com.huawei.hms.common.internal.BindResolveClients;
import com.huawei.hms.ui.AbstractDialog;
import com.huawei.hms.ui.AbstractDialog$Callback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BindingFailedResolution$c implements AbstractDialog$Callback {
    final /* synthetic */ BindingFailedResolution a;

    public BindingFailedResolution$c(BindingFailedResolution bindingFailedResolution) {
        this.a = bindingFailedResolution;
    }

    @Override // com.huawei.hms.ui.AbstractDialog$Callback
    public void onCancel(AbstractDialog abstractDialog) {
        BindingFailedResolution.access$402(this.a, null);
        BindResolveClients.getInstance().unRegisterAll();
        BindingFailedResolution.access$100(this.a, 8);
    }

    @Override // com.huawei.hms.ui.AbstractDialog$Callback
    public void onDoWork(AbstractDialog abstractDialog) {
        BindingFailedResolution.access$402(this.a, null);
        BindResolveClients.getInstance().unRegisterAll();
        BindingFailedResolution.access$100(this.a, 8);
    }
}
