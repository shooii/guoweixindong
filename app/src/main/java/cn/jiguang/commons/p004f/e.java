package cn.jiguang.commons.p004f;

import android.text.TextUtils;
import cn.jiguang.commons.C.a$g;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.g;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.w.a;
import cn.jiguang.commons.x.c;
import cn.jiguang.commons.x.d;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e {
    private String a;
    protected final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    protected final AtomicReference d = new AtomicReference();
    protected final AtomicBoolean e = new AtomicBoolean(false);
    private final AtomicBoolean f = new AtomicBoolean(false);
    protected final AtomicLong g = new AtomicLong(0);
    private final ConcurrentLinkedQueue h = new ConcurrentLinkedQueue();
    protected final String i;
    protected final long j;
    protected final String k;

    public e(String str, String str2, long j, String str3) {
        this.i = str2;
        this.j = j;
        this.k = str3;
        this.a = str;
        d();
        e();
    }

    private void a(long j) {
        ac.a().c(this.k + "config_last_request_time", j);
        this.g.set(j);
        a.a(this.a, "saved last request time:" + j);
    }

    private String c(String str, JSONObject jSONObject) {
        String str2;
        String str3;
        try {
            d dVarE = cn.jiguang.commons.x.e.e(a(str, jSONObject));
            int iD = dVarE.d();
            a.a(this.a, "response code from " + str + ":" + iD);
            if (iD == 200) {
                String strA = dVarE.a();
                a.a(this.a, "ori response=" + strA);
                if (TextUtils.isEmpty(strA)) {
                    str2 = this.a;
                    str3 = "response body is empty from " + str;
                } else {
                    try {
                        Object objA = a(strA);
                        if (a(objA)) {
                            m.c(this.i, strA);
                            this.d.set(objA);
                            return strA;
                        }
                    } catch (Exception e) {
                        a.c(this.a, "error parsing config from " + str + ":" + e.getMessage());
                        return null;
                    }
                }
                return null;
            }
            str2 = this.a;
            str3 = "response code is not 200 from " + str + ": " + iD;
            a.f(str2, str3);
            return null;
        } catch (Exception e2) {
            a.c(this.a, "error sending request to " + str + ":" + e2.getMessage());
            return null;
        }
    }

    private void d(f fVar) {
        f fVar2;
        Object objC;
        try {
            if (g.d()) {
                boolean zCompareAndSet = this.e.compareAndSet(false, true);
                String str = this.a;
                if (zCompareAndSet) {
                    a.a(str, "requesting config from network");
                    if (g() != null) {
                        a.a(this.a, "network config request successful");
                        cn.jiguang.commons.y.a.c(this.a);
                        objC = this.d.get();
                    } else {
                        objC = this.d.get();
                        if (objC == null) {
                            objC = c();
                            this.d.set(objC);
                        }
                    }
                    a(fVar, objC);
                    while (true) {
                        if (fVar2 == null) {
                            return;
                        }
                    }
                } else {
                    a.a(str, "request already in progress, adding callback to queue");
                    if (fVar != null) {
                        this.h.offer(fVar);
                    }
                    while (true) {
                        if (fVar2 == null) {
                            return;
                        }
                    }
                }
            } else {
                a.f(this.a, "network not available, using cached/default config");
                Object objC2 = c();
                this.d.set(objC2);
                a(fVar, objC2);
                while (true) {
                    if (fVar2 == null) {
                        return;
                    }
                }
            }
        } catch (Exception unused) {
            a(fVar, (Object) null);
            while (true) {
                if (fVar2 == null) {
                    return;
                }
            }
        } finally {
            this.e.set(false);
            while (true) {
                fVar2 = (f) this.h.poll();
                if (fVar2 != null) {
                    fVar2.a(this.d.get());
                }
            }
        }
    }

    private void e() {
        long jA = ac.a().a(this.k + "config_last_request_time", 0L);
        this.g.set(jA);
        a.a(this.a, "loaded last request time:" + jA);
    }

    public abstract c a(String str, JSONObject jSONObject);

    public abstract Object a(String str);

    public abstract JSONObject a();

    public abstract boolean a(Object obj);

    public abstract Object c();

    public abstract void d();

    public void f() {
        try {
            String strJ = m.j(this.i);
            if (TextUtils.isEmpty(strJ)) {
                return;
            }
            a.a(this.a, "recovering config from cache:" + this.i);
            Object objA = a(strJ);
            if (a(objA)) {
                this.d.set(objA);
                a.a(this.a, "config recovered from cache successfully");
            } else {
                m.d(this.i);
                a.f(this.a, "invalid config recovered from cache");
            }
        } catch (Exception e) {
            a.c(this.a, "error recovering config from cache:" + e.getMessage());
        }
    }

    public String g() {
        try {
            try {
                if (g.d()) {
                    JSONObject jSONObjectA = a();
                    String str = this.a;
                    if (jSONObjectA == null) {
                        a.f(str, "failed to build request parameters");
                    } else {
                        a.a(str, "requesting config with params:" + jSONObjectA.toString());
                        Iterator it = this.c.iterator();
                        while (it.hasNext()) {
                            String strC = c((String) it.next(), jSONObjectA);
                            if (strC != null) {
                                a(System.currentTimeMillis());
                                return strC;
                            }
                        }
                    }
                } else {
                    a.f(this.a, "network not available, skipping config request");
                }
            } catch (Exception e) {
                a.c(this.a, "request config failed:" + e.getMessage());
            }
            a(System.currentTimeMillis());
            return null;
        } catch (Throwable th) {
            a(System.currentTimeMillis());
            throw th;
        }
    }

    public static /* synthetic */ AtomicBoolean a(e eVar) {
        return eVar.f;
    }

    public static /* synthetic */ void a(e eVar, f fVar) {
        eVar.d(fVar);
    }

    public void a(f fVar) {
        this.f.set(true);
        c(fVar);
    }

    private void a(f fVar, Object obj) {
        if (fVar != null) {
            fVar.a(obj);
        }
    }

    public static /* synthetic */ String c(e eVar) {
        return eVar.a;
    }

    public void c(f fVar) {
        if (fVar == null) {
            return;
        }
        cn.jiguang.commons.C.a.c().a(new e$a(this, fVar), a$g.NETWORK);
    }
}
