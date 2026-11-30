package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a {
    private static volatile a a;
    private volatile OnAttributionListener b;
    private volatile Context c;
    private final Handler d = new Handler(Looper.getMainLooper());

    private a() {
    }

    private long b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
        if (sharedPreferences == null) {
            return System.currentTimeMillis();
        }
        long j = sharedPreferences.getLong("um_attribution_first_launch_time", 0L);
        if (j > 0) {
            return j;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        sharedPreferences.edit().putLong("um_attribution_first_launch_time", jCurrentTimeMillis).commit();
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] firstLaunchTime created: " + jCurrentTimeMillis);
        return jCurrentTimeMillis;
    }

    private String c(Context context) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return null;
            }
            return sharedPreferences.getString("um_attribution_result_cache", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(Context context, Object obj) {
        int i;
        int i2;
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (obj instanceof a$a) {
            a$a a_a = (a$a) obj;
            i = a_a.a;
            i2 = a_a.b;
        } else {
            i = 0;
            i2 = 0;
        }
        try {
            long jB = b(applicationContext);
            String appkey = UMUtils.getAppkey(applicationContext);
            String uMId = UMUtils.getUMId(applicationContext);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] executeQuery: appkey=" + appkey + ", umid=" + uMId + ", firstLaunchTime=" + jB + ", umidRetry=" + i + ", networkRetry=" + i2);
            if (!TextUtils.isEmpty(appkey) && !TextUtils.isEmpty(UMConfigure.sAppkey)) {
                if (!TextUtils.isEmpty(uMId)) {
                    b.a(applicationContext, appkey, uMId, jB, new a$1(this, applicationContext, i, i2));
                    return;
                } else if (i >= 10) {
                    a("umid retry budget exhausted");
                    return;
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] umid is empty, retry in 1s");
                    a(applicationContext, i + 1, i2);
                    return;
                }
            }
            a("appkey not ready");
        } catch (Throwable th) {
            UMCrashManager.reportCrash(applicationContext, th);
        }
    }

    private void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(cl.i, 0);
            if (iOptInt == 1) {
                a(jSONObject.optJSONObject("data"));
            } else if (iOptInt == -1) {
                a(-1);
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void a(a aVar, Context context, int i, JSONObject jSONObject, int i2, int i3) {
        aVar.a(context, i, jSONObject, i2, i3);
    }

    public static /* synthetic */ void a(a aVar, String str) {
        aVar.a(str);
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public void a(Context context, OnAttributionListener onAttributionListener) {
        Context applicationContext;
        this.b = onAttributionListener;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] setListener: ".concat(onAttributionListener != null ? "registered" : "null"));
        if (onAttributionListener == null) {
            return;
        }
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = this.c != null ? this.c : null;
        }
        if (applicationContext == null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] setListener: context is null, will handle in triggerQuery");
            return;
        }
        String strC = c(applicationContext);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] setListener: cache hit, dispatch immediately");
        b(strC);
    }

    public void a(Context context) {
        if (this.b == null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] triggerQuery: no listener, skip");
            return;
        }
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (!UMUtils.isMainProgress(applicationContext)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] triggerQuery: not main process, skip");
            return;
        }
        this.c = applicationContext;
        String strC = c(applicationContext);
        if (!TextUtils.isEmpty(strC)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] triggerQuery: cache hit, dispatch cached result");
            b(strC);
        } else {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] triggerQuery: dispatch query message");
            UMWorkDispatch.sendEvent(applicationContext, com.umeng.commonsdk.internal.a.K, com.umeng.commonsdk.internal.b.a(applicationContext).a(), null);
        }
    }

    public static /* synthetic */ void a(a aVar, Context context, int i, int i2) {
        aVar.a(context, i, i2);
    }

    private void a(Context context, int i, JSONObject jSONObject, int i2, int i3) {
        if (i == 1) {
            StringBuilder sb = new StringBuilder("--->>> [attribution] success: ");
            sb.append(jSONObject != null ? jSONObject.toString() : "null");
            UMRTLog.i(UMRTLog.RTLOG_TAG, sb.toString());
            a(context, jSONObject, 1);
            a(jSONObject);
            return;
        }
        if (i == -1) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] failed: status=-1");
            a(context, (JSONObject) null, -1);
            a(-1);
        } else {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] pending: status=0, retry in 1s");
            a(context, i2, i3);
        }
    }

    private void a(Context context, int i, int i2) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] scheduleRetry: delay 1000ms, umidRetry=" + i + ", networkRetry=" + i2);
        UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.K, com.umeng.commonsdk.internal.b.a(context).a(), new a$a(i, i2), 1000L);
    }

    private void a(String str) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] give up: " + str + ", callback fail(-1), no cache written");
        a(-1);
    }

    private void a(Context context, JSONObject jSONObject, int i) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(cl.i, i);
            if (jSONObject != null) {
                jSONObject2.put("data", jSONObject);
            }
            sharedPreferences.edit().putString("um_attribution_result_cache", jSONObject2.toString()).commit();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] cache saved: status=" + i);
        } catch (Throwable unused) {
        }
    }

    private void a(JSONObject jSONObject) {
        OnAttributionListener onAttributionListener = this.b;
        if (onAttributionListener == null) {
            return;
        }
        this.d.post(new a$2(this, onAttributionListener, jSONObject));
    }

    private void a(int i) {
        OnAttributionListener onAttributionListener = this.b;
        if (onAttributionListener == null) {
            return;
        }
        this.d.post(new a$3(this, onAttributionListener, i));
    }
}
