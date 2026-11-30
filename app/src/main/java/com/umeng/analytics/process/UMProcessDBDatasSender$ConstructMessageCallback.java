package com.umeng.analytics.process;

import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.utils.FileLockCallback;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMProcessDBDatasSender$ConstructMessageCallback implements FileLockCallback {
    final /* synthetic */ UMProcessDBDatasSender a;

    private UMProcessDBDatasSender$ConstructMessageCallback(UMProcessDBDatasSender uMProcessDBDatasSender) {
        this.a = uMProcessDBDatasSender;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str) {
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        UMProcessDBDatasSender uMProcessDBDatasSender = this.a;
        JSONObject jSONObject = uMProcessDBDatasSender.setupReportData(UMEnvelopeBuild.maxDataSpace(UMProcessDBDatasSender.access$000(uMProcessDBDatasSender)));
        if (jSONObject != null && jSONObject.length() >= 1) {
            JSONObject jSONObject2 = (JSONObject) jSONObject.opt("header");
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt("content");
            if (UMProcessDBDatasSender.access$000(this.a) != null && jSONObject2 != null && jSONObject3 != null && (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(UMProcessDBDatasSender.access$000(this.a), jSONObject2, jSONObject3)) != null) {
                this.a.removeCacheData(jSONObjectBuildEnvelopeWithExtHeader);
            }
        }
        return true;
    }

    public /* synthetic */ UMProcessDBDatasSender$ConstructMessageCallback(UMProcessDBDatasSender uMProcessDBDatasSender, UMProcessDBDatasSender$1 uMProcessDBDatasSender$1) {
        this(uMProcessDBDatasSender);
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str, Object obj) {
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i) {
        return false;
    }
}
