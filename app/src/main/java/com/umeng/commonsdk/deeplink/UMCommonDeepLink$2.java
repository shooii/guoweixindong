package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.os.Handler;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMCommonDeepLink$2 implements g$a {
    final /* synthetic */ Context a;
    final /* synthetic */ Handler b;
    final /* synthetic */ InstallParamsCallback c;

    public UMCommonDeepLink$2(Context context, Handler handler, InstallParamsCallback installParamsCallback) {
        this.a = context;
        this.b = handler;
        this.c = installParamsCallback;
    }

    @Override // com.umeng.commonsdk.deeplink.g$a
    public void a(JSONObject jSONObject, String str, String str2) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] DDL onSuccess: path=" + str + ", refId=" + str2);
        e.a(this.a, jSONObject, str);
        Map mapA = e.a(this.a);
        if (mapA == null) {
            mapA = new HashMap();
        }
        UMCommonDeepLink.access$000(this.b, this.c, mapA);
    }

    @Override // com.umeng.commonsdk.deeplink.g$a
    public void a(int i, Throwable th) {
        String message = th != null ? th.getMessage() : "Unknown error";
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [deeplink] DDL onFailure: code=" + i + ", msg=" + message);
        UMCommonDeepLink.access$100(this.b, this.c, i, message);
    }
}
