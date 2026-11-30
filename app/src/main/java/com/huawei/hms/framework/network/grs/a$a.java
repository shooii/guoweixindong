package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$a implements b {
    String a;
    Map<String, String> b;
    IQueryUrlsCallBack c;
    Context d;
    GrsBaseInfo e;
    com.huawei.hms.framework.network.grs.e.a f;

    public a$a(String str, Map<String, String> map, IQueryUrlsCallBack iQueryUrlsCallBack, Context context, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar) {
        this.a = str;
        this.b = map;
        this.c = iQueryUrlsCallBack;
        this.d = context;
        this.e = grsBaseInfo;
        this.f = aVar;
    }

    @Override // com.huawei.hms.framework.network.grs.b
    public void a(com.huawei.hms.framework.network.grs.g.d dVar) {
        String strJ = dVar.j();
        Map<String, String> mapA = a.a(strJ, this.a);
        if (!mapA.isEmpty()) {
            Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrls: Get URL from Current Called GRS Server Return [%s] Urls: %s", this.a, StringUtils.anonymizeMessage(new JSONObject(mapA).toString()));
            this.c.onCallBackSuccess(mapA);
            return;
        }
        Map<String, String> map = this.b;
        if (map != null && !map.isEmpty()) {
            Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrls: Return [%s][%s] Url: %s", this.a, StringUtils.anonymizeMessage(new JSONObject(this.b).toString()));
            this.c.onCallBackSuccess(this.b);
            return;
        }
        if (this.b != null) {
            Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", this.a);
            this.c.onCallBackFail(-5);
            return;
        }
        if (!TextUtils.isEmpty(strJ)) {
            Logger.e(a.a(), "The serviceName[%s] is not configured on the GRS server.", this.a);
        }
        Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrls: Get URL from Local JSON File");
        Map<String, String> mapA2 = com.huawei.hms.framework.network.grs.f.b.a(this.d.getPackageName()).a(this.d, this.f, this.e, this.a, true);
        if (mapA2 == null || mapA2.isEmpty()) {
            Logger.e(a.a(), "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", this.a);
        }
        if (mapA2 == null) {
            mapA2 = new ConcurrentHashMap<>();
        }
        Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", this.a, StringUtils.anonymizeMessage(new JSONObject(mapA2).toString()));
        this.c.onCallBackSuccess(mapA2);
    }

    @Override // com.huawei.hms.framework.network.grs.b
    public void a() {
        Map<String, String> map = this.b;
        if (map != null && !map.isEmpty()) {
            Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", this.a, StringUtils.anonymizeMessage(new JSONObject(this.b).toString()));
            this.c.onCallBackSuccess(this.b);
            return;
        }
        if (this.b != null) {
            Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", this.a);
            this.c.onCallBackFail(-3);
            return;
        }
        Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrls: Get URL from Local JSON File");
        Map<String, String> mapA = com.huawei.hms.framework.network.grs.f.b.a(this.d.getPackageName()).a(this.d, this.f, this.e, this.a, true);
        if (mapA == null || mapA.isEmpty()) {
            Logger.e(a.a(), "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", this.a);
        }
        if (mapA == null) {
            mapA = new ConcurrentHashMap<>();
        }
        Logger.i(a.a(), "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", this.a, StringUtils.anonymizeMessage(new JSONObject(mapA).toString()));
        this.c.onCallBackSuccess(mapA);
    }
}
