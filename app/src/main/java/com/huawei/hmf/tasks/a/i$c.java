package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnCanceledListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class i$c implements OnCanceledListener {
    public final /* synthetic */ i a;

    public i$c(i iVar, i iVar2) {
        this.a = iVar2;
    }

    @Override // com.huawei.hmf.tasks.OnCanceledListener
    public void onCanceled() {
        this.a.a();
    }
}
