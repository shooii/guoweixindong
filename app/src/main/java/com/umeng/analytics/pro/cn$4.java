package com.umeng.analytics.pro;

import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cn$4 implements UMImprintChangeCallback {
    final /* synthetic */ cn a;

    public cn$4(cn cnVar) {
        this.a = cnVar;
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        cm.a(UMGlobalContext.getAppContext(), 107, cn.a(), str2);
    }
}
