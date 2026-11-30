package cn.jiguang.al;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ap.g;
import cn.jiguang.ap.h;
import cn.jiguang.ap.j;
import cn.jiguang.av.i;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.w.f;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private ConcurrentHashMap<String, cn.jiguang.am.a> a;
    private AtomicBoolean b;
    private Context c;
    private boolean d;
    private String e;

    private d() {
        this.b = new AtomicBoolean(false);
        this.e = "netmt.catch";
    }

    public void a(Context context) {
        if (this.d) {
            return;
        }
        this.c = context.getApplicationContext();
        this.b.set(((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aR())).booleanValue());
        try {
            String strReplace = cn.jiguang.av.a.a(this.c).replace(this.c.getPackageName(), "");
            if (!TextUtils.isEmpty(strReplace)) {
                if (strReplace.startsWith(":")) {
                    strReplace = strReplace.substring(1);
                }
                if (!this.e.contains(strReplace)) {
                    this.e = "netmt.".concat(strReplace);
                }
            }
        } catch (Throwable unused) {
        }
        f.c("NetMoniterManager", "init DATAPATH :" + this.e);
        f.c("NetMoniterManager", "init state :" + this.b.get());
        if (this.b.get()) {
            this.a = new ConcurrentHashMap<>();
        } else {
            i.d(this.e);
        }
        this.d = true;
    }

    public String b(String str, int i, int i2) {
        String strC = "";
        if (this.b.get()) {
            try {
                g gVar = new g(this.c);
                gVar.a(str, i, i2 + "");
                strC = gVar.c();
                this.a.put(strC, gVar);
                return strC;
            } catch (Throwable th) {
                f.c("NetMoniterManager", "tcpRegisterStart wrong:" + th.getMessage());
            }
        }
        return strC;
    }

    public String c(String str, int i, int i2) {
        String strC = "";
        if (this.b.get()) {
            try {
                cn.jiguang.ap.f fVar = new cn.jiguang.ap.f(this.c);
                fVar.a(str, i, i2 + "");
                strC = fVar.c();
                this.a.put(strC, fVar);
                return strC;
            } catch (Throwable th) {
                f.c("NetMoniterManager", "tcpLoginStart wrong:" + th.getMessage());
            }
        }
        return strC;
    }

    public String d(String str, int i, int i2) {
        String strC = "";
        if (this.b.get()) {
            try {
                h hVar = new h(this.c);
                hVar.a(str, i, i2 + "");
                strC = hVar.c();
                this.a.put(strC, hVar);
                return strC;
            } catch (Throwable th) {
                f.c("NetMoniterManager", "tcpReportStart wrong:" + th.getMessage());
            }
        }
        return strC;
    }

    public void e(String str, int i) {
        cn.jiguang.am.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof g)) {
                    return;
                }
                ((g) aVarRemove).a(i);
                a(aVarRemove);
            } catch (Throwable th) {
                f.c("NetMoniterManager", "tcpRegisterEnd wrong:" + th.getMessage());
            }
        }
    }

    public void f(String str, int i) {
        cn.jiguang.am.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof cn.jiguang.ap.f)) {
                    return;
                }
                ((cn.jiguang.ap.f) aVarRemove).a(i);
                a(aVarRemove);
            } catch (Throwable th) {
                f.c("NetMoniterManager", "tcpLoginEnd wrong:" + th.getMessage());
            }
        }
    }

    public void g(String str, int i) {
        cn.jiguang.am.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof h)) {
                    return;
                }
                ((h) aVarRemove).a(i);
                a(aVarRemove);
            } catch (Throwable th) {
                f.c("NetMoniterManager", "tcpReportEnd wrong:" + th.getMessage());
            }
        }
    }

    public /* synthetic */ d(d$1 d_1) {
        this();
    }

    public String b(String str, int i) {
        String strC = "";
        if (this.b.get()) {
            try {
                cn.jiguang.ap.c cVar = new cn.jiguang.ap.c(this.c);
                cVar.a(str, i);
                strC = cVar.c();
                this.a.put(strC, cVar);
                return strC;
            } catch (Throwable th) {
                f.c("NetMoniterManager", "sisStart wrong:" + th.getMessage());
            }
        }
        return strC;
    }

    public void c(String str, int i) {
        cn.jiguang.am.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof cn.jiguang.ap.c)) {
                    return;
                }
                ((cn.jiguang.ap.c) aVarRemove).a(i);
                a(aVarRemove);
            } catch (Throwable th) {
                f.c("NetMoniterManager", "sisEnd wrong:" + th.getMessage());
            }
        }
    }

    public void d(String str, int i) {
        cn.jiguang.am.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof cn.jiguang.ap.d)) {
                    return;
                }
                ((cn.jiguang.ap.d) aVarRemove).a(i);
                a(aVarRemove);
            } catch (Throwable th) {
                f.c("NetMoniterManager", "tcpConnEnd wrong:" + th.getMessage());
            }
        }
    }

    public static /* synthetic */ Context b(d dVar) {
        return dVar.c;
    }

    public void b() {
        if (this.b.get()) {
            cn.jiguang.au.d.a("FUTURE_TASK", new d$2(this));
        }
    }

    private boolean b(Context context) {
        a(context);
        return this.b.get();
    }

    public String a(Context context, HttpRequest httpRequest, boolean z) {
        String strC = "";
        try {
            if (!b(context)) {
                return "";
            }
            j jVar = new j(this.c);
            jVar.a(httpRequest, z);
            strC = jVar.c();
            this.a.put(strC, jVar);
            return strC;
        } catch (Throwable th) {
            f.c("NetMoniterManager", "httpStart wrong:" + th.getMessage());
            return strC;
        }
    }

    public static /* synthetic */ String a(d dVar) {
        return dVar.e;
    }

    public String a(String str) {
        String strC = "";
        if (this.b.get()) {
            try {
                cn.jiguang.ap.a aVar = new cn.jiguang.ap.a(this.c);
                aVar.a(str);
                strC = aVar.c();
                this.a.put(strC, aVar);
                return strC;
            } catch (Throwable th) {
                f.c("NetMoniterManager", "dnsStart wrong:" + th.getMessage());
            }
        }
        return strC;
    }

    public String a(String str, int i, int i2) {
        String strC = "";
        if (this.b.get()) {
            try {
                cn.jiguang.ap.d dVar = new cn.jiguang.ap.d(this.c);
                dVar.a(str, i, i2 + "");
                strC = dVar.c();
                this.a.put(strC, dVar);
                return strC;
            } catch (Throwable th) {
                f.c("NetMoniterManager", "tcpConnStart wrong:" + th.getMessage());
            }
        }
        return strC;
    }

    public String a(String str, int i, int i2, int i3) {
        if (this.b.get()) {
            try {
                cn.jiguang.ap.e eVar = new cn.jiguang.ap.e(this.c);
                eVar.a(str, i, i2 + "", i3);
                a(eVar);
                return "";
            } catch (Throwable th) {
                f.c("NetMoniterManager", "tcpDisconnect wrong:" + th.getMessage());
            }
        }
        return "";
    }

    public static d a() {
        return d$a.a();
    }

    public void a(Context context, String str, HttpResponse httpResponse) {
        cn.jiguang.am.a aVarRemove;
        try {
            if (!b(context) || TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof j)) {
                return;
            }
            ((j) aVarRemove).a(httpResponse);
            a(aVarRemove);
        } catch (Throwable th) {
            f.c("NetMoniterManager", "httpEnd wrong:" + th.getMessage());
        }
    }

    public void a(Context context, boolean z) {
        a(context);
        synchronized (d.class) {
            try {
                if (this.b.get() != z) {
                    this.b.set(z);
                    cn.jiguang.e.b.a(this.c, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aR().a(Boolean.valueOf(z))});
                    f.c("NetMoniterManager", "change state :" + this.b.get());
                    if (this.b.get()) {
                        this.a = new ConcurrentHashMap<>();
                    } else {
                        this.a = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(cn.jiguang.am.a aVar) {
        cn.jiguang.au.d.a("FUTURE_TASK", new d$1(this, aVar));
    }

    public void a(String str, int i) {
        cn.jiguang.am.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof cn.jiguang.ap.a)) {
                    return;
                }
                ((cn.jiguang.ap.a) aVarRemove).a(i);
                a(aVarRemove);
            } catch (Throwable th) {
                f.c("NetMoniterManager", "dnsEnd wrong:" + th.getMessage());
            }
        }
    }
}
