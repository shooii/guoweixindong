package com.umeng.ccg;

import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$1 implements UMImprintChangeCallback {
    final /* synthetic */ d a;

    public d$1(d dVar) {
        this.a = dVar;
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        c.a(UMGlobalContext.getAppContext(), 107, d.a(), str2);
    }
}
