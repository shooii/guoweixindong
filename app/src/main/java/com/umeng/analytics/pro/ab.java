package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ab {
    private static volatile ab c;
    private static volatile String f;
    private z a = new aa();
    private String b;
    private List<ab$a> d;
    private String e;

    private ab() {
    }

    private String f(Context context) {
        try {
            SharedPreferences$Editor sharedPreferences$EditorEdit = PreferenceWrapper.getDefault(context).edit();
            sharedPreferences$EditorEdit.putString(x.d, d(context));
            sharedPreferences$EditorEdit.commit();
        } catch (Exception unused) {
        }
        long jH = h(context);
        long jI = i(context);
        String str = this.b;
        long jA = x.a(context);
        long j = jA * 5000;
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count 值完成，count次数：" + jA);
        if (!FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** foreground count druation云控参数关闭。");
        } else if (UMWorkDispatch.eventHasExist()) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
            UMWorkDispatch.removeEvent();
        } else {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。");
        }
        a(jI, jH, j, str, false);
        this.b = this.a.a(context);
        a(jI, jH, j, str, true);
        this.a.a(context, this.b);
        return this.b;
    }

    private boolean g(Context context) {
        return !TextUtils.isEmpty(this.b) && l.a(context).a(this.b) > 0;
    }

    private long h(Context context) {
        return a(context, x.f);
    }

    private long i(Context context) {
        return a(context, x.a);
    }

    private boolean j(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(appContext);
            long j = sharedPreferences.getLong(x.e, 0L);
            long j2 = sharedPreferences.getLong(x.f, 0L);
            if (FieldManager.allow(com.umeng.commonsdk.utils.d.E) && j > 0 && j2 == 0) {
                long jA = x.a(appContext);
                if (jA > 0) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                    j2 = j + (jA * 5000);
                }
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j2 - j));
            return this.a.a(j, j2);
        } catch (Exception unused) {
            return false;
        }
    }

    public String a(Context context, long j) {
        if (TextUtils.isEmpty(this.e)) {
            String str = "SUB" + j;
            this.e = str.concat(String.format("%0" + (32 - str.length()) + "d", 0));
        }
        return this.e;
    }

    public synchronized String b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.b = d(appContext);
        if (e(appContext)) {
            try {
                this.b = f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.b;
    }

    public String c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.b = f(appContext);
        } catch (Exception unused) {
        }
        return this.b;
    }

    public String d(Context context) {
        if (TextUtils.isEmpty(this.b)) {
            try {
                this.b = PreferenceWrapper.getDefault(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.b;
    }

    public boolean e(Context context) {
        if (TextUtils.isEmpty(this.b)) {
            this.b = d(context);
        }
        return TextUtils.isEmpty(this.b) || j(context) || g(context);
    }

    public static String c() {
        return f;
    }

    public long b() {
        return this.a.a();
    }

    public void b(ab$a ab_a) {
        List<ab$a> list;
        if (ab_a == null || (list = this.d) == null || list.size() == 0) {
            return;
        }
        this.d.remove(ab_a);
    }

    public void a(long j) {
        this.a.a(j);
    }

    public String a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String string = "";
        try {
            synchronized (ab.class) {
                string = PreferenceWrapper.getDefault(appContext).getString(x.d, "");
            }
            return string;
        } catch (Exception unused) {
            return string;
        }
    }

    public static void a(String str) {
        f = str;
    }

    public static ab a() {
        if (c == null) {
            synchronized (ab.class) {
                try {
                    if (c == null) {
                        c = new ab();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    private long a(Context context, String str) {
        long j;
        try {
            j = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j = 0;
        }
        return j <= 0 ? System.currentTimeMillis() : j;
    }

    private void a(long j, long j2, long j3, String str, boolean z) {
        List<ab$a> list = this.d;
        if (list != null) {
            for (ab$a ab_a : list) {
                String str2 = this.b;
                if (z) {
                    try {
                        ab_a.a(str, str2, j, j2, j3);
                    } catch (Exception unused) {
                    }
                } else {
                    ab_a.a(str2, j, j2, j3);
                }
            }
        }
    }

    public void a(ab$a ab_a) {
        if (ab_a == null) {
            return;
        }
        List arrayList = this.d;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.d = arrayList;
        }
        if (arrayList.contains(ab_a)) {
            return;
        }
        this.d.add(ab_a);
    }
}
