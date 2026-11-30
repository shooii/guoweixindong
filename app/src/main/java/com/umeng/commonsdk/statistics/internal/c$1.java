package com.umeng.commonsdk.statistics.internal;

import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$1 implements UMImprintChangeCallback {
    final /* synthetic */ c a;

    public c$1(c cVar) {
        this.a = cVar;
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        if (FieldManager.b()) {
            FieldManager.a().a(c.a(this.a), str2);
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> apply imprint change and exit: key=" + str + "; value= " + str2);
            UMWorkDispatch.sendEvent(c.a(this.a), com.umeng.commonsdk.internal.a.w, com.umeng.commonsdk.internal.b.a(c.a(this.a)).a(), null);
        }
    }
}
