package cn.jiguang.m;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import cn.jiguang.av.i;
import cn.jiguang.w.f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static void a(Context context, JSONObject jSONObject) {
        try {
            f.c("JWakeCmd", jSONObject == null ? "executeWakeAction: [JWakeCmd] from heartBeat" : "executeWakeAction: [JWakeCmd] from cmd");
            boolean zBooleanValue = ((Boolean) a.c(context)).booleanValue();
            f.c("JWakeCmd", "JWakeCmd isActionUserEnable:" + zBooleanValue);
            if (zBooleanValue) {
                cn.jiguang.z.b.a(new b$a(context, jSONObject));
            }
        } catch (Throwable th) {
            f.j("JWakeCmd", "[executeWakeAction] failed:" + th.getMessage());
        }
    }

    public static /* synthetic */ void b(Context context, JSONObject jSONObject) {
        c(context, jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00e4 A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:3:0x0010, B:6:0x0030, B:8:0x004f, B:17:0x0076, B:20:0x0095, B:29:0x00e4, B:15:0x0064, B:21:0x00b0, B:31:0x00ee, B:25:0x00d4, B:27:0x00da, B:23:0x00be, B:13:0x0059, B:5:0x002a), top: B:35:0x0010, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    private static void c(Context context, JSONObject jSONObject) {
        String str;
        List<cn.jiguang.n.c> arrayList;
        ApplicationInfo applicationInfo;
        try {
            cn.jiguang.h.b.b(context, "JWakeCmdcmd");
            String strE = i.e("bwct.catch.v2");
            f.c("JWakeCmd", "read cmd wakeTarget:" + strE);
            if (jSONObject == null) {
                if (strE == null || TextUtils.isEmpty(strE)) {
                    str = "there are no cache cmd wakeTarget";
                    f.i("JWakeCmd", str);
                    return;
                } else {
                    arrayList = cn.jiguang.p.c.a(context, cn.jiguang.p.c.a(strE));
                    if (arrayList != null) {
                        cn.jiguang.p.f.a().a(context, arrayList);
                    }
                }
            }
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                int iOptInt = jSONObject2.optInt("type", 1);
                String strOptString = jSONObject2.optString("pkgName", "");
                String strOptString2 = jSONObject2.optString("serviceName", "");
                int iOptInt2 = jSONObject2.optInt("delay_time");
                if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString)) {
                    str = "Incomplete data:" + jSONObject;
                    f.i("JWakeCmd", str);
                    return;
                }
                arrayList = null;
                if (iOptInt == 1) {
                    try {
                        applicationInfo = context.getPackageManager().getApplicationInfo(strOptString, 128);
                    } catch (Throwable unused) {
                        f.j("JWakeCmd", "not found application:" + strOptString);
                        applicationInfo = null;
                    }
                    if (applicationInfo != null) {
                        arrayList = new ArrayList<>();
                        cn.jiguang.n.c cVar = new cn.jiguang.n.c();
                        cVar.a = strOptString;
                        cVar.b = strOptString2;
                        cVar.c = applicationInfo.targetSdkVersion;
                        cVar.j = 1;
                        cVar.k = iOptInt2;
                        cVar.g = 4;
                        arrayList.add(cVar);
                    }
                }
                String strA = cn.jiguang.p.c.a(cn.jiguang.p.d.a(strE, strOptString, strOptString2, iOptInt));
                f.c("JWakeCmd", "write cmd wakeTarget:" + strA);
                i.a("bwct.catch.v2", strA);
                if (arrayList != null) {
                    cn.jiguang.p.f.a().a(context, arrayList);
                }
            } catch (Throwable th) {
                f.i("JWakeCmd", "stop wake,the json form cmd is illegal:" + th.getMessage());
            }
        } catch (Throwable th2) {
            f.i("JWakeCmd", "parse throwable:" + th2.getMessage());
        }
    }
}
