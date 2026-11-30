package com.umeng.analytics.process;

import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.statistics.AnalyticsConstants;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMProcessDBHelper$1 implements DBFileTraversalUtil$a {
    final /* synthetic */ UMProcessDBHelper a;

    public UMProcessDBHelper$1(UMProcessDBHelper uMProcessDBHelper) {
        this.a = uMProcessDBHelper;
    }

    @Override // com.umeng.analytics.process.DBFileTraversalUtil$a
    public void a() {
        if (AnalyticsConstants.SUB_PROCESS_EVENT) {
            UMWorkDispatch.sendEvent(UMProcessDBHelper.access$400(this.a), UMProcessDBDatasSender.UM_PROCESS_CONSTRUCTMESSAGE, UMProcessDBDatasSender.getInstance(UMProcessDBHelper.access$400(this.a)), null);
        }
    }
}
