package cn.jiguang.y;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.av.k;
import cn.jiguang.av.n;
import cn.jiguang.av.w;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.bluetrum.devicemanager.cmd.Command;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f {
    private static f$a a;
    private static volatile FutureTask<?> b;
    private static final Object c = new Object();
    private static final LinkedHashSet<String> d;
    private static final String e;
    private static final String f;
    private static final LinkedHashSet<String> g;

    static {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        d = linkedHashSet;
        String strB = k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 68, 83, 112, 123, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 106, 96, Command.COMMAND_LE_AUDIO_BIS_SELECT, 114, 94});
        e = strB;
        String strB2 = k.b(new byte[]{96, 98, 101, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 83, Command.COMMAND_AUTO_SHUTDOWN, Command.COMMAND_DEVICE_INFO, 57, 101, 67, 73, 106, Command.COMMAND_WORK_MODE, 127, 97, 70, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120});
        f = strB2;
        linkedHashSet.add(strB);
        linkedHashSet.add(strB2);
        g = new LinkedHashSet<>();
    }

    public static void a(Context context, boolean z) {
        String str;
        StringBuilder sb;
        if (a == null) {
            a = new f$a(context, null);
        }
        if (b == null || b.isCancelled() || b.isDone()) {
            synchronized (c) {
                if (b == null || b.isCancelled() || b.isDone()) {
                    try {
                        b = new FutureTask<>(a, null);
                        cn.jiguang.au.d.a("FUTURE_TASK", b);
                    } catch (Throwable th) {
                        cn.jiguang.w.f.i("ReportSis", "new sis task e:" + th);
                    }
                }
            }
        }
        if (z) {
            try {
                b.get(10L, TimeUnit.SECONDS);
            } catch (InterruptedException e2) {
                e = e2;
                str = "ReportSis";
                sb = new StringBuilder("sis task e:");
                sb.append(e);
                cn.jiguang.w.f.i(str, sb.toString());
            } catch (ExecutionException e3) {
                e = e3;
                str = "ReportSis";
                sb = new StringBuilder("sis task e:");
                sb.append(e);
                cn.jiguang.w.f.i(str, sb.toString());
            } catch (TimeoutException e4) {
                e = e4;
                str = "ReportSis";
                sb = new StringBuilder("sis task e:");
                sb.append(e);
                cn.jiguang.w.f.i(str, sb.toString());
            } catch (Throwable th2) {
                e = th2;
                str = "ReportSis";
                sb = new StringBuilder("sis task e:");
                sb.append(e);
                cn.jiguang.w.f.i(str, sb.toString());
            }
        }
    }

    private static boolean b(Context context, String str, String str2) {
        h hVarA = c.a(str, str2, context, true, 3, 2);
        cn.jiguang.w.f.c("ReportSis", "report sis code[" + hVarA.a() + "] from url=" + str + "\n body=" + hVarA.b());
        if (hVarA.a() != 0) {
            return false;
        }
        String strB = hVarA.b();
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        try {
            a.b().a(context, new JSONObject(strB).getJSONObject("ret"));
            return true;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("ReportSis", "getUrls e:" + th);
            return false;
        }
    }

    private static String c(Context context) {
        double d2;
        JSONObject jSONObject = new JSONObject();
        try {
            String strE = cn.jiguang.d.a.e(context);
            long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.M())).longValue();
            int iB = n.b(context);
            String strA = w.a(context, false);
            jSONObject.put("type", iB);
            jSONObject.put("appkey", strE);
            jSONObject.put("sdkver", cn.jiguang.a.a.c);
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
            long j = 0;
            if (jLongValue != 0) {
                jSONObject.put("uid", jLongValue);
            }
            if (strA != null) {
                jSONObject.put("opera", strA);
            }
            Object objA = cn.jiguang.i.a.a(context, "get_loc_info", null);
            double d3 = 200.0d;
            if (objA instanceof Bundle) {
                try {
                    Bundle bundle = (Bundle) objA;
                    double d4 = bundle.getDouble("lat");
                    try {
                        d3 = bundle.getDouble("lot");
                        j = bundle.getLong(DeepLinkPresetEvent.UMEventParamTime);
                    } catch (Throwable unused) {
                    }
                    d2 = d3;
                    d3 = d4;
                } catch (Throwable unused2) {
                    d2 = 200.0d;
                }
            } else {
                d2 = 200.0d;
            }
            if (d3 > -90.0d && d3 < 90.0d && d2 > -180.0d && d2 < 180.0d) {
                jSONObject.put("lat", d3);
                jSONObject.put("lng", d2);
                jSONObject.put(DeepLinkPresetEvent.UMEventParamTime, j);
            }
        } catch (Throwable unused3) {
        }
        return jSONObject.toString();
    }

    private static LinkedHashSet<String> d(Context context) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.ah());
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    linkedHashSet.add(jSONArray.optString(i));
                }
            } catch (JSONException unused) {
            }
        }
        return linkedHashSet;
    }

    public static /* synthetic */ LinkedHashSet b(Context context) {
        return d(context);
    }

    public static LinkedHashSet<String> a() {
        if (JConstants.isTestEnv()) {
            LinkedHashSet<String> linkedHashSet = g;
            if (!linkedHashSet.isEmpty()) {
                return linkedHashSet;
            }
        }
        return d;
    }

    public static /* synthetic */ String a(Context context) {
        return c(context);
    }

    public static /* synthetic */ boolean a(Context context, String str, String str2) {
        return b(context, str, str2);
    }
}
