package com.umeng.commonsdk.internal;

import com.umeng.ccg.ConfigListener;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$6 implements ConfigListener {
    final /* synthetic */ c a;

    public c$6(c cVar) {
        this.a = cVar;
    }

    @Override // com.umeng.ccg.ConfigListener
    public void onConfigReady(JSONObject jSONObject) {
        if (jSONObject == null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "onConfigReady: empty config!");
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "onConfigReady:" + jSONObject.toString());
        com.umeng.ccg.c.a(c.a(this.a), 201, com.umeng.ccg.d.a(), jSONObject);
    }
}
