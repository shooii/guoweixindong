package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnFailureListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class i$b implements OnFailureListener {
    public final /* synthetic */ i a;

    public i$b(i iVar, i iVar2) {
        this.a = iVar2;
    }

    @Override // com.huawei.hmf.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        this.a.a(exc);
    }
}
