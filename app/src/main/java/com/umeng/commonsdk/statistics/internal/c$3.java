package com.umeng.commonsdk.statistics.internal;

import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.o;
import com.umeng.analytics.pro.r$a;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$3 implements UMImprintChangeCallback {
    final /* synthetic */ c a;

    public c$3(c cVar) {
        this.a = cVar;
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> first onImprintValueChanged: key=" + str + "; value= " + str2);
        FieldManager.a().a(c.a(this.a), str2);
        UMWorkDispatch.sendEvent(c.a(this.a), com.umeng.commonsdk.internal.a.s, com.umeng.commonsdk.internal.b.a(c.a(this.a)).a(), null);
        if (FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: foregound count timer enabled.");
            if (!UMWorkDispatch.eventHasExist()) {
                UMWorkDispatch.sendEventEx(c.a(this.a), r$a.E, CoreProtocol.getInstance(c.a(this.a)), null, 0L);
            }
        }
        if (FieldManager.allow(com.umeng.commonsdk.utils.d.F)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: FirstResumeTrigger enabled.");
            o.a(c.a(this.a)).b(c.a(this.a));
        }
        ImprintHandler.getImprintService(c.a(this.a)).unregistImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, this);
    }
}
