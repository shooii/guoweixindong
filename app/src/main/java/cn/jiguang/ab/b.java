package cn.jiguang.ab;

import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.av.v;
import cn.jiguang.av.x;
import cn.jiguang.internal.JConstants;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b implements Callable<cn.jiguang.ag.a> {
    private final k a;
    private final p b;
    private final f c;
    private final h d;

    public b(k kVar, p pVar, f fVar, h hVar) {
        this.b = pVar;
        this.a = kVar;
        this.c = fVar;
        this.d = hVar;
    }

    public cn.jiguang.ag.a a(g gVar) {
        cn.jiguang.ag.a cVar;
        if (this.b.a()) {
            return null;
        }
        h hVar = this.d;
        if (hVar == null || hVar.a) {
            this.b.a(new cn.jiguang.ad.e(-991, null));
            return null;
        }
        if (gVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(cn.jiguang.aa.a.n)) {
            String str = cn.jiguang.aa.a.n;
            gVar.a = str;
            gVar.c = InetAddress.getByName(str);
        }
        int i = cn.jiguang.aa.a.o;
        if (i > 0) {
            gVar.b = i;
        }
        cn.jiguang.w.f.d("ConnTask", "Open connection with ip=" + gVar.c + ", port:" + gVar.b);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (c.f(this.a.a)) {
            cn.jiguang.w.f.d("ConnTask", "start connect ssl socket");
            cVar = new cn.jiguang.ag.b(8128, 20);
        } else {
            cVar = new cn.jiguang.ag.c(8128, 20);
        }
        String strA = cn.jiguang.al.d.a().a(gVar.a, gVar.b, cVar.g);
        long jA = cn.jiguang.al.e.a(JConstants.getAppContext(), 1);
        int iA = cVar.a(gVar.a, gVar.b);
        if (iA == 0) {
            cn.jiguang.al.e.a(JConstants.getAppContext(), 1, jA);
        } else {
            cn.jiguang.al.e.a(JConstants.getAppContext(), 1, jA, iA, "");
        }
        if (this.b.a()) {
            x.a(cVar);
            cn.jiguang.al.d.a().d(strA, -991);
            return null;
        }
        if (this.d.a) {
            this.b.a(new cn.jiguang.ad.e(-991, null));
            x.a(cVar);
            cn.jiguang.al.d.a().d(strA, -991);
            return null;
        }
        cn.jiguang.al.d.a().d(strA, iA);
        if (iA == 0) {
            cn.jiguang.e.b.a(this.a.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.c((gVar.c instanceof Inet4Address) || v.g(gVar.a)).a(gVar.toString())});
            cn.jiguang.w.f.g("ConnTask", "Succeed to open connection - ip:" + gVar.c + ", port:" + gVar.b);
            this.b.a(cVar);
            e.a(this.a.a, gVar, 1, 0L);
            return cVar;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        this.a.a(2, gVar.a, gVar.b, cn.jiguang.d.b.b(this.a.a), jUptimeMillis2, iA);
        String str2 = "Failed(" + iA + ") to open connection - ip:" + gVar.c + ", port:" + gVar.b + ", cost:" + jUptimeMillis2;
        cn.jiguang.w.f.f("ConnTask", str2);
        e.a(this.a.a, gVar, -1, jUptimeMillis2);
        x.a(cVar);
        c$a.a(this.a.a, 1407, "连接某个ip失败: ".concat(str2));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ cn.jiguang.ag.a call() {
        return a();
    }

    public cn.jiguang.ag.a a() {
        try {
            if (this.c == null) {
                return null;
            }
            return a(this.c.a(this.a.b()));
        } catch (Throwable th) {
            String str = "run e:" + th;
            cn.jiguang.w.f.i("ConnTask", str);
            c$a.a(this.a.a, 1408, "连接某个ip 未知异常: ".concat(str));
            return null;
        }
    }
}
