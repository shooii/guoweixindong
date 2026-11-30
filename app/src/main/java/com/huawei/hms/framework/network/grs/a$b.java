package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$b implements b {
    String a;
    String b;
    IQueryUrlCallBack c;
    String d;
    Context e;
    GrsBaseInfo f;
    com.huawei.hms.framework.network.grs.e.a g;

    public a$b(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, String str3, Context context, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar) {
        this.a = str;
        this.b = str2;
        this.c = iQueryUrlCallBack;
        this.d = str3;
        this.e = context;
        this.f = grsBaseInfo;
        this.g = aVar;
    }

    @Override // com.huawei.hms.framework.network.grs.b
    public void a(com.huawei.hms.framework.network.grs.g.d dVar) {
        String strJ = dVar.j();
        Map<String, String> mapA = a.a(strJ, this.a);
        if (mapA.containsKey(this.b)) {
            String strA = a.a();
            String str = this.a;
            String str2 = this.b;
            Logger.i(strA, "GrsClientManager.ayncGetGrsUrl: Get URL from Current Called GRS Server, Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(mapA.get(str2)));
            this.c.onCallBackSuccess(mapA.get(this.b));
            return;
        }
        if (!TextUtils.isEmpty(this.d)) {
            String strA2 = a.a();
            String str3 = this.a;
            String str4 = this.b;
            Logger.i(strA2, "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", str3, str4, StringUtils.anonymizeMessage(mapA.get(str4)));
            this.c.onCallBackSuccess(this.d);
            return;
        }
        if (!TextUtils.isEmpty(this.d)) {
            Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", this.a, this.b);
            this.c.onCallBackFail(-5);
            return;
        }
        if (!TextUtils.isEmpty(strJ)) {
            Logger.e(a.a(), "The serviceName[%s][%s] is not configured on the GRS server.", this.a, this.b);
        }
        Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrl: Get URL from Local JSON File");
        String strA3 = com.huawei.hms.framework.network.grs.f.b.a(this.e.getPackageName()).a(this.e, this.g, this.f, this.a, this.b, true);
        if (strA3 == null || strA3.isEmpty()) {
            Logger.e(a.a(), "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", this.a, this.b);
        }
        Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", this.a, this.b, StringUtils.anonymizeMessage(strA3));
        this.c.onCallBackSuccess(strA3);
    }

    @Override // com.huawei.hms.framework.network.grs.b
    public void a() {
        if (!TextUtils.isEmpty(this.d)) {
            Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", this.a, this.b, StringUtils.anonymizeMessage(this.d));
            this.c.onCallBackSuccess(this.d);
            return;
        }
        if (!TextUtils.isEmpty(this.d)) {
            Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", this.a, this.b);
            this.c.onCallBackFail(-3);
            return;
        }
        Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrl: Get URL from Local JSON File");
        String strA = com.huawei.hms.framework.network.grs.f.b.a(this.e.getPackageName()).a(this.e, this.g, this.f, this.a, this.b, true);
        if (strA == null || strA.isEmpty()) {
            Logger.e(a.a(), "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", this.a, this.b);
        }
        Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", this.a, this.b, StringUtils.anonymizeMessage(strA));
        this.c.onCallBackSuccess(strA);
    }
}
