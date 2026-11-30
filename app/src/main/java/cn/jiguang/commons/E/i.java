package cn.jiguang.commons.E;

import cn.jiguang.commons.L.u;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i extends cn.jiguang.commons.p000a.c {
    private HashMap a = new HashMap();
    private HashMap c = new HashMap();

    private String c() {
        if (this.c.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : this.c.keySet()) {
            if (!z) {
                sb.append("|");
            }
            int iF = f(str);
            int iIntValue = ((Integer) this.c.get(str)).intValue();
            sb.append(iF);
            sb.append("&");
            sb.append(iIntValue);
            z = false;
        }
        return sb.toString();
    }

    private void d() {
        HashMap map = this.a;
        if (map != null) {
            map.clear();
        }
        HashMap map2 = this.c;
        if (map2 != null) {
            map2.clear();
        }
    }

    private void e() {
        List listC = n.a().c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, false);
        if (listC == null || listC.isEmpty() || listC.size() < 1) {
            f();
        } else {
            a(listC);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    private void f() {
        String str;
        String str2;
        HashMap map = this.a;
        if (map != null && map.size() > 0) {
            int i = cn.jiguang.commons.p004f.j.j().i();
            cn.jiguang.commons.w.a.a("JAppProbe", "using method, ap:" + i);
            boolean z = i == 1;
            if (!z) {
                str2 = "app probe by dy activity";
            } else if (u.l()) {
                str2 = "app probe by launch intent";
            } else {
                str = "can't probe by launch intent, no QUERY_ALL_PACKAGES permission";
            }
            cn.jiguang.commons.w.a.a("JAppProbe", str2);
            for (String str3 : this.a.keySet()) {
                String strG = g(str3);
                this.c.put(strG, Integer.valueOf(z ? cn.jiguang.commons.L.a.e(strG) : cn.jiguang.commons.L.a.d(str3)));
            }
            return;
        }
        str = "cf is empty";
        cn.jiguang.commons.w.a.a("JAppProbe", str);
    }

    private void g() {
        String str;
        if (this.c.isEmpty()) {
            str = "no probe data to report";
        } else {
            String strC = c();
            if (strC == null || strC.isEmpty()) {
                str = "report data empty, skip report";
            } else {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(JThirdPlatFormInterface.KEY_DATA, strC);
                    p.e().a(jSONObject, "app_probe");
                    cn.jiguang.commons.w.a.a("JAppProbe", "report probe data ok");
                    return;
                } catch (Throwable th) {
                    str = "pro err:" + th.getMessage();
                }
            }
        }
        cn.jiguang.commons.w.a.f("JAppProbe", str);
    }

    private void h(String str) {
        try {
            String[] strArrSplit = str.split("&");
            if (strArrSplit != null && strArrSplit.length > 1) {
                this.a.put(strArrSplit[1], Integer.valueOf(Integer.parseInt(strArrSplit[0])));
            }
            cn.jiguang.commons.w.a.a("JAppProbe", "parsed package index map");
        } catch (NumberFormatException e) {
            cn.jiguang.commons.w.a.f("JAppProbe", "parse package index err:" + e.getMessage());
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            d();
            String strK = cn.jiguang.commons.p004f.j.j().k();
            if (strK != null && !strK.isEmpty()) {
                for (String str : strK.split("&&")) {
                    h(str);
                }
                e();
                g();
                super.d("JAppProbe");
                return;
            }
            cn.jiguang.commons.w.a.f("JAppProbe", "probe list empty");
            d();
        } catch (Throwable th) {
            try {
                cn.jiguang.commons.w.a.f("JAppProbe", "probe err:" + th.getMessage());
            } finally {
                d();
            }
        }
    }

    public static i h() {
        return i$a.a();
    }

    private String g(String str) {
        try {
            return str.split("\\|")[0];
        } catch (Throwable unused) {
            return str;
        }
    }

    private void a(List list) {
        Map mapE = cn.jiguang.commons.L.c.e(list);
        cn.jiguang.commons.w.a.a("JAppProbe", "detected installed app map");
        Iterator it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map$Entry) it.next()).getKey();
            this.c.put(str, Integer.valueOf(((cn.jiguang.commons.p001c.e) mapE.get(str)) != null ? 1 : 0));
        }
        cn.jiguang.commons.w.a.a("JAppProbe", "detected package install status map");
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JAppProbe";
    }

    private int f(String str) {
        HashMap map = this.a;
        if (map != null && !map.isEmpty()) {
            for (Map$Entry map$Entry : this.a.entrySet()) {
                if (((String) map$Entry.getKey()).contains(str)) {
                    return ((Integer) map$Entry.getValue()).intValue();
                }
            }
        }
        return -1;
    }
}
