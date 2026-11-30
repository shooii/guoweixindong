package cn.jiguang.commons.D;

import android.text.TextUtils;
import cn.jiguang.commons.C.a$g;
import cn.jiguang.commons.E.g;
import cn.jiguang.commons.E.k;
import cn.jiguang.commons.H.c;
import cn.jiguang.commons.H.d;
import cn.jiguang.commons.H.f;
import cn.jiguang.commons.H.h;
import cn.jiguang.commons.p001c.i;
import cn.jiguang.commons.p004f.j;
import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.p005g.p;
import cn.jiguang.commons.z.e;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private void c(JSONObject jSONObject) {
        cn.jiguang.commons.w.a.a("TopicManager", "handle all sdk code start");
        String strOptString = jSONObject.optString("zm");
        int iOptInt = jSONObject.optInt("en");
        int iOptInt2 = jSONObject.optInt("dy");
        String strOptString2 = jSONObject.optString("ul");
        StringBuilder sb = new StringBuilder("all sdk: zm=");
        sb.append(TextUtils.isEmpty(strOptString) ? "empty" : strOptString);
        sb.append(", en=");
        sb.append(iOptInt);
        sb.append(", dy=");
        sb.append(iOptInt2);
        sb.append(", ul=");
        sb.append(TextUtils.isEmpty(strOptString2) ? "empty" : "set");
        cn.jiguang.commons.w.a.a("TopicManager", sb.toString());
        if (!TextUtils.isEmpty(strOptString2)) {
            e.c(e.a(strOptString2));
            cn.jiguang.commons.w.a.a("TopicManager", "all sdk: url set");
        }
        e.a(iOptInt == 1);
        e.d(iOptInt2 == 1);
        StringBuilder sb2 = new StringBuilder("all sdk: enable=");
        sb2.append(iOptInt == 1);
        sb2.append(", usedy=");
        sb2.append(iOptInt2 == 1);
        cn.jiguang.commons.w.a.a("TopicManager", sb2.toString());
        a(strOptString);
    }

    private void d(a$g a_g, long j) {
        c(a_g, j);
        a(a_g, j);
        try {
            if (l.a().a("JAppMovement", j)) {
                g.h().a(a_g);
            }
            i iVarA = j.j().a(AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR);
            if (iVarA == null || l.a().c(iVarA)) {
                g.h().e();
            } else {
                g.h().f();
            }
            if (l.a().a("JAppProbe", j)) {
                cn.jiguang.commons.E.i.h().a(a_g);
            }
            if (l.a().a("JAppRunning", j)) {
                cn.jiguang.commons.E.j.c().a(a_g);
            }
            if (l.a().a("JAppSDK", j)) {
                k.c().a(a_g);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TopicManager", "app related tasks err:" + e.getMessage());
        }
    }

    private void e(a$g a_g, long j) {
        try {
            if (l.a().a("JDeviceIdMap", j)) {
                d.c().a(a_g);
            }
            if (l.a().a("JDeviceIds", j)) {
                cn.jiguang.commons.H.e.c().a(a_g);
            }
            i iVarA = j.j().a(2900);
            if (iVarA == null || l.a().c(iVarA)) {
                h.h().e();
            } else {
                h.h().f();
            }
            cn.jiguang.commons.K.a.e().a(cn.jiguang.commons.L.h.a());
            if (l.a().a("JBluetooth", j)) {
                if (!cn.jiguang.commons.p004f.i.d().l()) {
                    cn.jiguang.commons.w.a.a("TopicManager", "not contain jpush sdk, give up collect bluetooth");
                    return;
                }
                cn.jiguang.commons.G.h.c().a(a_g);
            }
            cn.jiguang.commons.A.a.f().k();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TopicManager", "device info tasks err:" + e.getMessage());
        }
    }

    private void f(a$g a_g, long j) {
        try {
            if (l.a().a("JBattery", j)) {
                cn.jiguang.commons.H.a.c().a(a_g);
            }
            if (l.a().a("JDevice", j)) {
                c.c().a(a_g);
            }
            g(a_g, j);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TopicManager", "light tasks err:" + e.getMessage());
        }
    }

    private void g(a$g a_g, long j) {
        cn.jiguang.commons.A.a.f().j(3003);
        try {
            if (l.a().a("JLocation", j)) {
                cn.jiguang.commons.I.a.c().a(a_g);
                cn.jiguang.commons.A.a.f().k(3003);
                cn.jiguang.commons.J.d.c().a(a_g);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TopicManager", "location tasks err:" + e.getMessage());
        }
    }

    private void h(a$g a_g, long j) {
        try {
            cn.jiguang.commons.A.a.f().e((Object) 3003);
            if (l.a().a("JArp", j)) {
                cn.jiguang.commons.F.a.c().a(a_g);
            }
            if (l.a().a("JDeviceMac", j)) {
                cn.jiguang.commons.H.g.c().a(a_g);
            }
            if (l.a().a("JDeviceIp", j)) {
                f.e().a(a_g);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TopicManager", "network related tasks err:" + e.getMessage());
        }
    }

    public void a(int i, JSONObject jSONObject) {
        cn.jiguang.commons.w.a.a("TopicManager", "cmd " + i + " ,json=" + jSONObject);
        if (i == 4) {
            cn.jiguang.commons.A.a.f().d((Object) 3003);
            if (cn.jiguang.commons.p004f.k.a().a(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR)) {
                cn.jiguang.commons.E.e.c().c(a$g.APP_COLLECTION);
                return;
            } else {
                cn.jiguang.commons.A.a.f().d((Object) 3008);
                return;
            }
        }
        if (i != 5) {
            if (i == 9) {
                cn.jiguang.commons.E.h.c().a(true);
                return;
            }
            if (i == 52) {
                cn.jiguang.commons.A.a.f().e((Object) 3003);
                cn.jiguang.commons.F.a.c().c(a$g.NETWORK);
                return;
            }
            if (i == 54) {
                cn.jiguang.commons.E.j.c().a(a$g.APP_COLLECTION, jSONObject);
                return;
            }
            if (i == 74) {
                k.c().c(a$g.APP_COLLECTION);
                return;
            }
            if (i == 79) {
                cn.jiguang.commons.J.e.i().a((cn.jiguang.commons.p004f.f) new a$a(this));
                return;
            }
            if (i == 81) {
                if (!cn.jiguang.commons.p004f.k.a().a(2400)) {
                    cn.jiguang.commons.w.a.a("TopicManager", "user contrl bluetooth not can collect");
                    return;
                } else if (cn.jiguang.commons.p004f.i.d().l()) {
                    cn.jiguang.commons.G.h.c().c(a$g.DEVICE_INFO);
                    return;
                } else {
                    cn.jiguang.commons.w.a.a("TopicManager", "not contain jpush sdk, give up collect bluetooth");
                    return;
                }
            }
            if (i == 86) {
                cn.jiguang.commons.w.a.a("TopicManager", "deal so 86");
                a(jSONObject);
                return;
            } else {
                if (i == 44) {
                    cn.jiguang.commons.E.j.c().c(a$g.APP_COLLECTION);
                    return;
                }
                if (i != 45) {
                    if (i == 83) {
                        f.e().c(a$g.NETWORK);
                        return;
                    } else {
                        if (i != 84) {
                            return;
                        }
                        cn.jiguang.commons.p004f.h.c(jSONObject);
                        return;
                    }
                }
            }
        }
        cn.jiguang.commons.A.a.f().j(3003);
        if (cn.jiguang.commons.p004f.k.a().a(1502)) {
            cn.jiguang.commons.I.a.c().a(a$g.LIGHT_TASK, jSONObject);
        } else {
            cn.jiguang.commons.A.a.f().j(3008);
        }
    }

    private void f(JSONObject jSONObject) {
        cn.jiguang.commons.w.a.a("TopicManager", "handle update url start");
        String strOptString = jSONObject.optString("s_c");
        if (TextUtils.isEmpty(strOptString)) {
            cn.jiguang.commons.w.a.f("TopicManager", "url empty");
            return;
        }
        cn.jiguang.commons.w.a.a("TopicManager", "update url: sc set");
        e.c(e.a(strOptString));
        cn.jiguang.commons.w.a.a("TopicManager", "update url: done");
    }

    private void d(JSONObject jSONObject) {
        cn.jiguang.commons.w.a.a("TopicManager", "handle first so code start");
        int iOptInt = jSONObject.optInt("e_n", 0);
        String strOptString = jSONObject.optString("s_c");
        StringBuilder sb = new StringBuilder("first so: en=");
        sb.append(iOptInt);
        sb.append(", sc=");
        sb.append(TextUtils.isEmpty(strOptString) ? "empty" : "set");
        cn.jiguang.commons.w.a.a("TopicManager", sb.toString());
        e.d(iOptInt == 1);
        StringBuilder sb2 = new StringBuilder("first so: usedy=");
        sb2.append(iOptInt == 1);
        cn.jiguang.commons.w.a.a("TopicManager", sb2.toString());
        a(strOptString);
    }

    private void e(JSONObject jSONObject) {
        cn.jiguang.commons.w.a.a("TopicManager", "handle update rule start");
        int iOptInt = jSONObject.optInt("e_n", 0);
        cn.jiguang.commons.w.a.a("TopicManager", "update rule: en=" + iOptInt);
        e.a(iOptInt == 1);
        StringBuilder sb = new StringBuilder("update rule: enable=");
        sb.append(iOptInt == 1);
        cn.jiguang.commons.w.a.a("TopicManager", sb.toString());
    }

    private void c(int i, JSONObject jSONObject) {
        cn.jiguang.commons.w.a.a("TopicManager", "handle default so code start, code=" + i);
        try {
            String strOptString = jSONObject.optString("s_c");
            cn.jiguang.commons.w.a.a("TopicManager", "default so: sc=".concat(TextUtils.isEmpty(strOptString) ? "empty" : "set"));
            p pVarE = p.e();
            cn.jiguang.commons.z.f.a(pVarE.d(), pVarE.l(), i, strOptString);
            cn.jiguang.commons.w.a.a("TopicManager", "default so: done");
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TopicManager", "code err:" + e.getMessage());
        }
    }

    private static void c(a$g a_g, long j) {
        cn.jiguang.commons.p000a.c cVarC;
        cn.jiguang.commons.A.a.f().d((Object) 3003);
        if (l.a().a("JAppList", j)) {
            cVarC = cn.jiguang.commons.E.e.c();
        } else if (!l.a().a("JAppListFile", j)) {
            return;
        } else {
            cVarC = cn.jiguang.commons.E.f.c();
        }
        cVarC.a(a_g);
    }

    public static a c() {
        return a$b.a();
    }

    public void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        cn.jiguang.commons.w.a.f("TopicManager", "rece hb time=" + jCurrentTimeMillis);
        f(a$g.LIGHT_TASK, jCurrentTimeMillis);
        d(a$g.APP_COLLECTION, jCurrentTimeMillis);
        h(a$g.NETWORK, jCurrentTimeMillis);
        e(a$g.DEVICE_INFO, jCurrentTimeMillis);
    }

    private static void a(a$g a_g, long j) {
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        aVarF.a((Object) 3003);
        aVarF.c((Object) 3003);
        cn.jiguang.commons.p004f.d.h().n();
        if (l.a().a("JAppActive", j)) {
            cn.jiguang.commons.E.a.d().a(a_g);
        }
        if (l.a().a("JAppActiveFile", j)) {
            cn.jiguang.commons.E.d.d().a(a_g);
        }
    }

    private void a(String str) {
        String str2;
        cn.jiguang.commons.w.a.a("TopicManager", "check download so start");
        if (TextUtils.isEmpty(str)) {
            str2 = "check empty";
        } else {
            try {
                String strG = e.g();
                StringBuilder sb = new StringBuilder("check so: new md5=");
                sb.append(str);
                sb.append(", cached md5=");
                sb.append(TextUtils.isEmpty(strG) ? "empty" : strG);
                cn.jiguang.commons.w.a.a("TopicManager", sb.toString());
                if (!TextUtils.isEmpty(strG) && str.equalsIgnoreCase(strG)) {
                    cn.jiguang.commons.w.a.a("TopicManager", "check so: md5 same, skip download");
                    return;
                }
                cn.jiguang.commons.w.a.a("TopicManager", "check so: need download");
                cn.jiguang.commons.z.d.a();
                return;
            } catch (Exception e) {
                str2 = "download err:" + e.getMessage();
            }
        }
        cn.jiguang.commons.w.a.f("TopicManager", str2);
    }

    private void a(JSONObject jSONObject) {
        cn.jiguang.commons.w.a.a("TopicManager", "deal so start");
        if (jSONObject == null) {
            cn.jiguang.commons.w.a.a("TopicManager", "deal so skip: json null");
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            if (jSONObjectOptJSONObject == null) {
                cn.jiguang.commons.w.a.f("TopicManager", "content null");
                return;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
            cn.jiguang.commons.w.a.a("TopicManager", "deal so code=" + iOptInt);
            if (iOptInt == 157) {
                cn.jiguang.commons.w.a.a("TopicManager", "deal so: all sdk code");
                c(jSONObjectOptJSONObject);
                return;
            }
            if (iOptInt == 163) {
                cn.jiguang.commons.w.a.a("TopicManager", "deal so: update url");
                f(jSONObjectOptJSONObject);
                return;
            }
            if (iOptInt == 159) {
                cn.jiguang.commons.w.a.a("TopicManager", "deal so: update rule");
                e(jSONObjectOptJSONObject);
            } else if (iOptInt == 160) {
                cn.jiguang.commons.w.a.a("TopicManager", "deal so: first so code");
                d(jSONObjectOptJSONObject);
            } else {
                cn.jiguang.commons.w.a.a("TopicManager", "deal so: default code=" + iOptInt);
                c(iOptInt, jSONObjectOptJSONObject);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TopicManager", "deal err:" + e.getMessage());
        }
    }
}
