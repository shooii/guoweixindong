package cn.jiguang.commons.p005g;

import android.text.TextUtils;
import cn.jiguang.commons.H.f;
import cn.jiguang.commons.L.ae;
import cn.jiguang.commons.L.af;
import cn.jiguang.commons.L.ag;
import cn.jiguang.commons.L.ah;
import cn.jiguang.commons.L.c;
import cn.jiguang.commons.L.d;
import cn.jiguang.commons.L.g;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.L.i;
import cn.jiguang.commons.L.j;
import cn.jiguang.commons.L.l;
import cn.jiguang.commons.L.q;
import cn.jiguang.commons.L.r;
import cn.jiguang.commons.L.r$c;
import cn.jiguang.commons.L.s;
import cn.jiguang.commons.L.v;
import cn.jiguang.commons.L.y;
import cn.jiguang.commons.p007i.e;
import cn.jiguang.commons.w.a;
import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.services.core.AMapException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o {
    private static final Set c;
    private final ConcurrentHashMap a;

    static {
        HashSet hashSet = new HashSet();
        c = hashSet;
        hashSet.add(Integer.valueOf(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR));
        hashSet.add(1110);
        hashSet.add(1502);
        hashSet.add(1501);
        hashSet.add(1505);
        hashSet.add(2801);
        hashSet.add(2800);
        hashSet.add(1601);
        hashSet.add(1608);
        hashSet.add(1602);
        hashSet.add(1615);
        hashSet.add(Integer.valueOf(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR));
        hashSet.add(Integer.valueOf(AMapException.CODE_AMAP_CLIENT_INVALID_PARAMETER));
    }

    private o() {
        this.a = new ConcurrentHashMap();
    }

    private Object a(int i, boolean z, Object... objArr) {
        if (i == 1026) {
            return j.t();
        }
        if (i == 1027) {
            return l.k() ? WakedResultReceiver.CONTEXT_KEY : "0";
        }
        if (i == 1113) {
            return ag.e();
        }
        if (i == 1114) {
            return af.a();
        }
        if (i == 1900) {
            return e.c();
        }
        if (i == 1901) {
            return e.a();
        }
        switch (i) {
            case 1001:
                return j.a();
            case 1002:
                return j.g();
            case 1003:
                return a();
            case 1004:
                return c();
            case AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT /* 1005 */:
                return j.d();
            case AMapException.CODE_AMAP_INVALID_USER_IP /* 1006 */:
                return d();
            case AMapException.CODE_AMAP_INVALID_USER_DOMAIN /* 1007 */:
                return j.h();
            default:
                if (i == 1022) {
                    return ae.l();
                }
                if (i == 1036) {
                    return j.j();
                }
                if (i == 1040) {
                    return i.h();
                }
                if (i == 1100) {
                    return c.a(i, z, false);
                }
                if (i == 1102) {
                    if (objArr != null && objArr.length > 0) {
                        Object obj = objArr[0];
                        if (obj instanceof Integer) {
                            return v.a(((Integer) obj).intValue());
                        }
                    }
                    return v.a(1);
                }
                if (i == 1110) {
                    return c.e(z);
                }
                if (i == 1200) {
                    return d.c();
                }
                if (i == 1800) {
                    return s.a(h.a()) ? WakedResultReceiver.CONTEXT_KEY : "0";
                }
                if (i == 2001) {
                    return j.e();
                }
                if (i == 2500) {
                    return y.i() ? WakedResultReceiver.CONTEXT_KEY : "0";
                }
                if (i == 2004) {
                    return ae.d();
                }
                if (i == 2005) {
                    return ae.e();
                }
                if (i == 2800) {
                    return f.e().g();
                }
                if (i == 2801) {
                    return ah.h();
                }
                switch (i) {
                    case AMapException.CODE_AMAP_USERKEY_PLAT_NOMATCH /* 1009 */:
                        return j.k();
                    case 1010:
                        return ah.i();
                    case AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS /* 1011 */:
                        return j.l();
                    case 1012:
                        return ae.f();
                    case 1013:
                        return j.n();
                    case 1014:
                        return j.c();
                    case 1015:
                        return j.p();
                    case 1016:
                        return f();
                    case 1017:
                        return j.q();
                    case 1018:
                        return g();
                    case 1019:
                        return j.r();
                    case 1020:
                        return j.s();
                    default:
                        switch (i) {
                            case 1029:
                                return j.o();
                            case 1030:
                                return j.f();
                            case 1031:
                                return j.m();
                            case 1032:
                                return j.i();
                            default:
                                switch (i) {
                                    case 1501:
                                        return ae.c();
                                    case 1502:
                                        return q.g().e();
                                    case 1503:
                                        return ah.m();
                                    case 1504:
                                        String strC = g.c();
                                        return !TextUtils.isEmpty(strC) ? strC.toLowerCase() : strC;
                                    case 1505:
                                        return ah.n();
                                    case 1506:
                                        return ae.i();
                                    case 1507:
                                        return ae.j();
                                    case 1508:
                                        return ah.r();
                                    case 1509:
                                        return ae.k();
                                    default:
                                        switch (i) {
                                            case 1601:
                                                return ah.q();
                                            case 1602:
                                                return ah.a();
                                            case 1603:
                                                try {
                                                    JSONArray jSONArray = new JSONArray();
                                                    jSONArray.put(ah.d());
                                                    jSONArray.put(ah.e());
                                                    return jSONArray;
                                                } catch (Throwable unused) {
                                                    return null;
                                                }
                                            case 1604:
                                                return ah.f();
                                            case 1605:
                                                return Integer.valueOf(ah.g());
                                            default:
                                                switch (i) {
                                                    case 1607:
                                                        return ah.p();
                                                    case 1608:
                                                        return ah.w();
                                                    case 1609:
                                                        return ah.o();
                                                    case 1610:
                                                        return String.valueOf(ah.x());
                                                    case 1611:
                                                        return String.valueOf(ah.v());
                                                    default:
                                                        switch (i) {
                                                            case 1613:
                                                                return cn.jiguang.commons.F.c.f();
                                                            case 1614:
                                                                return cn.jiguang.commons.F.c.e();
                                                            case 1615:
                                                                return ah.s();
                                                            default:
                                                                a.a("DeviceDataCollector", "get: " + i + " not impl");
                                                                return null;
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    private Object d(int i, boolean z, Object... objArr) {
        FutureTask futureTask = new FutureTask(new o$a(this, i, z, objArr));
        FutureTask futureTask2 = (FutureTask) r.a(this.a, (Object) Integer.valueOf(i), (r$c) new o$b(this, i, futureTask));
        if (futureTask2 == futureTask) {
            futureTask2.run();
        }
        try {
            Object obj = futureTask2.get(15L, TimeUnit.SECONDS);
            a.a("DeviceDataCollector", "cc:ok:" + i);
            return obj;
        } catch (TimeoutException unused) {
            a.f("DeviceDataCollector", "cc:timeout:" + i);
            futureTask2.cancel(true);
            return null;
        } catch (InterruptedException unused2) {
            Thread.currentThread().interrupt();
            a.f("DeviceDataCollector", "cc:interrupted:" + i);
            return null;
        } catch (ExecutionException e) {
            a.f("DeviceDataCollector", "cc:err:" + i + ":" + e.getCause().getMessage());
            return null;
        } finally {
            if (futureTask2.isDone()) {
                this.a.remove(Integer.valueOf(i));
                a.a("DeviceDataCollector", "cc:removed:" + i);
            }
        }
    }

    public static o e() {
        return o$c.a();
    }

    private String f() {
        return "";
    }

    private String g() {
        return "";
    }

    public Object c(int i, boolean z, Object... objArr) {
        try {
            if (!l.a().a(i, z)) {
                return null;
            }
            if (c.contains(Integer.valueOf(i))) {
                return d(i, z, objArr);
            }
            Object objA = a(i, z, objArr);
            a.a("DeviceDataCollector", "get: " + i + " ,new val=" + objA);
            cn.jiguang.commons.p002d.c.a().a(i, objA);
            return objA;
        } catch (Exception e) {
            a.c("DeviceDataCollector", "collectNewData configId: " + i + ", error: " + e.getMessage());
            return null;
        }
    }

    public /* synthetic */ o(o$a o_a) {
        this();
    }

    private String c() {
        return "";
    }

    private String d() {
        return "";
    }

    public static /* synthetic */ Object a(o oVar, int i, boolean z, Object[] objArr) {
        return oVar.a(i, z, objArr);
    }

    private String a() {
        return "";
    }
}
