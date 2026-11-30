package cn.jiguang.v;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g {
    private Context a;
    private String b;
    private ConcurrentHashMap<String, Object> c;
    private boolean d;

    private g() {
        this.b = "JProcessInternalManager";
        this.c = new ConcurrentHashMap<>();
        this.a = cn.jiguang.av.c.a();
    }

    private Object a(String str, cn.jiguang.e.a aVar) {
        try {
            cn.jiguang.w.f.l(this.b, "get action=" + str);
            Object obj = this.c.get(str);
            if (obj instanceof JSONObject) {
                cn.jiguang.w.f.l(this.b, "get from memory cachedData=" + obj);
                return obj;
            }
            cn.jiguang.au.d.a("AIDL_TASK", new g$3(this, str, aVar));
            String str2 = (String) cn.jiguang.e.b.a(this.a, aVar);
            cn.jiguang.w.f.l(this.b, "get from sp cachedData=" + str2);
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            return new JSONObject(str2);
        } catch (Throwable th) {
            cn.jiguang.w.f.d(this.b, "Error in getGenericData", th);
            return null;
        }
    }

    private boolean b(String str) {
        try {
            Object obj = this.c.get(str);
            if (obj instanceof Boolean) {
                cn.jiguang.w.f.c(this.b, "return state memory: " + obj);
                return ((Boolean) obj).booleanValue();
            }
            cn.jiguang.au.d.a("AIDL_TASK", new g$2(this, str));
            Boolean bool = (Boolean) cn.jiguang.e.b.a(this.a, cn.jiguang.e.a.K());
            cn.jiguang.w.f.c(this.b, "return state sp: " + bool);
            return bool.booleanValue();
        } catch (Throwable th) {
            cn.jiguang.w.f.d(this.b, "Error in getConnectionState", th);
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Bundle c(String str, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        str.getClass();
        switch (str) {
            case "isTcpLoggedIn":
                boolean zD = cn.jiguang.ad.g.a().d();
                cn.jiguang.w.f.c(this.b, "from jcore isLoggedIn=" + zD);
                bundle.putBoolean("state", zD);
                return bundle;
            case "get_loc_info":
                Object objA = cn.jiguang.i.a.a(this.a, "get_loc_info", null);
                cn.jiguang.w.f.c(this.b, "from  jcore LOC_INFO bundle=" + objA);
                if (objA instanceof Bundle) {
                    bundle.putAll((Bundle) objA);
                }
                return bundle;
            case "deviceinfo":
                Object objA2 = cn.jiguang.i.a.a(this.a, "deviceinfo", null);
                cn.jiguang.w.f.c(this.b, "from jcore DEVICE_INFO bundle=" + objA2);
                if (objA2 instanceof JSONObject) {
                    bundle.putString("de_inf", objA2.toString());
                    return bundle;
                }
                return bundle;
            default:
                return bundle;
        }
    }

    private Bundle d(String str, Bundle bundle) {
        cn.jiguang.e.a<String> aVarAW;
        str.getClass();
        switch (str) {
            case "isTcpLoggedIn":
                if (bundle == null) {
                    return null;
                }
                boolean z = bundle.getBoolean("state", false);
                if (z && !this.d) {
                    this.d = true;
                    cn.jiguang.as.b.a().b();
                }
                this.c.put(str, Boolean.valueOf(z));
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.K().a(Boolean.valueOf(z))});
                cn.jiguang.w.f.c(this.b, "Updated connection state cache from callback: " + z);
                return null;
            case "get_loc_info":
                aVarAW = cn.jiguang.e.a.aW();
                break;
            case "deviceinfo":
                aVarAW = cn.jiguang.e.a.aV();
                break;
            default:
                return null;
        }
        a(str, bundle, aVarAW);
        return null;
    }

    private Object e(String str) {
        return a(str, cn.jiguang.e.a.aW());
    }

    public /* synthetic */ g(g$1 g_1) {
        this();
    }

    private void b(String str, cn.jiguang.e.a aVar) {
        try {
            a(str, a(str), aVar);
        } catch (Throwable th) {
            cn.jiguang.w.f.d(this.b, "Error updating generic data cache", th);
        }
    }

    public Bundle b(String str, Bundle bundle) {
        cn.jiguang.w.f.c(this.b, "action=" + str);
        String strA = cn.jiguang.av.a.a(this.a);
        String strA2 = d.a(this.a);
        if (this.a.getPackageName().equals(strA)) {
            return d(str, bundle);
        }
        if (TextUtils.isEmpty(strA) || !strA.equals(strA2)) {
            return null;
        }
        return c(str, bundle);
    }

    private Bundle a(String str) {
        return a(str, d.a(this.a));
    }

    private Bundle a(String str, String str2) {
        String str3;
        try {
            str3 = str2;
            try {
                Bundle bundleA = e.a().a(this.a, "INTERNAL_API", str, null, str3);
                return bundleA != null ? bundleA : new Bundle();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                cn.jiguang.w.f.d(this.b, "Failed to get data from process: " + str3, th2);
                return new Bundle();
            }
        } catch (Throwable th3) {
            th = th3;
            str3 = str2;
        }
    }

    public static g a() {
        return g$a.a();
    }

    public Object a(int i) {
        if (i == 67) {
            return Boolean.valueOf(b("isTcpLoggedIn"));
        }
        if (i != 68) {
            if (i == 91) {
                return e("get_loc_info");
            }
            if (i != 94) {
                return null;
            }
        }
        return d("deviceinfo");
    }

    public static /* synthetic */ Context a(g gVar) {
        return gVar.a;
    }

    public static /* synthetic */ void a(g gVar, String str) {
        gVar.c(str);
    }

    public static /* synthetic */ void a(g gVar, String str, cn.jiguang.e.a aVar) {
        gVar.b(str, aVar);
    }

    public void a(String str, Bundle bundle) {
        a(str, bundle, this.a.getPackageName());
    }

    private void a(String str, Bundle bundle, cn.jiguang.e.a aVar) {
        if (bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str2 : bundle.keySet()) {
                    jSONObject.put(str2, bundle.get(str2));
                }
                this.c.put(str, jSONObject);
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{aVar.a(jSONObject.toString())});
                cn.jiguang.w.f.c(this.b, "Updated generic data cache: " + jSONObject.toString());
            } catch (Throwable th) {
                cn.jiguang.w.f.d(this.b, "Error updating generic data cache", th);
            }
        }
    }

    private void a(String str, Bundle bundle, String str2) {
        try {
            cn.jiguang.au.d.a("AIDL_TASK", new g$1(this, str, bundle, str2));
        } catch (Throwable th) {
            cn.jiguang.w.f.d(this.b, "Failed to send data to process: " + str2, th);
        }
    }

    private Object d(String str) {
        return a(str, cn.jiguang.e.a.aV());
    }

    private void c(String str) {
        try {
            Bundle bundleA = a(str);
            cn.jiguang.w.f.c(this.b, "Updated connection state bundle: " + bundleA);
            if (bundleA != null) {
                boolean z = bundleA.getBoolean("state", false);
                this.c.put(str, Boolean.valueOf(z));
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.K().a(Boolean.valueOf(z))});
                cn.jiguang.w.f.c(this.b, "Updated connection state cache: " + z);
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.d(this.b, "Error updating connection state cache", th);
        }
    }
}
