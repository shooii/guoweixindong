package cn.jiguang.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import cn.jiguang.au.d;
import cn.jiguang.av.c;
import cn.jiguang.av.i;
import cn.jiguang.av.n;
import cn.jiguang.av.o;
import cn.jiguang.w.f;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a implements Thread$UncaughtExceptionHandler {
    private static int b = 1048576;
    public boolean a;
    private Thread$UncaughtExceptionHandler c;
    private final Object d;

    private a() {
        this.c = null;
        this.a = true;
        this.d = new Object();
        this.a = f(c.a(null));
    }

    private JSONArray a(Context context, JSONArray jSONArray, int i, Throwable th) {
        JSONObject jSONObjectOptJSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis() + cn.jiguang.d.b.c(context);
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        int i2 = 0;
        while (true) {
            try {
                if (i2 >= jSONArray.length()) {
                    jSONObjectOptJSONObject = null;
                    break;
                }
                jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && string.equals(jSONObjectOptJSONObject.getString("stacktrace"))) {
                    jSONObjectOptJSONObject.put("count", jSONObjectOptJSONObject.getInt("count") + 1);
                    jSONObjectOptJSONObject.put("crashtime", jCurrentTimeMillis);
                    break;
                }
                i2++;
            } catch (Throwable unused) {
            }
        }
        if (jSONObjectOptJSONObject == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("crashtime", jCurrentTimeMillis);
            jSONObject.put("stacktrace", string);
            jSONObject.put("message", b(th));
            jSONObject.put("count", 1);
            jSONObject.put("networktype", n.c(context));
            PackageInfo packageInfoA = o.a(context, 1);
            if (packageInfoA != null) {
                String str = packageInfoA.versionName;
                if (str == null) {
                    str = "null";
                }
                String str2 = packageInfoA.versionCode + "";
                jSONObject.put("versionname", str);
                jSONObject.put("versioncode", str2);
            }
            if (i + jSONObject.toString().length() < b) {
                jSONArray.put(jSONObject);
                return jSONArray;
            }
            long j = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i4);
                if (jSONObjectOptJSONObject2 != null) {
                    long jOptLong = jSONObjectOptJSONObject2.optLong("crashtime");
                    if (j == -1 || jOptLong < j) {
                        i3 = i4;
                        j = jOptLong;
                    }
                }
            }
            jSONArray.put(i3, jSONObject);
        }
        return jSONArray;
    }

    private String b(Throwable th) {
        String string = th.toString();
        try {
            String[] strArrSplit = string.split(":");
            if (strArrSplit.length <= 1) {
                return string;
            }
            for (int length = strArrSplit.length - 1; length >= 0; length--) {
                if (!strArrSplit[length].endsWith("Exception") && !strArrSplit[length].endsWith("Error")) {
                }
                return strArrSplit[length];
            }
            return string;
        } catch (NullPointerException | PatternSyntaxException unused) {
            return string;
        }
    }

    public static JSONArray c(Context context) {
        return i.b("jpush_uncaughtexception_file");
    }

    public static void d(Context context) {
        i.d("jpush_uncaughtexception_file");
    }

    private static boolean f(Context context) {
        try {
            return context.getSharedPreferences("cn.jiguang.crash", 0).getBoolean("KEY_IS_INIT", true);
        } catch (Throwable unused) {
            return false;
        }
    }

    public void e(Context context) {
        if (context == null) {
            f.i("JPushCrashHandler", "Action - reportCrashLog context is null");
            return;
        }
        if (cn.jiguang.d.b.a(context)) {
            try {
                d.a("FUTURE_TASK", new b());
            } catch (Throwable th) {
                f.l("JPushCrashHandler", "report crash e:" + th);
            }
        }
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (this.a) {
            f.a("JPushCrashHandler", "enable crash report");
            a(th);
            try {
                d.a("FUTURE_TASK", new b());
                a(2000L);
            } catch (Throwable th2) {
                f.l("JPushCrashHandler", "report crash e:" + th2);
            }
        } else {
            f.a("JPushCrashHandler", "disable crash report");
        }
        Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler = this.c;
        if (thread$UncaughtExceptionHandler == this || thread$UncaughtExceptionHandler == null) {
            return;
        }
        thread$UncaughtExceptionHandler.uncaughtException(thread, th);
    }

    public /* synthetic */ a(a$1 a_1) {
        this();
    }

    public void b() {
        if (this.c == null) {
            this.c = Thread.getDefaultUncaughtExceptionHandler();
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public void b(Context context) {
        if (this.a) {
            f.c("JPushCrashHandler", "stop caughtException");
            this.a = false;
            a(c.a(context), this.a);
        }
    }

    private JSONArray a(Context context, Throwable th) {
        String strE = i.e("jpush_uncaughtexception_file");
        JSONArray jSONArray = null;
        int length = 0;
        if (!TextUtils.isEmpty(strE)) {
            try {
                JSONArray jSONArray2 = new JSONArray(strE);
                try {
                    length = strE.length();
                } catch (JSONException unused) {
                }
                jSONArray = jSONArray2;
            } catch (JSONException unused2) {
            }
        }
        return a(context, jSONArray, length, th);
    }

    public static a a() {
        return a$a.a();
    }

    public final void a(long j) {
        synchronized (this.d) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (j < 0) {
                    throw new IllegalArgumentException("timeout value is negative");
                }
                if (j == 0) {
                    while (d.b("FUTURE_TASK")) {
                        this.d.wait(0L);
                    }
                } else {
                    long jCurrentTimeMillis2 = 0;
                    while (d.b("FUTURE_TASK")) {
                        long j2 = j - jCurrentTimeMillis2;
                        if (j2 <= 0) {
                            break;
                        }
                        this.d.wait(j2);
                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Context context) {
        if (this.a) {
            return;
        }
        this.a = true;
        f.c("JPushCrashHandler", "init caughtException");
        a(c.a(context), this.a);
    }

    private static void a(Context context, boolean z) {
        try {
            context.getSharedPreferences("cn.jiguang.crash", 0).edit().putBoolean("KEY_IS_INIT", z).apply();
        } catch (Throwable unused) {
        }
    }

    private void a(Throwable th) {
        if (this.a) {
            Context contextA = c.a(null);
            if (contextA != null) {
                i.a("jpush_uncaughtexception_file", a(contextA, th));
            } else {
                f.l("JPushCrashHandler", "handleException failed: context is null");
            }
        }
    }
}
