package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cn$1 implements cg {
    final /* synthetic */ Context a;
    final /* synthetic */ cn b;

    public cn$1(cn cnVar, Context context) {
        this.b = cnVar;
        this.a = context;
    }

    @Override // com.umeng.analytics.pro.cg
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: onConfigReady: empty config!");
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: onConfigReady:" + jSONObject);
        cm.a(this.a, 201, cn.a(), jSONObject, 3000L);
    }
}
