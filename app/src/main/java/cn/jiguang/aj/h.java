package cn.jiguang.aj;

import android.content.Context;
import cn.jiguang.ak.i$a;
import cn.jpush.android.api.InAppSlotParams$SLOT_KEY;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h implements Thread$UncaughtExceptionHandler {
    private static h a = new h();
    private String c;
    private Thread$UncaughtExceptionHandler b = null;
    private g d = new g();

    private h() {
    }

    private JSONObject a(Context context, Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "sentry_crash_log");
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectA = d.a(context, th);
            if (jSONObjectA != null && jSONObjectA.length() != 0) {
                jSONObject2.put("sentry_envelope_item_header", d.a(InAppSlotParams$SLOT_KEY.EVENT));
                jSONObject2.put("sentry_envelope_item", jSONObjectA);
                jSONArray.put(jSONObject2);
                jSONObject.put("sentry_envelope_header", d.a(true));
                JSONObject jSONObject3 = new JSONObject();
                cn.jiguang.ak.i iVarA = this.d.a();
                iVarA.a(i$a.Crashed, "", true);
                jSONObject3.put("sentry_envelope_item_header", d.a("session"));
                jSONObject3.put("sentry_envelope_item", d.a(context, iVarA));
                jSONArray.put(jSONObject3);
                jSONObject.put("sentry_envelope_items", jSONArray);
                return jSONObject;
            }
            return null;
        } catch (Throwable th2) {
            cn.jiguang.w.f.l("SentryCrashHandler", "generalJSONLog error : " + th2.getMessage());
            return null;
        }
    }

    private Throwable b(Thread thread, Throwable th) {
        cn.jiguang.ak.c cVar = new cn.jiguang.ak.c();
        cVar.a(Boolean.FALSE);
        cVar.a("UncaughtExceptionHandler");
        return new c(cVar, th, thread);
    }

    private String c() {
        return "sentry" + File.separator + cn.jiguang.av.e.a() + ".envelope";
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        cn.jiguang.w.f.c("SentryCrashHandler", "uncaughtException");
        a(b(thread, th));
        Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler = this.b;
        if (thread$UncaughtExceptionHandler == this || thread$UncaughtExceptionHandler == null) {
            return;
        }
        thread$UncaughtExceptionHandler.uncaughtException(thread, th);
    }

    public static /* synthetic */ String b(h hVar) {
        return hVar.c();
    }

    public void b() {
        cn.jiguang.w.f.c("SentryCrashHandler", "setUncaughtExceptionHandler");
        if (this.b == null) {
            this.b = Thread.getDefaultUncaughtExceptionHandler();
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public void b(Context context) {
        cn.jiguang.au.d.a("DELAY_TASK", new h$2(this, context), 10000L);
    }

    public static /* synthetic */ String c(h hVar) {
        return hVar.c;
    }

    public static h a() {
        return a;
    }

    public static /* synthetic */ String a(h hVar, String str) {
        hVar.c = str;
        return str;
    }

    public static /* synthetic */ g a(h hVar) {
        return hVar.d;
    }

    public void a(Context context) {
        cn.jiguang.w.f.c("SentryCrashHandler", "init");
        this.d.b();
        cn.jiguang.au.d.a("FUTURE_TASK", new h$1(this, context));
    }

    public void a(Context context, JSONObject jSONObject, String str) {
        if (context == null) {
            cn.jiguang.w.f.i("SentryCrashHandler", "Action - reportCrashLog context is null");
            return;
        }
        if (cn.jiguang.d.b.a(context)) {
            try {
                cn.jiguang.au.d.a("FUTURE_TASK", new h$3(this, context, jSONObject, str));
            } catch (Throwable th) {
                cn.jiguang.w.f.l("SentryCrashHandler", "report crash e:" + th);
            }
        }
    }

    public void a(Thread thread, Throwable th) {
        cn.jiguang.w.f.c("SentryCrashHandler", "handleException catch exception");
        a(th);
    }

    public void a(Throwable th) {
        Context contextA = cn.jiguang.av.c.a(null);
        if (contextA == null) {
            cn.jiguang.w.f.i("SentryCrashHandler", "handleException context is null");
            return;
        }
        d.b(contextA, th);
        if (i.a()) {
            try {
                JSONObject jSONObjectA = a(contextA, th);
                if (jSONObjectA == null) {
                    return;
                }
                cn.jiguang.w.f.c("SentryCrashHandler", "crash log is : " + jSONObjectA.toString());
                String strC = c();
                this.c = strC;
                cn.jiguang.av.i.a(strC, jSONObjectA);
                a(contextA, jSONObjectA, this.c);
            } catch (Throwable unused) {
            }
        }
    }
}
