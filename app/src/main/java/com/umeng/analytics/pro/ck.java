package com.umeng.analytics.pro;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ck {
    private static cj g;
    private static Object a = new Object();
    private static Object b = new Object();
    private static ArrayList<cg> c = new ArrayList<>();
    private static ArrayList<ci> d = new ArrayList<>();
    private static volatile int e = 0;
    private static volatile long f = 0;
    private static ArrayList<cj$a> h = new ArrayList<>();

    public static void a(String str, String str2, Bundle bundle) {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: umc_cfg: call b a.");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: onActUpEvent: type or token agument is empty string, pls check!");
            return;
        }
        String string = "";
        if (bundle != null) {
            try {
                string = bundle.getString("ss");
            } catch (Throwable unused) {
                return;
            }
        }
        String str3 = string;
        boolean z = true;
        e = 1;
        f = System.currentTimeMillis();
        long initCompleteTs = UMConfigure.getInitCompleteTs();
        if (initCompleteTs != 0 && System.currentTimeMillis() - initCompleteTs > 6000) {
            z = false;
        }
        cm.a(UMGlobalContext.getAppContext(), cm.q, cn.a(), new cn$a(str, str2, str3, f, z));
    }

    private static void b(Context context) {
        if (g == null) {
            synchronized (ck.class) {
                try {
                    if (g == null) {
                        cj cjVar = new cj();
                        g = cjVar;
                        if (context instanceof Application) {
                            ((Application) context).registerActivityLifecycleCallbacks(cjVar);
                        } else {
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext instanceof Application) {
                                ((Application) applicationContext).registerActivityLifecycleCallbacks(g);
                            } else {
                                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: Failed to register ActivityLifecycleCallbacks, context is not Application");
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void b(JSONObject jSONObject) {
        synchronized (a) {
            try {
                int size = c.size();
                if (size > 0) {
                    for (int i = 0; i < size; i++) {
                        c.get(i).a(jSONObject);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(cj$a cj_a) {
        if (cj_a != null) {
            synchronized (h) {
                h.remove(cj_a);
            }
            cj cjVar = g;
            if (cjVar != null) {
                cjVar.b(cj_a);
            }
        }
    }

    public static int b() {
        return e;
    }

    public static void a(ci ciVar) {
        if (ciVar != null) {
            synchronized (b) {
                d.add(ciVar);
            }
        }
    }

    public static void a(JSONObject jSONObject) {
        synchronized (b) {
            try {
                int size = d.size();
                if (size > 0) {
                    for (int i = 0; i < size; i++) {
                        d.get(i).a(jSONObject);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(ch chVar) {
        if (chVar != null) {
            chVar.a(cn.a().b(UMGlobalContext.getAppContext()));
        }
    }

    public static void a(Context context) {
        b(context);
        cn.a().a(context);
    }

    public static void a(cj$a cj_a) {
        if (cj_a != null) {
            synchronized (h) {
                try {
                    if (!h.contains(cj_a)) {
                        h.add(cj_a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            cj cjVar = g;
            if (cjVar != null) {
                cjVar.a(cj_a);
            }
        }
    }

    public static Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("flag", String.valueOf(e));
        map.put("ts", String.valueOf(f));
        return map;
    }

    public static void a(cg cgVar) {
        if (cgVar != null) {
            synchronized (a) {
                c.add(cgVar);
            }
        }
    }
}
