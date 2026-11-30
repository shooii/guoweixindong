package cn.jiguang.v;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.t;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.LinkedList;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j {
    private static final String a;
    private static final String b;
    private static String c;
    private static Integer d;
    private static final LinkedList<String> e;

    static {
        String strB = cn.jiguang.av.k.b(new byte[]{72, 109, 124, 102, 98, 10, 15, Command.COMMAND_BASS_ENGINE, 123, 101, 125, 83, 69, 107, 124, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 106, 96, Command.COMMAND_LE_AUDIO_BIS_SELECT, 114, 94});
        a = strB;
        String strB2 = cn.jiguang.av.k.b(new byte[]{88, 84, 109, 120, 101, Command.COMMAND_AUTO_ANSWER, Command.INFO_BASS_ENGINE_VALUE, 15, 106, 123, 122, 114, 85, 82, 109, Command.COMMAND_WORK_MODE, 127, 97, 70, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120});
        b = strB2;
        LinkedList<String> linkedList = new LinkedList<>();
        e = linkedList;
        linkedList.add(strB);
        linkedList.add(strB2);
    }

    public static void a(Context context, int i) {
        if (b(context, i)) {
            cn.jiguang.au.d.a("FUTURE_TASK", new j$1("JSslCertUpdateManager", context));
        }
    }

    private static String b(Context context) {
        try {
            String strA = a.a(context);
            if (TextUtils.isEmpty(strA)) {
                cn.jiguang.w.f.i("JSslCertUpdateManager", "appKey is empty, return");
                return null;
            }
            for (String str : e) {
                if (TextUtils.isEmpty(str)) {
                    cn.jiguang.w.f.i("JSslCertUpdateManager", "url is empty, return it");
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("appkey", strA);
                    jSONObject.put("sdkver", cn.jiguang.a.a.c);
                    jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
                    Context context2 = context;
                    cn.jiguang.y.h hVarA = cn.jiguang.y.c.a(str, jSONObject.toString(), context2, true, 3, 2);
                    cn.jiguang.w.f.c("JSslCertUpdateManager", "update cert code[" + hVarA.a() + "] from url=" + str + "\n body=" + hVarA.b());
                    if (hVarA.a() == 0) {
                        String strB = hVarA.b();
                        if (!TextUtils.isEmpty(strB)) {
                            if (new JSONObject(strB).optInt(JThirdPlatFormInterface.KEY_CODE) != 200) {
                                return null;
                            }
                            return strB;
                        }
                    }
                    context = context2;
                }
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JSslCertUpdateManager", "request crt failed, " + th.getMessage());
        }
    }

    private static void c() {
        if (d == null && TextUtils.isEmpty(c)) {
            synchronized (j.class) {
                cn.jiguang.av.c.a(null);
                JSONObject jSONObjectA = cn.jiguang.av.i.a("ccp.catch.");
                if (jSONObjectA != null && !"{}".equals(jSONObjectA.toString())) {
                    String strOptString = jSONObjectA.optString("cert", "");
                    if (TextUtils.isEmpty(strOptString)) {
                        return;
                    }
                    c = t.b(strOptString, cn.jiguang.a.a.j);
                    d = Integer.valueOf(jSONObjectA.optInt("ver", 0));
                }
            }
        }
    }

    public static String a() {
        c();
        return !TextUtils.isEmpty(c) ? c : "";
    }

    public static /* synthetic */ String a(Context context) {
        return b(context);
    }

    public static /* synthetic */ String a(String str) {
        c = str;
        return str;
    }

    public static /* synthetic */ Integer a(Integer num) {
        d = num;
        return num;
    }

    public static int b() {
        c();
        Integer num = d;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private static boolean b(Context context, int i) {
        boolean zBooleanValue = ((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.l())).booleanValue();
        boolean zBooleanValue2 = ((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.m())).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            cn.jiguang.w.f.c("JSslCertUpdateManager", "not use tcp ssl, so need not update cert.");
            return false;
        }
        int iB = b();
        if (iB >= i) {
            cn.jiguang.w.f.c("JSslCertUpdateManager", "it need not update cert, l_cert_ver: " + iB + ", new_cert_ver: " + i);
            return false;
        }
        cn.jiguang.ab.c.a(false);
        cn.jiguang.ab.c.b(false);
        synchronized (j.class) {
            c = null;
            cn.jiguang.av.i.d("ccp.catch.");
            cn.jiguang.w.f.c("JSslCertUpdateManager", "should update, clear cert");
        }
        return true;
    }
}
