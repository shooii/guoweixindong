package cn.jiguang.ad;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.ab.k;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.av.n;
import cn.jiguang.av.v;
import cn.jiguang.av.x;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.Closeable;
import java.io.File;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h {
    private static int d;
    private final AtomicBoolean a;
    private final Map<cn.jiguang.ab.g, Pair<Integer, cn.jiguang.ag.a>> b;
    private final Map<cn.jiguang.ab.g, ConcurrentHashMap<Integer, h$c>> c;
    private Map<cn.jiguang.ab.g, Long> e;
    private Map<String, LinkedHashSet<cn.jiguang.ab.g>> f;

    private h() {
        this.a = new AtomicBoolean(false);
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.e = new HashMap();
        this.f = new HashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private String a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return z ? "ssl" : "normal";
        }
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1245458676:
                if (str.equals(PushSA.REPORT_ACTIVE_LAUNCH)) {
                    b = 0;
                }
                break;
            case -1177318867:
                if (str.equals("account")) {
                    b = 1;
                }
                break;
            case -1091230153:
                if (str.equals("android_awake_target2")) {
                    b = 2;
                }
                break;
            case -1051289244:
                if (str.equals("active_user")) {
                    b = 3;
                }
                break;
            case -1039745817:
                if (str.equals("normal")) {
                    b = 4;
                }
                break;
            case -820729752:
                if (str.equals(PushSA.REPORT_ACTIVE_TERMINATE)) {
                    b = 5;
                }
                break;
            case -693746763:
                if (str.equals("android_awake")) {
                    b = 6;
                }
                break;
            case -295020531:
                if (str.equals("android_notification_state")) {
                    b = 7;
                }
                break;
            case -31313123:
                if (str.equals("android_awake2")) {
                    b = 8;
                }
                break;
            case 96275:
                if (str.equals("aa3")) {
                    b = 9;
                }
                break;
            case 2986591:
                if (str.equals("aat3")) {
                    b = 10;
                }
                break;
            case 93223301:
                if (str.equals("awake")) {
                    b = Command.INFO_AUTO_ANSWER;
                }
                break;
            case 907150721:
                if (str.equals("detach_account")) {
                    b = 12;
                }
                break;
            case 1350272347:
                if (str.equals("android_awake_target")) {
                    b = Command.INFO_IS_TWS;
                }
                break;
            case 1973539834:
                if (str.equals("identify_account")) {
                    b = 14;
                }
                break;
        }
        switch (b) {
            case 0:
            case 3:
            case 5:
                return "active_user";
            case 1:
            case 12:
            case 14:
                return "account";
            case 2:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
                return "awake";
            case 4:
                return z ? "ssl" : "normal";
            case 7:
                return "android_notification_state";
            default:
                if (this.f.containsKey(str)) {
                    return str;
                }
                return z ? "ssl" : "normal";
        }
    }

    private LinkedHashSet<cn.jiguang.ab.g> b(Context context, Set<String> set) {
        LinkedHashSet<cn.jiguang.ab.g> linkedHashSet = new LinkedHashSet<>();
        cn.jiguang.ab.g gVarA = cn.jiguang.ab.g.a(cn.jiguang.aa.a.d());
        if (gVarA == null || !gVarA.a()) {
            Set<cn.jiguang.ab.g> setC = c(context, set);
            if (setC != null) {
                for (cn.jiguang.ab.g gVar : setC) {
                    if (gVar != null && gVar.a()) {
                        linkedHashSet.add(gVar);
                    }
                }
            }
        } else {
            linkedHashSet.add(gVarA);
        }
        cn.jiguang.w.f.c("TcpReporter", "tcp report find urls=" + linkedHashSet);
        try {
            Iterator<Map$Entry<cn.jiguang.ab.g, Long>> it = this.e.entrySet().iterator();
            while (it.hasNext()) {
                if (System.currentTimeMillis() - it.next().getValue().longValue() > 600000) {
                    it.remove();
                }
            }
            Iterator<cn.jiguang.ab.g> it2 = this.e.keySet().iterator();
            while (it2.hasNext()) {
                linkedHashSet.remove(it2.next());
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.d("TcpReporter", "remove black tcp urls err", th);
        }
        cn.jiguang.w.f.c("TcpReporter", "tcp report find urls and remove black List Tcp Urls =" + linkedHashSet);
        return linkedHashSet;
    }

    private Set<cn.jiguang.ab.g> c(Context context, Set<String> set) {
        c(context);
        boolean zA = a(context, set);
        String str = zA ? "ssl" : "normal";
        if (set != null && !set.isEmpty()) {
            Iterator<String> it = set.iterator();
            LinkedHashSet<cn.jiguang.ab.g> linkedHashSet = null;
            while (it.hasNext()) {
                LinkedHashSet<cn.jiguang.ab.g> linkedHashSet2 = this.f.get(a(it.next(), zA));
                if (linkedHashSet2 != null && !linkedHashSet2.isEmpty()) {
                    if (linkedHashSet == null) {
                        linkedHashSet = linkedHashSet2;
                    } else {
                        linkedHashSet.retainAll(linkedHashSet2);
                    }
                    if (linkedHashSet.isEmpty()) {
                    }
                }
            }
            return linkedHashSet;
        }
        return this.f.get(str);
    }

    public /* synthetic */ h(h$1 h_1) {
        this();
    }

    private void c(Context context) {
        Map<String, LinkedHashSet<cn.jiguang.ab.g>> map = this.f;
        if (map == null || map.isEmpty()) {
            String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aJ());
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                a(new JSONObject(str));
            } catch (JSONException unused) {
            }
        }
    }

    public static synchronized int b(Context context) {
        int iIntValue;
        try {
            Integer numValueOf = (Integer) cn.jiguang.e.b.b(context, cn.jiguang.e.a.aA());
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(Math.abs(new SecureRandom().nextInt(10000)));
            }
            iIntValue = (numValueOf.intValue() + 1) % 10000;
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aA().a(Integer.valueOf(iIntValue))});
        } catch (Throwable th) {
            throw th;
        }
        return iIntValue;
    }

    private static synchronized int b() {
        int i;
        i = (d + 1) % 10000;
        d = i;
        return i;
    }

    private void b(Context context, cn.jiguang.ab.g gVar) {
        cn.jiguang.ag.a aVar;
        h hVar;
        Context context2;
        cn.jiguang.ab.g gVar2;
        cn.jiguang.w.f.c("TcpReporter", "socket at " + gVar + " is connected, deal with waiting request");
        ConcurrentHashMap<Integer, h$c> concurrentHashMap = this.c.get(gVar);
        Pair<Integer, cn.jiguang.ag.a> pair = this.b.get(gVar);
        if (pair == null) {
            return;
        }
        if (concurrentHashMap != null && (aVar = (cn.jiguang.ag.a) pair.second) != null && aVar.b()) {
            for (h$c h_c : concurrentHashMap.values()) {
                if (h_c == null || h_c.h) {
                    hVar = this;
                    context2 = context;
                    gVar2 = gVar;
                } else {
                    hVar = this;
                    context2 = context;
                    gVar2 = gVar;
                    hVar.a(context2, ((Integer) pair.first).intValue(), aVar, gVar2, h_c);
                }
                this = hVar;
                context = context2;
                gVar = gVar2;
            }
        }
        cn.jiguang.ah.b.a().b(((Integer) pair.first).intValue() + 60000, 31000L, new h$b(context, gVar));
    }

    private void b(Context context, cn.jiguang.ab.g gVar, int i) {
        if (gVar == null) {
            return;
        }
        try {
            InetAddress inetAddress = gVar.c;
            new k(context).a(3, inetAddress != null ? inetAddress.getHostAddress() : gVar.a, gVar.b, cn.jiguang.d.b.b(context), 0L, i);
        } catch (Throwable unused) {
        }
        this.e.put(gVar, Long.valueOf(System.currentTimeMillis()));
    }

    public static /* synthetic */ void b(h hVar, Context context, cn.jiguang.ab.g gVar) {
        hVar.b(context, gVar);
    }

    private h$c a(cn.jiguang.ab.g gVar, int i) {
        ConcurrentHashMap<Integer, h$c> concurrentHashMap;
        if (gVar == null || (concurrentHashMap = this.c.get(gVar)) == null) {
            return null;
        }
        h$c h_c = concurrentHashMap.get(Integer.valueOf(i));
        concurrentHashMap.remove(Integer.valueOf(i));
        return h_c;
    }

    public static /* synthetic */ h$c a(h hVar, cn.jiguang.ab.g gVar, int i) {
        return hVar.a(gVar, i);
    }

    public static h a() {
        return h$a.a();
    }

    public h$c a(Context context, JSONObject jSONObject, cn.jiguang.y.g$a g_a, File file, Set<String> set, ReportCallBack reportCallBack, String str) {
        h$c h_c = new h$c();
        h_c.a = jSONObject;
        h_c.b = g_a;
        h_c.c = file;
        h_c.d = set;
        h_c.e = b(context);
        h_c.i = reportCallBack;
        h_c.j = str;
        return h_c;
    }

    public void a(Context context) {
        cn.jiguang.w.f.c("TcpReporter", "closeSocket sockets:" + this.b);
        Iterator<Map$Entry<cn.jiguang.ab.g, Pair<Integer, cn.jiguang.ag.a>>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            cn.jiguang.ab.g key = it.next().getKey();
            cn.jiguang.w.f.c("TcpReporter", "closeSocket IpPort:" + key);
            a(context, key, -3);
        }
    }

    private void a(Context context, int i, cn.jiguang.ag.a aVar, cn.jiguang.ab.g gVar, h$c h_c) {
        byte[] bArrA = a(context, h_c.b, h_c.e, h_c.d);
        if (bArrA == null || bArrA.length == 0) {
            cn.jiguang.w.f.c("TcpReporter", "package data failed, give up, data=" + h_c);
            a(context, h_c, -1);
            return;
        }
        cn.jiguang.ah.b.a().b(h_c.e + 50000, 15000L, new h$b(context, h_c));
        h_c.h = true;
        int iA = aVar.a(bArrA);
        StringBuilder sb = new StringBuilder("send tcp data, len=");
        sb.append(bArrA.length);
        sb.append(", data=");
        sb.append(h_c);
        sb.append(", use ssl: ");
        sb.append(aVar instanceof cn.jiguang.ag.b);
        sb.append(", send ");
        sb.append(iA == 0 ? "succeed" : "failed");
        cn.jiguang.w.f.c("TcpReporter", sb.toString());
        cn.jiguang.al.c.a().b(aVar.h + ":" + aVar.i, h_c.d.toString(), bArrA.length);
        cn.jiguang.ah.b.a().b(i + 60000, 31000L, new h$b(context, gVar));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cf  */
    private void a(Context context, cn.jiguang.ab.g gVar) {
        cn.jiguang.ag.a aVar;
        String str;
        if (gVar == null) {
            return;
        }
        try {
            Pair<Integer, cn.jiguang.ag.a> pair = this.b.get(gVar);
            if (pair != null && (aVar = (cn.jiguang.ag.a) pair.second) != null && !aVar.b()) {
                String strD = cn.jiguang.al.d.a().d(gVar.a, gVar.b, aVar.g);
                int iA = aVar.a(gVar.a, gVar.b);
                cn.jiguang.w.f.c("TcpReporter", "start tcp report socket(" + pair.first + "):" + gVar + ", code: " + iA);
                if (iA != 0) {
                    a(context, gVar, 0);
                    cn.jiguang.al.d.a().g(strD, iA);
                } else {
                    cn.jiguang.z.b.c(new h$b(context, 2, gVar));
                    cn.jiguang.al.d.a().g(strD, 0);
                    h$b h_b = new h$b(context, gVar);
                    while (!this.a.get()) {
                        try {
                            a(context, aVar.a(), gVar);
                            cn.jiguang.ah.b.a().b(((Integer) pair.first).intValue() + 60000, 31000L, h_b);
                        } catch (e e) {
                            if (e.a != -997) {
                                cn.jiguang.w.f.i("TcpReporter", "recv failed with error:" + e);
                            }
                            a(context, gVar, 0);
                            if (this.a.get()) {
                                str = "Break receiving by wantStop";
                            } else {
                                str = "disconnected";
                            }
                            cn.jiguang.w.f.i("TcpReporter", str);
                        }
                    }
                }
                a(context, gVar, 0);
                if (this.a.get()) {
                    str = "Break receiving by wantStop";
                } else {
                    str = "disconnected";
                }
                cn.jiguang.w.f.i("TcpReporter", str);
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.b("TcpReporter", "socket exception", th);
        }
    }

    private void a(Context context, cn.jiguang.ab.g gVar, int i) {
        int iIntValue;
        StringBuilder sb;
        Pair<Integer, cn.jiguang.ag.a> pairRemove = this.b.remove(gVar);
        if (pairRemove != null) {
            iIntValue = ((Integer) pairRemove.first).intValue();
            x.a((Closeable) pairRemove.second);
            cn.jiguang.w.f.c("TcpReporter", "closeSocket final");
        } else {
            iIntValue = 0;
        }
        ConcurrentHashMap<Integer, h$c> concurrentHashMapRemove = this.c.remove(gVar);
        if (i == 0 && !n.a()) {
            i = -2;
        }
        if (concurrentHashMapRemove == null || concurrentHashMapRemove.size() <= 0) {
            if (iIntValue > 0) {
                cn.jiguang.w.f.c("TcpReporter", "socket(" + iIntValue + ") at " + gVar + " is disconnected, no task left");
                return;
            }
            return;
        }
        if (i == 0) {
            sb = new StringBuilder("socket(");
            sb.append(iIntValue);
            sb.append(") at ");
            sb.append(gVar);
            sb.append(" is disconnected, go on send waiting request");
        } else {
            sb = new StringBuilder("socket(");
            sb.append(iIntValue);
            sb.append(") at ");
            sb.append(gVar);
            sb.append(" is disconnected, finish waiting request, code=");
            sb.append(i);
        }
        cn.jiguang.w.f.c("TcpReporter", sb.toString());
        for (h$c h_c : concurrentHashMapRemove.values()) {
            if (h_c != null) {
                cn.jiguang.ah.b.a().b(h_c.e + 50000);
                if (i == 0) {
                    a(context, h_c);
                } else {
                    h$b h_b = new h$b(context, 3, h_c);
                    h$b.a(h_b, i);
                    cn.jiguang.z.b.c(h_b);
                }
            }
        }
    }

    private synchronized void a(Context context, cn.jiguang.ab.g gVar, h$c h_c) throws Throwable {
        Throwable th;
        cn.jiguang.ag.a aVar;
        h hVar;
        try {
            try {
                Pair<Integer, cn.jiguang.ag.a> pair = this.b.get(gVar);
                if (pair != null) {
                    try {
                        aVar = (cn.jiguang.ag.a) pair.second;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    aVar = null;
                }
                cn.jiguang.ag.a aVar2 = aVar;
                boolean zA = a(context, h_c.d);
                if (aVar2 != null) {
                    if (aVar2.b()) {
                        hVar = this;
                        hVar.a(context, ((Integer) pair.first).intValue(), aVar2, gVar, h_c);
                    }
                    return;
                }
                this.b.put(gVar, new Pair<>(Integer.valueOf(b()), zA ? new cn.jiguang.ag.b(30720, 19) : new cn.jiguang.ag.c(30720, 19)));
                cn.jiguang.au.d.a((zA || !cn.jiguang.ab.c.g(context)) ? "ONCE_TASK" : "FUTURE_TASK", new h$b(context, 1, gVar));
                hVar = this;
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
        throw th;
    }

    public void a(Context context, h$c h_c) {
        cn.jiguang.ab.g next;
        try {
            boolean z = h_c.g == null;
            if (z) {
                cn.jiguang.ah.b.a().a(context);
                h_c.g = b(context, h_c.d);
                cn.jiguang.w.f.c("TcpReporter", "tcp report begin=" + h_c);
            }
            if (!n.a()) {
                a(context, h_c, -2);
                return;
            }
            LinkedHashSet<cn.jiguang.ab.g> linkedHashSet = h_c.g;
            if (linkedHashSet != null && !linkedHashSet.isEmpty()) {
                Iterator<cn.jiguang.ab.g> it = this.b.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (h_c.g.contains(next)) {
                        cn.jiguang.w.f.c("TcpReporter", "use exist ipPort=" + next);
                        break;
                    }
                }
                if (next == null) {
                    try {
                        Iterator<cn.jiguang.ab.g> it2 = h_c.g.iterator();
                        if (it2.hasNext()) {
                            next = it2.next();
                            cn.jiguang.w.f.c("TcpReporter", "use next ipPort=" + next);
                        } else {
                            a(context, h_c, -1);
                            cn.jiguang.w.f.c("TcpReporter", "use next no has ipPort ");
                            return;
                        }
                    } catch (Throwable th) {
                        a(context, h_c, -1);
                        cn.jiguang.w.f.c("TcpReporter", "use next no has ipPort err:" + th.getMessage());
                        return;
                    }
                }
                h_c.f = next;
                h_c.g.remove(next);
                if (z) {
                    cn.jiguang.ah.b.a().b(h_c.e + 50000, 15000L, new h$b(context, h_c));
                }
                ConcurrentHashMap<Integer, h$c> concurrentHashMap = this.c.get(next);
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    this.c.put(next, concurrentHashMap);
                }
                h_c.h = false;
                concurrentHashMap.put(Integer.valueOf(h_c.e), h_c);
                a(context, next, h_c);
                return;
            }
            a(context, h_c, -1);
        } catch (Throwable th2) {
            cn.jiguang.w.f.i("TcpReporter", "tcp upload e:" + th2);
        }
    }

    private void a(Context context, h$c h_c, int i) {
        ConcurrentHashMap<Integer, h$c> concurrentHashMap;
        cn.jiguang.ab.g gVar = h_c.f;
        if (gVar != null && (concurrentHashMap = this.c.get(gVar)) != null) {
            concurrentHashMap.remove(Integer.valueOf(h_c.e));
        }
        cn.jiguang.ah.b.a().b(h_c.e + 50000);
        h$b h_b = new h$b(context, 3, h_c);
        h$b.a(h_b, i);
        cn.jiguang.z.b.c(h_b);
    }

    private void a(Context context, ByteBuffer byteBuffer, cn.jiguang.ab.g gVar) {
        cn.jiguang.al.c cVarA;
        String string;
        int length;
        if (byteBuffer != null) {
            try {
                if (byteBuffer.array() != null) {
                    cn.jiguang.w.f.c("TcpReporter", "Received bytes - len:" + byteBuffer.array().length + ", ipPort: " + gVar);
                    if (byteBuffer.array().length == 19) {
                        byte b = byteBuffer.get(2);
                        if (b != 2 && b != 0) {
                            cn.jiguang.w.f.i("TcpReporter", "wrong version " + ((int) b));
                            b(context, gVar, 2);
                            a(context, gVar, -1);
                            cVarA = cn.jiguang.al.c.a();
                            string = gVar.toString();
                            length = byteBuffer.array().length;
                        }
                        short s = byteBuffer.getShort(15);
                        short s2 = byteBuffer.getShort(17);
                        cn.jiguang.w.f.c("TcpReporter", "onResult seqId=" + ((int) s) + " code=" + ((int) s2));
                        cn.jiguang.ah.b.a().b(50000 + s);
                        h$c h_cA = a(gVar, s);
                        if (h_cA != null) {
                            if (s2 == 0) {
                                cn.jiguang.al.c.a().c(gVar.toString(), h_cA.d.toString(), byteBuffer.array().length);
                                h$b h_b = new h$b(context, 3, h_cA);
                                h$b.a(h_b, s2);
                                cn.jiguang.z.b.c(h_b);
                                return;
                            }
                            if (s2 == 401) {
                                a(context, gVar, s2);
                                return;
                            } else {
                                a(context, h_cA);
                                return;
                            }
                        }
                        return;
                    }
                    b(context, gVar, 1);
                    a(context, gVar, -1);
                    cVarA = cn.jiguang.al.c.a();
                    string = gVar.toString();
                    length = byteBuffer.array().length;
                    cVarA.c(string, "unknown_receive", length);
                    return;
                }
            } catch (Throwable th) {
                cn.jiguang.w.f.i("TcpReporter", "tcp reporter onReceive err:" + th);
                return;
            }
        }
        cn.jiguang.w.f.i("TcpReporter", "onReceive buffer is null");
    }

    public static /* synthetic */ void a(h hVar, Context context, cn.jiguang.ab.g gVar) {
        hVar.a(context, gVar);
    }

    public static /* synthetic */ void a(h hVar, Context context, cn.jiguang.ab.g gVar, int i) {
        hVar.a(context, gVar, i);
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        try {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        cn.jiguang.ab.g gVarA = cn.jiguang.ab.g.a(jSONArrayOptJSONArray.getString(i));
                        if (gVarA != null && gVarA.a()) {
                            linkedHashSet.add(gVarA);
                        }
                    }
                }
                map.put(next, linkedHashSet);
            }
            if (map.isEmpty()) {
                return;
            }
            this.f = map;
        } catch (JSONException unused) {
        }
    }

    private boolean a(Context context, Set<String> set) {
        if (cn.jiguang.ab.c.g(context)) {
            return (set != null && set.contains("sdk_jid") && set.size() == 1) ? false : true;
        }
        return false;
    }

    private static byte[] a(Context context, long j, byte[] bArr) {
        String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.P());
        if (TextUtils.isEmpty(str)) {
            str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.Q());
        }
        byte[] bArrC = v.c(j + v.f(str) + v.c(bArr));
        if (bArrC == null) {
            return new byte[16];
        }
        if (bArrC.length == 16) {
            return bArrC;
        }
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArrC.length, 16));
        return bArr2;
    }

    private static byte[] a(Context context, cn.jiguang.y.g$a g_a, int i, Set<String> set) {
        byte[] bArrB = g_a.b();
        if (bArrB == null || bArrB.length == 0 || bArrB.length > 30683) {
            return null;
        }
        cn.jiguang.ai.b bVar = new cn.jiguang.ai.b(bArrB.length + 37);
        bVar.b(0);
        bVar.a(2);
        bVar.a(b.a().b());
        long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.M())).longValue();
        bVar.b(jLongValue);
        bVar.a(a(context, jLongValue, bArrB));
        bVar.a(0L);
        bVar.b(i);
        int iD = g_a.d().d();
        byte[] bArrA = g_a.d().a();
        bVar.a(g_a.c());
        bVar.a(0);
        bVar.a(iD);
        bVar.b(bArrA);
        bVar.a(bArrB);
        bVar.b(bVar.a(), 0);
        return bVar.b();
    }
}
