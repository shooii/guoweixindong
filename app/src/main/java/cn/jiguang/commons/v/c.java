package cn.jiguang.commons.v;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.commons.I.d;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.L.q;
import cn.jiguang.commons.L.t;
import cn.jiguang.commons.p001c.e;
import cn.jiguang.commons.p001c.j;
import cn.jiguang.commons.p001c.k;
import cn.jiguang.commons.p004f.g;
import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import cn.jiguang.commons.p006h.i;
import cn.jiguang.commons.z.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.services.core.AMapException;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c implements a {
    private static AtomicBoolean c = new AtomicBoolean(false);
    private static JSONObject d;
    private List a;

    public c() {
        int size = g.a(1).size();
        int size2 = g.a(2).size();
        int size3 = g.a(3).size();
        int size4 = g.a(4).size();
        cn.jiguang.commons.w.a.a("ICommonImpl", "icommonimpl total data items=" + g.c() + " (static=" + size + ", bulk=" + size2 + ", dynamic=" + size3 + ", realtime=" + size4 + ")");
    }

    private List c(Bundle bundle, Object[] objArr) {
        String str;
        try {
            List list = this.a;
            if (list == null || list.isEmpty()) {
                this.a = new ArrayList();
                List<e> listC = n.a().c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR);
                if (listC != null && !listC.isEmpty()) {
                    for (e eVar : listC) {
                        if (eVar != null && (str = eVar.c) != null) {
                            this.a.add(str);
                        }
                    }
                }
            }
            return this.a;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "get ap error:" + e.getMessage(), e);
            return null;
        }
    }

    private Object d(Bundle bundle) {
        try {
            String string = bundle.getString("ds");
            if (TextUtils.isEmpty(string)) {
                cn.jiguang.commons.w.a.f("ICommonImpl", "s cd params empty");
                return null;
            }
            JSONObject jSONObject = new JSONObject(string);
            p.e().a((Bundle) null, "s_c");
            cn.jiguang.commons.D.a.c().a(86, jSONObject);
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "s cd failed: " + e.getMessage(), e);
            return null;
        }
    }

    private Object e(Bundle bundle) {
        try {
            String string = bundle.getString("m");
            String string2 = bundle.getString("u");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return cn.jiguang.commons.z.e.a(string, string2, a(bundle.getString("h")), bundle.getByteArray("b"));
            }
            cn.jiguang.commons.w.a.f("ICommonImpl", "s https params invalid");
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "s https failed: " + e.getMessage(), e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    private JSONObject f(Bundle bundle, Object[] objArr) {
        boolean zBooleanValue;
        String strA;
        JSONObject jSONObject = d;
        if (jSONObject != null && jSONObject.length() > 0) {
            return d;
        }
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Boolean) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
                if (l.a().a(1000, zBooleanValue) || (strA = cn.jiguang.commons.H.c.c().a(zBooleanValue, false)) == null) {
                    return null;
                }
                d = new JSONObject(strA);
            } catch (Exception e) {
                cn.jiguang.commons.w.a.a("ICommonImpl", "getDeviceInfo error:" + e.getMessage(), e);
            }
        } else {
            zBooleanValue = false;
            if (l.a().a(1000, zBooleanValue)) {
                return null;
            }
            d = new JSONObject(strA);
        }
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    private Bundle g(Bundle bundle, Object[] objArr) {
        boolean zBooleanValue;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Boolean) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
            } catch (Exception e) {
                cn.jiguang.commons.w.a.a("ICommonImpl", "get loc error:" + e.getMessage(), e);
                return null;
            }
        } else {
            zBooleanValue = false;
        }
        j jVarH = zBooleanValue ? (j) n.a().a(j.class, 1502, zBooleanValue) : q.g().h();
        StringBuilder sb = new StringBuilder("get loc:isA=");
        sb.append(zBooleanValue);
        sb.append(",result=");
        sb.append(jVarH != null);
        cn.jiguang.commons.w.a.a("ICommonImpl", sb.toString());
        if (jVarH == null) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(DeepLinkPresetEvent.UMEventParamTime, jVarH.a);
        bundle2.putDouble("lat", jVarH.e);
        bundle2.putDouble("lot", jVarH.f);
        return bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    private PackageInfo h(Bundle bundle, Object[] objArr) {
        int iIntValue;
        if (objArr != null) {
            try {
                if (objArr.length != 0) {
                    boolean zBooleanValue = false;
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (TextUtils.isEmpty(str)) {
                            return null;
                        }
                        boolean zD = t.d(str);
                        if (!c.get() && !zD) {
                            return null;
                        }
                        if (objArr.length > 1) {
                            Object obj2 = objArr[1];
                            if (obj2 instanceof Integer) {
                                iIntValue = ((Integer) obj2).intValue();
                            } else {
                                iIntValue = 0;
                            }
                        } else {
                            iIntValue = 0;
                        }
                        if (objArr.length > 2) {
                            Object obj3 = objArr[2];
                            if (obj3 instanceof Boolean) {
                                zBooleanValue = ((Boolean) obj3).booleanValue();
                            }
                        }
                        if (!zD && !l.a().a(1105, zBooleanValue)) {
                            return null;
                        }
                        return t.a(str, zBooleanValue, iIntValue);
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.a("ICommonImpl", "get pkg info error:" + th.getMessage(), th);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    private List i(Bundle bundle, Object[] objArr) {
        boolean zBooleanValue;
        int iIntValue;
        String str;
        int i = 0;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Boolean) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
            } catch (Exception e) {
                cn.jiguang.commons.w.a.a("ICommonImpl", "get wf error:" + e.getMessage(), e);
                return null;
            }
        } else {
            zBooleanValue = false;
        }
        if (objArr == null || objArr.length <= 1) {
            iIntValue = 10;
        } else {
            Object obj2 = objArr[1];
            if (obj2 instanceof Integer) {
                iIntValue = ((Integer) obj2).intValue();
            } else {
                iIntValue = 10;
            }
        }
        ArrayList arrayList = new ArrayList();
        List<k> listC = d.c(zBooleanValue);
        if (listC != null && !listC.isEmpty()) {
            for (k kVar : listC) {
                if (kVar != null && (str = kVar.c) != null) {
                    if (i >= iIntValue) {
                        break;
                    }
                    if (!arrayList.contains(str)) {
                        i++;
                        arrayList.add(kVar.c);
                    }
                }
            }
        }
        return arrayList;
    }

    private Object j(Bundle bundle, Object[] objArr) {
        try {
            JSONObject jSONObjectA = cn.jiguang.commons.p003e.l.a(bundle);
            if (jSONObjectA == null) {
                return null;
            }
            cn.jiguang.commons.D.a.c().a(jSONObjectA.optInt("cmd"), jSONObjectA);
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "handle cmd error:" + e.getMessage(), e);
            return null;
        }
    }

    private Object k(Bundle bundle, Object... objArr) {
        try {
            Object obj = objArr[0];
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map.isEmpty()) {
                    return null;
                }
                cn.jiguang.commons.w.a.a("ICommonImpl", "rd: map " + map);
                return n.a().a(map);
            }
            if (obj instanceof Set) {
                Set set = (Set) obj;
                if (set.isEmpty()) {
                    return null;
                }
                cn.jiguang.commons.w.a.a("ICommonImpl", "rd: set " + set);
                return n.a().a(set);
            }
            if (obj instanceof Integer) {
                Integer num = (Integer) obj;
                if (objArr.length > 1) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof Boolean) {
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        cn.jiguang.commons.w.a.a("ICommonImpl", "rd: " + num + ", cmd:" + zBooleanValue);
                        return n.a().a(num.intValue(), zBooleanValue);
                    }
                }
                cn.jiguang.commons.w.a.a("ICommonImpl", "rd: " + num);
                return n.a().a(num.intValue());
            }
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "error during data retrieval:" + e.getMessage(), e);
        }
    }

    private Object l(Bundle bundle, Object... objArr) {
        cn.jiguang.commons.w.a.a("ICommonImpl", "handling cmd_on_login - starting heartbeat");
        try {
            c("login");
            f.g();
            return 0;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "error during login:" + e.getMessage(), e);
            return null;
        }
    }

    private Object m(Bundle bundle, Object... objArr) {
        cn.jiguang.commons.w.a.a("ICommonImpl", "handling cmd_on_register");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ac.a().c("rtime", jCurrentTimeMillis);
            cn.jiguang.commons.w.a.a("ICommonImpl", "registration time recorded:" + jCurrentTimeMillis);
            return 0;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "error during registration:" + e.getMessage(), e);
            return null;
        }
    }

    private Object n(Bundle bundle, Object[] objArr) {
        if (bundle == null) {
            cn.jiguang.commons.w.a.f("ICommonImpl", "so bundle is null");
            return null;
        }
        try {
            int i = bundle.getInt("sm", -1);
            if (i == 1) {
                return f(bundle);
            }
            if (i == 2) {
                return e(bundle);
            }
            if (i == 3) {
                return d(bundle);
            }
            if (i == 4) {
                return a();
            }
            cn.jiguang.commons.w.a.f("ICommonImpl", "unknown so method: " + i);
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "s handle error: " + e.getMessage(), e);
            return null;
        }
    }

    private Object o(Bundle bundle, Object... objArr) {
        cn.jiguang.commons.w.a.a("ICommonImpl", "handling cmd_sync_config");
        if (bundle != null) {
            try {
                a(bundle);
            } catch (Exception e) {
                cn.jiguang.commons.w.a.a("ICommonImpl", "error during config sync:" + e.getMessage(), e);
                return null;
            }
        }
        cn.jiguang.commons.p004f.k.a().d(bundle);
        return 0;
    }

    private Object p(Bundle bundle, Object[] objArr) {
        if (bundle == null) {
            return null;
        }
        bundle.size();
        return null;
    }

    @Override // cn.jiguang.commons.v.a
    public Object a(Context context, int i, String str, Bundle bundle, Object... objArr) {
        try {
            h.a(context);
            cn.jiguang.commons.w.a.a("ICommonImpl", "processing command:" + i + ", action:" + str);
            p.e().a(bundle);
            switch (i) {
                case 10:
                    return c(bundle);
                case 11:
                    return o(bundle, new Object[0]);
                case 12:
                    return m(bundle, new Object[0]);
                case 13:
                    return l(bundle, new Object[0]);
                case 14:
                case 18:
                case 19:
                case 20:
                case JSONToken.SET /* 21 */:
                case JSONToken.TREE_SET /* 22 */:
                case JSONToken.SEMI /* 24 */:
                case JSONToken.HEX /* 26 */:
                case 27:
                    if (!c.get()) {
                        cn.jiguang.commons.w.a.f("ICommonImpl", "sdk not initialized, cmd=" + i);
                        return null;
                    }
                    if (i == 14) {
                        return k(bundle, objArr);
                    }
                    if (i == 24) {
                        return e(bundle, objArr);
                    }
                    if (i == 26) {
                        return n(bundle, objArr);
                    }
                    if (i == 27) {
                        return d(bundle, objArr);
                    }
                    switch (i) {
                        case 18:
                            return a(bundle, objArr);
                        case 19:
                            return g(bundle, objArr);
                        case 20:
                            return c(bundle, objArr);
                        case JSONToken.SET /* 21 */:
                            return f(bundle, objArr);
                        case JSONToken.TREE_SET /* 22 */:
                            return i(bundle, objArr);
                        default:
                            return null;
                    }
                case 15:
                    return p(bundle, objArr);
                case 16:
                    return j(bundle, objArr);
                case 17:
                    return h(bundle, objArr);
                case JSONToken.UNDEFINED /* 23 */:
                default:
                    cn.jiguang.commons.w.a.f("ICommonImpl", "unknown command:" + i);
                    return null;
                case JSONToken.DOT /* 25 */:
                    return a(str, bundle, objArr);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "onEvent error:" + e.getMessage(), e);
            return null;
        }
    }

    private Object d(Bundle bundle, Object[] objArr) {
        boolean zBooleanValue = false;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Boolean) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    }
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        cn.jiguang.commons.p001c.g gVar = (cn.jiguang.commons.p001c.g) n.a().a(cn.jiguang.commons.p001c.g.class, AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS, zBooleanValue);
        if (gVar != null) {
            return gVar.a();
        }
        return null;
    }

    private void d(String str) {
        try {
            i.c().j();
            cn.jiguang.commons.w.a.a("ICommonImpl", "data collection scheduler stopped due to " + str);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "failed to stop data collection scheduler:" + e.getMessage(), e);
        }
    }

    private JSONObject e(Bundle bundle, Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if (obj instanceof Integer) {
                try {
                    cn.jiguang.commons.p001c.i iVarA = cn.jiguang.commons.p004f.j.j().a(((Integer) obj).intValue());
                    if (iVarA != null) {
                        return iVarA.k();
                    }
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.a("ICommonImpl", "getConfig error:" + e.getMessage(), e);
                }
            }
        }
        return null;
    }

    private Object f(Bundle bundle) {
        try {
            String string = bundle.getString("ds");
            if (TextUtils.isEmpty(string)) {
                cn.jiguang.commons.w.a.f("ICommonImpl", "s report params empty");
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JThirdPlatFormInterface.KEY_DATA, string);
            p.e().a(jSONObject, "xlog");
            cn.jiguang.commons.w.a.a("ICommonImpl", "s report success");
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "s report failed: " + e.getMessage(), e);
            return null;
        }
    }

    private Object c(Bundle bundle) {
        cn.jiguang.commons.w.a.a("ICommonImpl", "handling cmd_init - requesting config");
        try {
            if (c.get()) {
                cn.jiguang.commons.w.a.a("ICommonImpl", "already initialized, skipping cmd_init");
                return 0;
            }
            c.set(true);
            cn.jiguang.commons.p004f.j.j().c(new c$a(this));
            cn.jiguang.commons.w.a.a("ICommonImpl", "initialization complete");
            return 0;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("ICommonImpl", "error during initialization:" + e.getMessage());
            return null;
        }
    }

    private void c(String str) {
        String str2;
        try {
            i iVarC = i.c();
            if (iVarC.f()) {
                str2 = "data collection scheduler already running after " + str;
            } else {
                iVarC.i();
                str2 = "data collection scheduler started due to " + str;
            }
            cn.jiguang.commons.w.a.a("ICommonImpl", str2);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "failed to start data collection scheduler:" + e.getMessage(), e);
        }
    }

    private Object a() {
        try {
            p.e().a((Bundle) null, "s_c");
            cn.jiguang.commons.w.a.a("ICommonImpl", "s ctrl success");
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("ICommonImpl", "s ctrl failed: " + e.getMessage(), e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0050  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    private Object a(Bundle bundle, Object[] objArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (objArr != null) {
            try {
                if (objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Integer) {
                        int iIntValue = ((Integer) obj).intValue();
                        int length = objArr.length;
                        if (length > 1) {
                            Object obj2 = objArr[1];
                            if ((obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (length > 2) {
                            Object obj3 = objArr[2];
                            if ((obj3 instanceof Boolean) && ((Boolean) obj3).booleanValue()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (length > 3) {
                            Object obj4 = objArr[3];
                            if ((obj4 instanceof Boolean) && ((Boolean) obj4).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                        if (length > 4) {
                            Object obj5 = objArr[4];
                            if ((obj5 instanceof Boolean) && ((Boolean) obj5).booleanValue()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z4 = false;
                        }
                        if (length > 5) {
                            Object obj6 = objArr[5];
                            if ((obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        } else {
                            z5 = false;
                        }
                        return l.a().a(iIntValue, z, z2, z3, z4, z5);
                    }
                }
            } catch (Throwable unused) {
                return Boolean.FALSE;
            }
        }
        cn.jiguang.commons.w.a.f("ICommonImpl", "invalid args for check config with rp enable");
        return Boolean.FALSE;
    }

    private Object a(String str, Bundle bundle, Object[] objArr) {
        TextUtils.isEmpty(str);
        return null;
    }

    private Map a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return ad.a(new JSONObject(str));
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("ICommonImpl", "parse headers failed: " + e.getMessage());
            return null;
        }
    }

    private void a(Bundle bundle) {
        if (bundle.containsKey("connected")) {
            try {
                boolean z = bundle.getBoolean("connected");
                i iVarC = i.c();
                if (!z) {
                    d("disconnection");
                } else if (iVarC.f() || !p.e().o()) {
                    cn.jiguang.commons.w.a.a("ICommonImpl", "data collection scheduler not started - already running or user not logged in");
                } else {
                    c("connection");
                }
            } catch (Exception e) {
                cn.jiguang.commons.w.a.a("ICommonImpl", "failed to handle connection state:" + e.getMessage(), e);
            }
        }
    }
}
