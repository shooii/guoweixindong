package com.umeng.commonsdk.deeplink;

import android.content.Context;
import com.huawei.hms.android.SystemUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$1 implements b$a {
    final /* synthetic */ Context a;
    final /* synthetic */ int b;
    final /* synthetic */ int c;
    final /* synthetic */ a d;

    public a$1(a aVar, Context context, int i, int i2) {
        this.d = aVar;
        this.a = context;
        this.b = i;
        this.c = i2;
    }

    @Override // com.umeng.commonsdk.deeplink.b$a
    public void a(Throwable th) {
        StringBuilder sb = new StringBuilder("--->>> [attribution] network error: ");
        sb.append(th != null ? th.getMessage() : SystemUtils.UNKNOWN);
        UMRTLog.e(UMRTLog.RTLOG_TAG, sb.toString());
        int i = this.c;
        a aVar = this.d;
        if (i >= 10) {
            a.a(aVar, "network retry budget exhausted");
        } else {
            a.a(aVar, this.a, this.b, i + 1);
        }
    }

    @Override // com.umeng.commonsdk.deeplink.b$a
    public void a(int i, JSONObject jSONObject) {
        a.a(this.d, this.a, i, jSONObject, this.b, this.c);
    }
}
