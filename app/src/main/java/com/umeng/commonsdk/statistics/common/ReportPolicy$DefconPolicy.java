package com.umeng.commonsdk.statistics.common;

import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.Defcon;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReportPolicy$DefconPolicy extends ReportPolicy$ReportStrategy {
    private Defcon defcon;
    private StatTracer tracer;

    public ReportPolicy$DefconPolicy(StatTracer statTracer, Defcon defcon) {
        this.tracer = statTracer;
        this.defcon = defcon;
    }

    @Override // com.umeng.commonsdk.statistics.common.ReportPolicy$ReportStrategy
    public boolean isValid() {
        return this.defcon.isOpen();
    }

    @Override // com.umeng.commonsdk.statistics.common.ReportPolicy$ReportStrategy
    public boolean shouldSendMessage(boolean z) {
        return System.currentTimeMillis() - UMEnvelopeBuild.getLastSuccessfulBuildTime(UMModuleRegister.getAppContext()) >= this.defcon.getReqInterval();
    }

    public boolean shouldSendMessageByInstant() {
        return System.currentTimeMillis() - UMEnvelopeBuild.getLastInstantBuildTime(UMModuleRegister.getAppContext()) >= this.defcon.getReqInterval();
    }
}
