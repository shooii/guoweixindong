package cn.jiguang.analytics.page;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.au.d;
import cn.jiguang.av.e;
import cn.jiguang.av.i;
import cn.jiguang.av.v;
import cn.jiguang.e.a;
import cn.jiguang.e.b;
import cn.jiguang.w.f;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PushSA {
    public static final String CACHE_PATH = "push_stat_cache.json";
    private static final String KEY_SESSION_ID = "session_id";
    public static final String REPORT_ACTIVE_LAUNCH = "active_launch";
    public static final String REPORT_ACTIVE_TERMINATE = "active_terminate";
    private static final String TAG = "PushSA";
    public static boolean isOnPauseInvoke = false;
    public static boolean isOnResumeInvoke = false;
    private boolean activitySwitch;
    private String cur_activity;
    private final Object cur_session_file_lock;
    private String cur_session_id;
    private boolean firstResume;
    private JSONObject flow_cache;
    private long interval;
    private long latestPauseTime;
    private long latestResumeTime;
    private boolean stat_enable;
    private long tempTimelong;

    private PushSA() {
        this.cur_activity = null;
        this.cur_session_id = null;
        this.interval = 30L;
        this.latestResumeTime = 0L;
        this.latestPauseTime = 0L;
        this.firstResume = true;
        this.activitySwitch = false;
        this.stat_enable = true;
        this.tempTimelong = 0L;
        this.flow_cache = null;
        this.cur_session_file_lock = new Object();
    }

    public static /* synthetic */ void access$000(PushSA pushSA, Context context) {
        pushSA.sendLogRoutine(context);
    }

    public static /* synthetic */ void access$100(PushSA pushSA, Context context) {
        pushSA.saveLogRoutine(context);
    }

    private void clearCurrentLogFile(Context context) {
        i.d(CACHE_PATH);
    }

    private JSONObject createNewSession(Context context, long j) {
        this.cur_session_id = generateSessionID(context, j);
        b.a(context, (a<?>[]) new a[]{a.ac().a(Long.valueOf(this.latestResumeTime)), a.af().a(this.cur_session_id)});
        JSONObject jSONObject = new JSONObject();
        try {
            wrapDate(jSONObject);
            cn.jiguang.d.a.a(context, jSONObject, REPORT_ACTIVE_LAUNCH);
            jSONObject.put(KEY_SESSION_ID, this.cur_session_id);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private String generateSessionID(Context context, long j) {
        StringBuilder sb = new StringBuilder();
        String strE = cn.jiguang.d.a.e(context);
        if (!TextUtils.isEmpty(strE)) {
            sb.append(strE);
        }
        sb.append(j);
        return v.d(sb.toString());
    }

    private JSONObject getFlowCache(Context context) {
        JSONObject jSONObject = this.flow_cache;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObjectA = i.a(CACHE_PATH);
        this.flow_cache = jSONObjectA;
        return jSONObjectA;
    }

    public static PushSA getInstance() {
        return PushSA$a.a();
    }

    private boolean invokeCheck(Context context, String str) {
        if (!this.stat_enable) {
            f.f(TAG, "stat function has been disabled");
            return false;
        }
        if (context == null) {
            f.f(TAG, "context is null");
            return false;
        }
        if (!(context instanceof Application)) {
            return true;
        }
        f.m(TAG, "Context should be an Activity on this method : " + str);
        return false;
    }

    private boolean isNewSession(Context context) {
        if (!this.firstResume) {
            return this.latestResumeTime - this.latestPauseTime > this.interval * 1000;
        }
        this.firstResume = false;
        f.c(TAG, "statistics start");
        long jLongValue = ((Long) b.a(context, a.ae())).longValue();
        f.c(TAG, "lastPause:" + jLongValue + ",latestResumeTime:" + this.latestResumeTime + ",interval:" + (this.interval * 1000) + ",a:" + (this.latestResumeTime - jLongValue));
        return jLongValue <= 0 || this.latestResumeTime - jLongValue > this.interval * 1000;
    }

    private void saveCurrentLog(Context context, JSONObject jSONObject) {
        i.a(CACHE_PATH, jSONObject);
    }

    private void saveLogRoutine(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.cur_session_file_lock) {
            b.a(context, (a<?>[]) new a[]{a.ae().a(Long.valueOf(this.latestPauseTime)), a.ad().a(Long.valueOf(this.latestPauseTime))});
            if (cn.jiguang.av.b.d(context)) {
                JSONObject flowCache = getFlowCache(context);
                if (flowCache == null) {
                    flowCache = new JSONObject();
                }
                try {
                    updateFlowInfo(flowCache, context);
                } catch (Exception unused) {
                }
                updateFlowCache(flowCache);
                saveCurrentLog(context, flowCache);
            }
        }
    }

    private void sendLogRoutine(Context context) {
        JSONObject flowCache;
        if (!isNewSession(context)) {
            this.cur_session_id = (String) b.b(context, a.af());
            return;
        }
        f.f(TAG, "new statistics session");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectCreateNewSession = createNewSession(context, this.latestResumeTime);
        if (jSONObjectCreateNewSession != null) {
            jSONArray.put(jSONObjectCreateNewSession);
        }
        synchronized (this.cur_session_file_lock) {
            flowCache = getFlowCache(context);
            if (flowCache != null && flowCache.length() > 0) {
                try {
                    cn.jiguang.d.a.a(context, flowCache, REPORT_ACTIVE_TERMINATE);
                } catch (Exception unused) {
                }
                clearCurrentLogFile(context);
                this.flow_cache = null;
            }
        }
        if (flowCache != null && flowCache.length() > 0 && cn.jiguang.av.b.d(context)) {
            jSONArray.put(flowCache);
        }
        cn.jiguang.d.a.a(context, jSONArray);
    }

    private void updateFlowCache(JSONObject jSONObject) {
        this.flow_cache = jSONObject;
    }

    private void updateFlowInfo(JSONObject jSONObject, Context context) throws JSONException {
        long j;
        long jLongValue = ((Long) b.a(context, a.ac())).longValue();
        long j2 = this.latestPauseTime;
        if (jLongValue <= 0) {
            long j3 = j2 - this.tempTimelong;
            j = j3 > 0 ? j3 / 1000 : 10L;
            b.a(context, (a<?>[]) new a[]{a.ac().a(Long.valueOf(this.tempTimelong))});
        } else {
            j = (j2 - jLongValue) / 1000;
        }
        jSONObject.put("duration", j);
        jSONObject.put("itime", System.currentTimeMillis() / 1000);
        jSONObject.put(KEY_SESSION_ID, this.cur_session_id);
        wrapDate(jSONObject);
    }

    private void wrapDate(JSONObject jSONObject) throws JSONException {
        String strB = e.b();
        String str = strB.split("_")[0];
        String str2 = strB.split("_")[1];
        jSONObject.put("date", str);
        jSONObject.put(DeepLinkPresetEvent.UMEventParamTime, str2);
    }

    public long getInterval() {
        return this.interval;
    }

    public boolean isStatEnable() {
        return this.stat_enable;
    }

    public void onFragmentPause(Context context, String str) {
        if (!this.activitySwitch) {
            f.c(TAG, "JCoreInterface.onPause() must be called after called JCoreInterface.onResume() in this Activity or Fragment");
            return;
        }
        this.activitySwitch = false;
        String str2 = this.cur_activity;
        if (str2 == null || !str2.equals(str)) {
            f.m(TAG, "page name didn't match the last one passed by onResume");
            return;
        }
        this.latestPauseTime = System.currentTimeMillis();
        try {
            d.a("SCHEDULE_TASK", new PushSA$2(this, "PushSA#onFragmentPause", context.getApplicationContext()));
        } catch (Throwable unused) {
        }
    }

    public void onFragmentResume(Context context, String str) {
        if (this.activitySwitch) {
            f.c(TAG, "JCoreInterface.onResume() must be called after called JCoreInterface.onPause() in last Activity or Fragment");
            return;
        }
        this.activitySwitch = true;
        this.cur_activity = str;
        this.latestResumeTime = System.currentTimeMillis();
        try {
            d.a("SCHEDULE_TASK", new PushSA$1(this, "PushSA#onFragmentResume", context.getApplicationContext()));
        } catch (Throwable unused) {
        }
    }

    public void onKillProcess(Context context) {
        try {
            if (this.cur_activity == null || !this.activitySwitch) {
                return;
            }
            this.latestPauseTime = System.currentTimeMillis();
            d.a("SCHEDULE_TASK", new PushSA$3(this, "PushSA#onKillProcess", context.getApplicationContext()));
        } catch (Throwable unused) {
        }
    }

    public void onPause(Context context) {
        if (invokeCheck(context, "onPause")) {
            isOnPauseInvoke = true;
            try {
                this.activitySwitch = true;
            } catch (ClassCastException | Exception unused) {
            }
            if (this.activitySwitch) {
                this.activitySwitch = false;
                String str = this.cur_activity;
                if (str == null || !str.equals(context.getClass().getName())) {
                    f.f(TAG, "the activity pass by onPause didn't match last one passed by onResume");
                    return;
                }
                this.latestPauseTime = System.currentTimeMillis();
                this.tempTimelong = this.latestResumeTime;
                try {
                    d.a("SCHEDULE_TASK", new PushSA$b(false, context.getApplicationContext(), this));
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void onResume(Context context) {
        if (invokeCheck(context, "onResume")) {
            isOnResumeInvoke = true;
            try {
                this.activitySwitch = false;
            } catch (ClassCastException | Exception unused) {
            }
            if (this.activitySwitch) {
                return;
            }
            this.activitySwitch = true;
            this.latestResumeTime = System.currentTimeMillis();
            this.cur_activity = context.getClass().getName();
            try {
                d.a("SCHEDULE_TASK", new PushSA$b(true, context.getApplicationContext(), this));
            } catch (Throwable unused2) {
            }
        }
    }

    public void setInterval(long j) {
        this.interval = j;
    }

    public void setStatEnable(boolean z) {
        this.stat_enable = z;
    }

    public /* synthetic */ PushSA(PushSA$1 pushSA$1) {
        this();
    }
}
