package com.huawei.hms.framework.network.grs.g;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.network.grs.h.d$a;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class g {
    private static final ExecutorService b = ExecutorsUtils.newCachedThreadPool("GrsReqPool");
    private static final Map<String, com.huawei.hms.framework.network.grs.g.j.b> c = new ConcurrentHashMap(16);
    private static final Object d = new Object();
    private com.huawei.hms.framework.network.grs.e.a a;

    public d a(com.huawei.hms.framework.network.grs.g.j.c cVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2, int i) {
        Future<d> futureSubmit;
        String str2;
        String str3;
        Logger.d("RequestController", "request to server with service name is: " + str);
        String grsParasKey = cVar.b().getGrsParasKey(true, true, cVar.a());
        Logger.v("RequestController", "request spUrlKey: " + grsParasKey);
        synchronized (d) {
            try {
                if (NetworkUtil.isNetworkAvailable(cVar.a())) {
                    d$a d_aA = com.huawei.hms.framework.network.grs.h.d.a(grsParasKey);
                    Map<String, com.huawei.hms.framework.network.grs.g.j.b> map = c;
                    com.huawei.hms.framework.network.grs.g.j.b bVar = map.get(grsParasKey);
                    if (bVar != null && bVar.b()) {
                        futureSubmit = bVar.a();
                    } else if (d_aA == null || !d_aA.a()) {
                        Logger.d("RequestController", "hitGrsRequestBean == null or request block is released.");
                        futureSubmit = b.submit(new g$a(this, cVar, str, cVar2));
                        map.put(grsParasKey, new com.huawei.hms.framework.network.grs.g.j.b(futureSubmit));
                    }
                    if (i == -1) {
                        com.huawei.hms.framework.network.grs.g.j.d dVarA = com.huawei.hms.framework.network.grs.g.i.a.a(cVar.a());
                        i = dVarA != null ? dVarA.c() : 10;
                    }
                    Logger.i("RequestController", "use grsQueryTimeout %d", Integer.valueOf(i));
                    try {
                        return futureSubmit.get(i, TimeUnit.SECONDS);
                    } catch (InterruptedException e) {
                        e = e;
                        str2 = "RequestController";
                        str3 = "when check result, find InterruptedException, check others";
                        Logger.w(str2, str3, e);
                        return null;
                    } catch (CancellationException e2) {
                        e = e2;
                        str2 = "RequestController";
                        str3 = "when check result, find CancellationException, check others";
                        Logger.w(str2, str3, e);
                        return null;
                    } catch (ExecutionException e3) {
                        e = e3;
                        str2 = "RequestController";
                        str3 = "when check result, find ExecutionException, check others";
                        Logger.w(str2, str3, e);
                        return null;
                    } catch (TimeoutException e4) {
                        e = e4;
                        str2 = "RequestController";
                        str3 = "when check result, find TimeoutException, check others";
                        Logger.w(str2, str3, e);
                        return null;
                    } catch (Exception e5) {
                        e = e5;
                        str2 = "RequestController";
                        str3 = "when check result, find Other Exception, check others";
                        Logger.w(str2, str3, e);
                        return null;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ com.huawei.hms.framework.network.grs.e.a a(g gVar) {
        return gVar.a;
    }

    public static /* synthetic */ ExecutorService a() {
        return b;
    }

    public void a(com.huawei.hms.framework.network.grs.e.a aVar) {
        this.a = aVar;
    }

    private void a(d dVar, com.huawei.hms.framework.network.grs.b bVar) {
        if (bVar != null) {
            if (dVar == null) {
                Logger.v("RequestController", "GrsResponse is null");
                bVar.a();
            } else {
                Logger.v("RequestController", "GrsResponse is not null");
                bVar.a(dVar);
            }
        }
    }

    public static /* synthetic */ void a(g gVar, d dVar, com.huawei.hms.framework.network.grs.b bVar) {
        gVar.a(dVar, bVar);
    }

    public void a(com.huawei.hms.framework.network.grs.g.j.c cVar, com.huawei.hms.framework.network.grs.b bVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2, int i) {
        b.execute(new g$b(this, cVar, str, cVar2, i, bVar));
    }

    public void a(String str) {
        synchronized (d) {
            c.remove(str);
        }
    }
}
