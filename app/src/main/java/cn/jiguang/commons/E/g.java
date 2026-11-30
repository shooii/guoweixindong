package cn.jiguang.commons.E;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.L.n;
import cn.jiguang.commons.L.t;
import cn.jiguang.commons.L.w;
import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g extends cn.jiguang.commons.p000a.c {
    public static final String c = n.c(new byte[]{81, 78, 125, 122, 121, 120, 84, 14, 112, 102, 98, 116, 94, 84, Command.COMMAND_LE_AUDIO_BIS_STATUS, 105, 117, 101, 89, 79, 119, Command.COMMAND_IN_EAR_DETECT, 70, 80, 115, 107, 88, 79, 83, 78, 113, 100, 93, 77, 82});
    public static final String d = n.c(new byte[]{120, 102, 114, 99, 95, 73, 125, Command.COMMAND_IN_EAR_DETECT, 127, 127, 68, 69, 119, 124, Command.COMMAND_LE_AUDIO_BIS_SELECT, 112, 83, 84, 112, 103, 120, Command.COMMAND_GESTURE_DISABLED, 96, 97, 90, 67, 87, 86, 117, 127, 75, 77, 91, 94, 102, 101, 93});
    private final AtomicReference a = new AtomicReference();

    private void a(List list, List list2, List list3, List list4, Map map, Map map2, Map map3, Map map4) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
            if (!map2.containsKey(eVar.c)) {
                map.put(eVar.c, eVar);
                map3.put(eVar.c, 0);
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            cn.jiguang.commons.p001c.e eVar2 = (cn.jiguang.commons.p001c.e) it2.next();
            if (!map.containsKey(eVar2.c)) {
                map2.put(eVar2.c, eVar2);
                map4.put(eVar2.c, 0);
            }
        }
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            cn.jiguang.commons.p001c.e eVar3 = (cn.jiguang.commons.p001c.e) it3.next();
            String str = eVar3.c;
            if (!map.containsKey(str) && !map2.containsKey(str)) {
                map.put(str, eVar3);
                map3.put(str, 1);
            }
        }
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            cn.jiguang.commons.p001c.e eVar4 = (cn.jiguang.commons.p001c.e) it4.next();
            String str2 = eVar4.c;
            if (!map.containsKey(str2) && !map2.containsKey(str2)) {
                map2.put(str2, eVar4);
                map4.put(str2, 1);
            }
        }
        cn.jiguang.commons.w.a.a("JAppMovement", "final merged events - adds:" + map.size() + ", removes:" + map2.size());
    }

    private void c(String str, cn.jiguang.commons.p001c.e eVar, int i) {
        try {
            cn.jiguang.commons.w.a.a("JAppMovement", "reporting app change:" + str + ", app:" + eVar.a);
            p.e().a(a(str, eVar, i), "app_add_rmv");
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JAppMovement", "report app change err:" + e.getMessage());
        }
    }

    private BroadcastReceiver d() {
        return new g$a(this);
    }

    private cn.jiguang.commons.p001c.e f(String str) {
        try {
            List<cn.jiguang.commons.p001c.e> listA = cn.jiguang.commons.L.c.a();
            if (listA == null || listA.isEmpty()) {
                return null;
            }
            for (cn.jiguang.commons.p001c.e eVar : listA) {
                if (str.equals(eVar.c)) {
                    cn.jiguang.commons.w.a.a("JAppMovement", "found app info in backup:" + str);
                    return eVar;
                }
            }
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JAppMovement", "search backup err:" + e.getMessage());
            return null;
        }
    }

    private List g() {
        try {
            return cn.jiguang.commons.p005g.n.a().c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, false);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JAppMovement", "get current app list err:" + e.getMessage());
            return null;
        }
    }

    private cn.jiguang.commons.p001c.e h(String str) {
        cn.jiguang.commons.p001c.e eVarC;
        try {
            List listG = g();
            if (listG != null && !listG.isEmpty()) {
                Iterator it = listG.iterator();
                do {
                    if (!it.hasNext()) {
                        eVarC = null;
                        break;
                    }
                    eVarC = (cn.jiguang.commons.p001c.e) it.next();
                } while (!str.equals(eVarC.c));
            } else {
                eVarC = null;
                break;
            }
            if (eVarC == null) {
                eVarC = f(str);
            }
            if (eVarC == null) {
                eVarC = cn.jiguang.commons.L.c.c(str);
                cn.jiguang.commons.w.a.a("JAppMovement", "created basic app info for removed package:" + str);
            }
            if (!t.c(eVarC.f)) {
                return eVarC;
            }
            cn.jiguang.commons.w.a.a("JAppMovement", "ignoring system package removal:" + str);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private void i() {
        try {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            String str = cn.jiguang.commons.p000a.d$a.f;
            List listI = i(str);
            String str2 = cn.jiguang.commons.p000a.d$a.g;
            List listI2 = i(str2);
            cn.jiguang.commons.w.a.a("JAppMovement", "broadcast events - adds:" + listI.size() + ", removes:" + listI2.size());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            a(arrayList, arrayList2);
            cn.jiguang.commons.w.a.a("JAppMovement", "comparison events - adds:" + arrayList.size() + ", removes:" + arrayList2.size());
            if (listI.isEmpty() && listI2.isEmpty() && arrayList.isEmpty() && arrayList2.isEmpty()) {
                cn.jiguang.commons.w.a.a("JAppMovement", "no app changes detected, skipping");
                return;
            }
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            a(listI, listI2, arrayList, arrayList2, map, map2, map3, map4);
            cn.jiguang.commons.w.a.a("JAppMovement", "processed app changes:" + map.size() + " adds," + map2.size() + " removes");
            a(map, map2, map3, map4);
            cn.jiguang.commons.w.a.a("JAppMovement", "reported all app changes ok");
            m.d(str);
            m.d(str2);
            super.d("JAppMovement");
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JAppMovement", "movement err:" + e.getMessage());
        }
    }

    public void e() {
        cn.jiguang.commons.w.a.a("JAppMovement", "app monitoring disabled");
        k();
    }

    public void j() {
        String str;
        if (((BroadcastReceiver) this.a.get()) != null) {
            cn.jiguang.commons.w.a.a("JAppMovement", "app receiver already registered");
            return;
        }
        BroadcastReceiver broadcastReceiverD = d();
        try {
            if (gx3.a(this.a, (Object) null, broadcastReceiverD)) {
                w.a(cn.jiguang.commons.L.h.a(), broadcastReceiverD, c(), false);
                str = "app receiver registered ok";
            } else {
                str = "another thread handling registration";
            }
            cn.jiguang.commons.w.a.a("JAppMovement", str);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JAppMovement", "register receiver err:" + e.getMessage());
            this.a.set(null);
            try {
                a(broadcastReceiverD);
            } catch (Exception unused) {
            }
        }
    }

    public void k() {
        String str;
        try {
            BroadcastReceiver broadcastReceiver = (BroadcastReceiver) this.a.getAndSet(null);
            if (broadcastReceiver == null) {
                str = "app receiver not registered";
            } else {
                a(broadcastReceiver);
                str = "app receiver unregistered ok";
            }
            cn.jiguang.commons.w.a.a("JAppMovement", str);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JAppMovement", "unregister receiver err:" + e.getMessage());
        }
    }

    private cn.jiguang.commons.p001c.e g(String str) {
        try {
            PackageInfo packageInfoA = t.a(str, false);
            if (packageInfoA == null || t.c(packageInfoA)) {
                return null;
            }
            return cn.jiguang.commons.L.c.a(packageInfoA, false);
        } catch (Exception unused) {
            return null;
        }
    }

    private IntentFilter c() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(c);
        intentFilter.addAction(d);
        intentFilter.addDataScheme("package");
        return intentFilter;
    }

    public void f() {
        cn.jiguang.commons.w.a.a("JAppMovement", "app monitoring enabled");
        j();
    }

    public static g h() {
        return g$b.a();
    }

    private String a(Intent intent) {
        if (intent.getData() != null) {
            return intent.getData().getSchemeSpecificPart();
        }
        return null;
    }

    private JSONObject a(String str, cn.jiguang.commons.p001c.e eVar, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", str);
            jSONObject.put("app_name", eVar.a);
            jSONObject.put("appid", eVar.c);
            jSONObject.put("source", i);
            jSONObject.put("update_time", eVar.l);
            jSONObject.put("install_time", eVar.k);
            jSONObject.put("install_type", eVar.f);
            return jSONObject;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JAppMovement", "create package event data err:" + e.getMessage());
            return new JSONObject();
        }
    }

    private void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            cn.jiguang.commons.L.h.a().unregisterReceiver(broadcastReceiver);
        }
    }

    private void a(Intent intent, String str) {
        try {
            cn.jiguang.commons.p001c.i iVarA = cn.jiguang.commons.p004f.j.j().a(AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR);
            if (iVarA != null && !l.a().c(iVarA)) {
                String strA = a(intent);
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                boolean zEquals = c.equals(str);
                if (!zEquals && !d.equals(str)) {
                    cn.jiguang.commons.w.a.f("JAppMovement", "unknown action:" + str);
                    return;
                }
                a(strA, zEquals);
                return;
            }
            cn.jiguang.commons.w.a.a("JAppMovement", "data collection disabled for app events");
            e();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JAppMovement", "process package event err:" + e.getMessage());
        }
    }

    public static /* synthetic */ void a(g gVar, Intent intent, String str) {
        gVar.a(intent, str);
    }

    private void a(cn.jiguang.commons.p001c.e eVar, boolean z) {
        try {
            String str = z ? cn.jiguang.commons.p000a.d$a.f : cn.jiguang.commons.p000a.d$a.g;
            List listI = i(str);
            listI.add(eVar);
            m.c(str, cn.jiguang.commons.L.c.a(listI));
            StringBuilder sb = new StringBuilder("saved ");
            sb.append(z ? "add" : "remove");
            sb.append(" to cache:");
            sb.append(eVar.c);
            cn.jiguang.commons.w.a.a("JAppMovement", sb.toString());
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JAppMovement", "save to cache err:" + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:8:0x000f, B:10:0x001c, B:14:0x0027, B:13:0x0023), top: B:21:0x000f }] */
    private void a(String str, boolean z) {
        cn.jiguang.commons.p001c.e eVarG;
        String str2 = z ? "addition" : "removal";
        if (z) {
            try {
                if (l.a().a(1105, false)) {
                    eVarG = g(str);
                } else {
                    eVarG = h(str);
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("handle package ");
                sb.append(z ? "addition" : "removal");
                sb.append(" err:");
                sb.append(e.getMessage());
                cn.jiguang.commons.w.a.c("JAppMovement", sb.toString());
                return;
            }
        } else {
            eVarG = h(str);
        }
        cn.jiguang.commons.w.a.a("JAppMovement", "caching app " + str2 + ":" + eVarG.c);
        a(eVarG, z);
    }

    private void a(List list, List list2) {
        List<cn.jiguang.commons.p001c.e> listA = cn.jiguang.commons.L.c.a();
        List<cn.jiguang.commons.p001c.e> listG = g();
        StringBuilder sb = new StringBuilder("backup app list size:");
        sb.append(listA == null ? 0 : listA.size());
        cn.jiguang.commons.w.a.a("JAppMovement", sb.toString());
        StringBuilder sb2 = new StringBuilder("current app list size:");
        sb2.append(listG != null ? listG.size() : 0);
        cn.jiguang.commons.w.a.a("JAppMovement", sb2.toString());
        if (listA == null || listG == null || listA.isEmpty() || listG.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            hashSet.add(((cn.jiguang.commons.p001c.e) it.next()).c);
        }
        Iterator it2 = listG.iterator();
        while (it2.hasNext()) {
            hashSet2.add(((cn.jiguang.commons.p001c.e) it2.next()).c);
        }
        for (cn.jiguang.commons.p001c.e eVar : listG) {
            if (!hashSet.contains(eVar.c)) {
                list.add(eVar);
            }
        }
        for (cn.jiguang.commons.p001c.e eVar2 : listA) {
            if (!hashSet2.contains(eVar2.c)) {
                list2.add(eVar2);
            }
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JAppMovement";
    }

    private void a(Map map, Map map2, Map map3, Map map4) {
        for (cn.jiguang.commons.p001c.e eVar : map.values()) {
            if (eVar != null && !t.c(eVar.f)) {
                c("add", eVar, ((Integer) map3.get(eVar.c)).intValue());
            }
        }
        for (cn.jiguang.commons.p001c.e eVar2 : map2.values()) {
            if (eVar2 != null && !t.c(eVar2.f)) {
                c("rmv", eVar2, ((Integer) map4.get(eVar2.c)).intValue());
            }
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            cn.jiguang.commons.w.a.a("JAppMovement", "start app change detection");
            i();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JAppMovement", "doBusiness movement err:" + e.getMessage());
        }
    }

    private List i(String str) {
        try {
            String strJ = m.j(str);
            return TextUtils.isEmpty(strJ) ? new ArrayList() : cn.jiguang.commons.L.c.f(strJ);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JAppMovement", "read cache file err:" + e.getMessage());
            return new ArrayList();
        }
    }
}
