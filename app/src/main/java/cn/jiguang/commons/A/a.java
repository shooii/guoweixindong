package cn.jiguang.commons.A;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import cn.jiguang.commons.C.a$g;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.p000a.c;
import cn.jiguang.commons.p000a.d$a;
import cn.jiguang.commons.p001c.i;
import cn.jiguang.commons.p004f.j;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static final String p = d$a.o;
    private static final String q = d$a.p;
    private static final ThreadLocal r = new ThreadLocal();
    private static final HashMap s;
    private Context a;
    private AtomicBoolean c;
    private final ConcurrentLinkedQueue d;
    private final AtomicInteger e;
    private final AtomicReference f;
    private final AtomicLong g;
    private final AtomicInteger h;
    private volatile ScheduledFuture i;
    private final Object j;
    private final AtomicBoolean k;
    private final AtomicInteger l;
    private final AtomicInteger m;
    private final Runnable n;
    private final Runnable o;

    static {
        HashMap map = new HashMap();
        s = map;
        map.put(Integer.valueOf(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR), "11");
        map.put(1500, "6");
        map.put(1502, "7");
        map.put(1505, "9");
        map.put(1501, "8");
        map.put(1614, "14");
        map.put(1104, "18");
        map.put(1112, "19");
    }

    private a() {
        this.c = new AtomicBoolean(true);
        this.d = new ConcurrentLinkedQueue();
        this.e = new AtomicInteger(0);
        this.f = new AtomicReference();
        this.g = new AtomicLong(0L);
        this.h = new AtomicInteger(0);
        this.j = new Object();
        this.k = new AtomicBoolean(false);
        this.l = new AtomicInteger(0);
        this.m = new AtomicInteger(0);
        this.n = new a$a(this);
        this.o = new a$b(this);
        this.a = h.a();
    }

    private void a(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            HashMap mapE = e();
            HashMap map = new HashMap();
            for (String str : mapE.keySet()) {
                HashMap map2 = (HashMap) mapE.get(str);
                if (map2 != null && !map2.isEmpty()) {
                    map.put(str, new HashMap(map2));
                }
            }
            Iterator it = list.iterator();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (it.hasNext()) {
                a$e a_e = (a$e) it.next();
                if (a_e != null) {
                    String str2 = a_e.a;
                    String str3 = a_e.b;
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
                        i2++;
                        HashMap map3 = (HashMap) map.get(str3);
                        if (map3 == null) {
                            map3 = new HashMap();
                            map.put(str3, map3);
                        }
                        Integer num = (Integer) map3.get(str2);
                        map3.put(str2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    }
                }
                i3++;
            }
            if (i2 == 0) {
                return;
            }
            JSONObject jSONObjectA = a(map);
            int size = list.size();
            HashMap map4 = new HashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                a$e a_e2 = (a$e) it2.next();
                if (a_e2 != null && !TextUtils.isEmpty(a_e2.b)) {
                    Integer num2 = (Integer) map4.get(a_e2.b);
                    map4.put(a_e2.b, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                }
            }
            if (m.a(p, jSONObjectA)) {
                this.f.set(map);
                String str4 = "save ok, poll:" + size + ", valid:" + i2;
                if (i3 > 0) {
                    str4 = str4 + ", invalid:" + i3;
                }
                cn.jiguang.commons.w.a.a("JEXS", str4 + ", final size= :" + map.size());
                return;
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                a$e a_e3 = (a$e) it3.next();
                if (a_e3 != null && !TextUtils.isEmpty(a_e3.b) && !TextUtils.isEmpty(a_e3.a) && this.d.offer(a_e3)) {
                    i++;
                    this.e.incrementAndGet();
                }
            }
            String str5 = "save failed, poll:" + size + ", valid:" + i2;
            if (i3 > 0) {
                str5 = str5 + ", invalid:" + i3;
            }
            String str6 = str5 + ", requeued:" + i;
            if (i < i2) {
                str6 = str6 + ", requeue failed:" + (i2 - i);
            }
            cn.jiguang.commons.w.a.f("JEXS", str6);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JEXS", "process data err: " + th.getMessage());
        }
    }

    private HashMap c(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(JThirdPlatFormInterface.KEY_DATA);
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString(JThirdPlatFormInterface.EXCEPTION_TYPE);
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("stats");
                            if (!TextUtils.isEmpty(strOptString) && jSONObjectOptJSONObject2 != null) {
                                HashMap map2 = new HashMap();
                                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map2.put(next, Integer.valueOf(jSONObjectOptJSONObject2.optInt(next, 0)));
                                }
                                map.put(strOptString, map2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("JEXS", "extract data map err: " + th.getMessage());
                return map;
            }
        }
        return map;
    }

    private HashMap e() {
        HashMap map = (HashMap) this.f.get();
        if (map != null) {
            return map;
        }
        try {
            JSONObject jSONObjectI = m.i(p);
            if (jSONObjectI == null) {
                jSONObjectI = new JSONObject();
            }
            HashMap mapC = c(jSONObjectI);
            this.f.set(mapC);
            return mapC;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JEXS", "get cache err: " + th.getMessage());
            HashMap map2 = new HashMap();
            this.f.set(map2);
            return map2;
        }
    }

    private boolean g() {
        Boolean bool = (Boolean) r.get();
        return bool != null && bool.booleanValue();
    }

    private void h() {
        synchronized (this.j) {
            try {
                if ((this.i == null || this.i.isDone()) && !this.k.get()) {
                    this.i = cn.jiguang.commons.C.a.c().a(new a$c(this), 100L, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean i() {
        try {
            File file = new File(this.a.getFilesDir(), p);
            if (!file.exists() || file.length() <= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                return false;
            }
            cn.jiguang.commons.w.a.f("JEXS", "data too large: " + file.length() + " bytes, force report");
            return true;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JEXS", "check file size err: " + th.getMessage());
            return false;
        }
    }

    private boolean j() {
        try {
            i iVarA = j.j().a(3101);
            if (iVarA == null) {
                return false;
            }
            return Math.abs(System.currentTimeMillis() - c.c("JEXS")) >= iVarA.j();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JEXS", "check report interval error: " + e.getMessage());
            return false;
        }
    }

    public void d(Object obj) {
        a(String.valueOf(obj), "11");
    }

    public void f(Object obj) {
        a(String.valueOf(obj), g() ? "16" : "8");
    }

    public void k() {
        if (!this.c.get()) {
            cn.jiguang.commons.w.a.a("JEXS", "stats disabled, skip report");
            return;
        }
        boolean zJ = j();
        boolean zI = i();
        if (zJ || zI) {
            cn.jiguang.commons.w.a.a("JEXS", "start report");
            cn.jiguang.commons.C.a.c().a(this.o, a$g.NETWORK);
        }
    }

    public void l() {
        try {
            this.c.set(j.j().a(3101) != null);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JEXS", "update switch err: " + th.getMessage());
        }
    }

    public void m(Object obj) {
        a(String.valueOf(obj), "4");
    }

    public void n(Object obj) {
        a(String.valueOf(obj), g() ? "15" : "9");
    }

    public void o(Object obj) {
        a(String.valueOf(obj), "15");
    }

    public void d() {
        r.remove();
    }

    public static /* synthetic */ Object d(a aVar) {
        return aVar.j;
    }

    public static /* synthetic */ AtomicInteger f(a aVar) {
        return aVar.e;
    }

    public static a f() {
        return a$d.a();
    }

    public void g(Object obj) {
        a(String.valueOf(obj), "16");
    }

    public static /* synthetic */ void g(a aVar) {
        aVar.h();
    }

    public void k(Object obj) {
        a(String.valueOf(obj), "10");
    }

    public void l(Object obj) {
        a(String.valueOf(obj), "20");
    }

    public static /* synthetic */ AtomicInteger h(a aVar) {
        return aVar.m;
    }

    public void h(Object obj) {
        a(String.valueOf(obj), "7");
    }

    public void j(Object obj) {
        a(String.valueOf(obj), "6");
    }

    public static /* synthetic */ Runnable e(a aVar) {
        return aVar.n;
    }

    public void e(Object obj) {
        a(String.valueOf(obj), "14");
    }

    public void i(Object obj) {
        a(String.valueOf(obj), "17");
    }

    public /* synthetic */ a(a$a a_a) {
        this();
    }

    public static /* synthetic */ String c() {
        return q;
    }

    public static /* synthetic */ ConcurrentLinkedQueue c(a aVar) {
        return aVar.d;
    }

    public void c(Object obj) {
        a(String.valueOf(obj), "19");
    }

    private String a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            StringBuilder sb = new StringBuilder();
            try {
                Iterator<String> itKeys = jSONObject.keys();
                boolean z = true;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!z) {
                        sb.append("&");
                    }
                    z = false;
                    int iOptInt = jSONObject.optInt(next, 0);
                    sb.append(next);
                    sb.append("_");
                    sb.append(iOptInt);
                }
                return sb.toString();
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("JEXS", "convert stats err: " + th.getMessage());
            }
        }
        return "";
    }

    public static /* synthetic */ ScheduledFuture a(a aVar, ScheduledFuture scheduledFuture) {
        aVar.i = scheduledFuture;
        return scheduledFuture;
    }

    public static /* synthetic */ AtomicBoolean a(a aVar) {
        return aVar.k;
    }

    private JSONObject a(HashMap map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray();
                for (Object obj : map.keySet()) {
                    HashMap map2 = (HashMap) map.get(obj);
                    if (map2 != null && !map2.isEmpty()) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(JThirdPlatFormInterface.EXCEPTION_TYPE, obj);
                        JSONObject jSONObject3 = new JSONObject();
                        for (String str : map2.keySet()) {
                            Integer num = (Integer) map2.get(str);
                            if (num != null && num.intValue() > 0) {
                                jSONObject3.put(str, num);
                            }
                        }
                        jSONObject2.put("stats", jSONObject3);
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
                return jSONObject;
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("JEXS", "convert map to json err: " + th.getMessage());
            }
        }
        return jSONObject;
    }

    public void a(int i, int i2) {
        HashMap map = s;
        if (map.containsKey(Integer.valueOf(i))) {
            a(String.valueOf(i2), (String) map.get(Integer.valueOf(i)));
        }
    }

    private void a(int i, int i2, long j) {
        if (this.k.compareAndSet(false, true)) {
            synchronized (this.j) {
                try {
                    if (this.i != null && !this.i.isDone()) {
                        this.i.cancel(false);
                        this.i = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            cn.jiguang.commons.C.a.c().a(this.n, a$g.DEVICE_INFO);
            cn.jiguang.commons.w.a.a("JEXS", "trigger save, qsize:" + i);
        }
    }

    private void a(long j) {
        this.h.set(0);
        this.g.set(j);
    }

    public static /* synthetic */ void a(a aVar, int i, int i2, long j) {
        aVar.a(i, i2, j);
    }

    public static /* synthetic */ void a(a aVar, List list) {
        aVar.a(list);
    }

    public static /* synthetic */ void a(a aVar, JSONArray jSONArray) {
        aVar.a(jSONArray);
    }

    public void a(Object obj) {
        a(String.valueOf(obj), "18");
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            if (!this.c.get()) {
                cn.jiguang.commons.w.a.a("JEXS", "stats disabled");
                return;
            }
            if (!this.d.offer(new a$e(str, str2))) {
                cn.jiguang.commons.w.a.f("JEXS", "queue offer failed, dropped:" + this.l.incrementAndGet());
                return;
            }
            int iIncrementAndGet = this.e.incrementAndGet();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.g.get();
            int iIncrementAndGet2 = this.h.incrementAndGet();
            if (iIncrementAndGet >= 1000) {
                int i = this.m.get();
                if ((iIncrementAndGet == 1000 || (iIncrementAndGet % 5000 == 0 && iIncrementAndGet != i)) && this.m.compareAndSet(i, iIncrementAndGet)) {
                    cn.jiguang.commons.w.a.f("JEXS", "queue full, size: " + iIncrementAndGet + ", trigger save");
                }
            } else if (iIncrementAndGet < 5 && iIncrementAndGet2 < 30 && j < 1000) {
                h();
                return;
            }
            a(iIncrementAndGet, iIncrementAndGet2, j);
            a(jCurrentTimeMillis);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JEXS", "save data err: " + th.getMessage());
        }
    }

    public static /* synthetic */ String a() {
        return p;
    }

    private void a(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("stats")) != null && jSONObjectOptJSONObject.length() > 0) {
                    jSONObjectOptJSONObject2.put("result", a(jSONObjectOptJSONObject));
                    jSONObjectOptJSONObject2.remove("stats");
                }
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("JEXS", "convert result err: " + th.getMessage());
                return;
            }
        }
    }

    public void a(boolean z) {
        r.set(Boolean.valueOf(z));
    }
}
