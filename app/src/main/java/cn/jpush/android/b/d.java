package cn.jpush.android.b;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.n.e;
import cn.jpush.android.n.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private c a;
    private f b;

    private d() {
        f();
    }

    private void f() {
        Context contextA = p.a();
        e.a().a(contextA);
        this.a = new a(contextA);
        this.b = new f(contextA);
    }

    public void a(JSONObject jSONObject) {
        String str;
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            if (jSONObject2 == null || jSONObject2.length() <= 0) {
                return;
            }
            String strOptString = jSONObject2.optString("op");
            String strOptString2 = jSONObject2.optString("geofenceid");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                str = "json error: required key not found";
            } else {
                int iHashCode = strOptString.hashCode();
                if (iHashCode != 96417) {
                    if (iHashCode != 99339) {
                        if (iHashCode == 116009 && strOptString.equals("upd")) {
                            e.a().a(strOptString2, jSONObject2, true);
                            return;
                        }
                    } else if (strOptString.equals("del")) {
                        e.a().a(strOptString2);
                        return;
                    }
                } else if (strOptString.equals("add")) {
                    e.a().b(b.a(jSONObject2));
                    return;
                }
                str = "operation " + strOptString + " not supported";
            }
            Logger.w("GeofenceManager", str);
        } catch (Throwable th) {
            Logger.w("GeofenceManager", "json error:" + th);
        }
    }

    public void b() {
        this.a.b();
    }

    public void c() {
        this.a.a();
    }

    public void d() {
        this.b.a();
    }

    public void e() {
        this.b.b();
    }

    public /* synthetic */ d(d$1 d_1) {
        this();
    }

    public void a(int i) {
        e.a().a(i);
    }

    public void a(long j) {
        this.a.a(j);
    }

    public void a(long j, int i, cn.jpush.android.n.d dVar) {
        this.b.a(j, i, dVar);
    }

    public void a(b bVar) {
        Logger.dd("GeofenceManager", "recv geofence...");
        e.a().b(bVar);
    }

    public void a(cn.jpush.android.n.b bVar) {
        this.b.a(bVar);
    }

    public void a(String str) {
        e.a().a(str);
    }

    public static d a() {
        return d$a.a();
    }
}
