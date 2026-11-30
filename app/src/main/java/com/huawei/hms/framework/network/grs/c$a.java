package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.g.g;
import com.huawei.hms.framework.network.grs.g.h;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$a implements Callable<Boolean> {
    final /* synthetic */ Context a;
    final /* synthetic */ GrsBaseInfo b;
    final /* synthetic */ c c;

    public c$a(c cVar, Context context, GrsBaseInfo grsBaseInfo) {
        this.c = cVar;
        this.a = context;
        this.b = grsBaseInfo;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Boolean call() {
        c.a(this.c, new g());
        c.a(this.c, new com.huawei.hms.framework.network.grs.e.c(this.a, GrsApp.getInstance().getBrand(BundleUtil.UNDERLINE_TAG) + "share_pre_grs_conf_"));
        c.b(this.c, new com.huawei.hms.framework.network.grs.e.c(this.a, GrsApp.getInstance().getBrand(BundleUtil.UNDERLINE_TAG) + "share_pre_grs_services_"));
        c cVar = this.c;
        c.a(cVar, new com.huawei.hms.framework.network.grs.e.a(c.b(cVar), c.c(this.c), c.a(this.c)));
        c cVar2 = this.c;
        c.a(cVar2, new a(c.e(cVar2), c.d(this.c), c.a(this.c), c.c(this.c)));
        if (com.huawei.hms.framework.network.grs.f.b.a(this.a.getPackageName()) == null) {
            com.huawei.hms.framework.network.grs.e.c cVar3 = new com.huawei.hms.framework.network.grs.e.c(this.a, GrsApp.getInstance().getBrand(BundleUtil.UNDERLINE_TAG) + "share_pre_grs_local_conf_");
            String strA = cVar3.a(this.a.getPackageName() + "#localConfig", "");
            if (TextUtils.isEmpty(strA) || !new com.huawei.hms.framework.network.grs.f.b().a(this.a, strA)) {
                c.c().execute(new c$a$a(this, new com.huawei.hms.framework.network.grs.f.b(this.a, true), cVar3));
            }
        }
        String strC = new com.huawei.hms.framework.network.grs.g.j.c(this.b, this.a).c();
        Logger.v(c.d(), "scan serviceSet is: " + strC);
        String strA2 = c.c(this.c).a("services", "");
        String strA3 = h.a(strA2, strC);
        if (!TextUtils.isEmpty(strA3)) {
            c.c(this.c).b("services", strA3);
            Logger.i(c.d(), "postList is:" + StringUtils.anonymizeMessage(strA3));
            Logger.d(c.d(), "currentServices:" + StringUtils.anonymizeMessage(strA2));
            if (!strA3.equals(strA2)) {
                c.a(this.c).a(c.e(this.c).getGrsParasKey(true, true, this.a));
                c.a(this.c).a(new com.huawei.hms.framework.network.grs.g.j.c(this.b, this.a), null, null, c.c(this.c), c.e(this.c).getQueryTimeout());
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - c.e();
        if (c.e() == 0 || jElapsedRealtime / 3600000 > 24) {
            Logger.i(c.d(), "Try to clear unUsed sp data.");
            c.a(SystemClock.elapsedRealtime());
            c cVar4 = this.c;
            c.a(cVar4, c.b(cVar4).a());
        }
        c.d(this.c).b(this.b, this.a);
        return Boolean.TRUE;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Boolean call() {
        return call();
    }
}
