package com.umeng.commonsdk.statistics.internal;

import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$2 implements UMImprintPreProcessCallback {
    final /* synthetic */ c a;

    public c$2(c cVar) {
        this.a = cVar;
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback
    public boolean onPreProcessImprintKey(String str, String str2) {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> onImprintValueChanged: key=" + str + "; value= " + str2);
        FieldManager.a().a(c.a(this.a));
        UMWorkDispatch.sendEvent(c.a(this.a), com.umeng.commonsdk.internal.a.s, com.umeng.commonsdk.internal.b.a(c.a(this.a)).a(), null);
        ImprintHandler.getImprintService(c.a(this.a)).a(AnalyticsConstants.ZERO_RESPONSE_FLAG);
        return true;
    }
}
