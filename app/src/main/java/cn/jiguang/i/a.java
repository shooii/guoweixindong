package cn.jiguang.i;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ad.i;
import cn.jiguang.av.t;
import cn.jiguang.m.d;
import cn.jiguang.p.g;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static String a = ".permission.JPUSH_MESSAGE";
    private static long b;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object a(Context context, String str, Object obj) {
        String str2;
        String str3;
        try {
            if (context == null) {
                f.i("JCommonActionHelper", "context is null,give up continue");
                return null;
            }
            if (TextUtils.isEmpty(str)) {
                f.i("JCommonActionHelper", "action is null,give up continue");
                return null;
            }
            switch (str.hashCode()) {
                case -879126258:
                    if (str.equals("tcp_a1")) {
                        f.c("JCommonActionHelper", "action service  create..");
                    }
                    break;
                case -24181482:
                    if (str.equals("get_loc_info")) {
                        return cn.jiguang.f.b.z();
                    }
                    break;
                case 385278662:
                    if (str.equals("periodtask")) {
                        f.c("JCommonActionHelper", "action period task..");
                        cn.jiguang.z.b.a(new a$1(context, obj));
                    }
                    break;
                case 781805572:
                    if (str.equals("deviceinfo")) {
                        return cn.jiguang.f.b.B();
                    }
                    break;
                case 805881853:
                    if (str.equals("getwakeenable")) {
                        return cn.jiguang.m.a.c(context);
                    }
                    break;
                case 1282759650:
                    if (str.equals("on_logged")) {
                        f.c("JCommonActionHelper", "action on logged...");
                        cn.jiguang.f.b.a(((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.T())).longValue());
                        cn.jiguang.f.b.b(true);
                    }
                    break;
                case 1567409176:
                    if (str.equals("filter_pkg_list")) {
                        return cn.jiguang.m.a.a(context, obj);
                    }
                    break;
                case 1660517635:
                    if (str.equals("on_register")) {
                        if (cn.jiguang.f.b.b(AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING)) {
                            cn.jiguang.k.a.a(context, 1);
                        }
                        cn.jiguang.f.b.a(cn.jiguang.d.a.f(context), cn.jiguang.d.a.j(context), cn.jiguang.d.a.b(context));
                    }
                    break;
                case 1976348689:
                    if (str.equals("get_imei")) {
                        return cn.jiguang.f.b.m();
                    }
                    break;
            }
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle != null) {
                switch (str.hashCode()) {
                    case -1921540966:
                        if (str.equals("foreground_state_change")) {
                            cn.jiguang.p.f.a().a(context, bundle.getBoolean("foreground"));
                        }
                        break;
                    case -1485564867:
                        if (str.equals("notification_state") && cn.jiguang.f.b.b(AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING)) {
                            cn.jiguang.k.a.a(context, bundle.getInt("scence"));
                        }
                        break;
                    case -955011762:
                        str2 = "init_local_ctrl";
                        str.equals(str2);
                        break;
                    case -955005568:
                        str2 = "lbsenable";
                        str.equals(str2);
                        break;
                    case -691876648:
                        if (str.equals("set_ctrl_url")) {
                            cn.jiguang.p.b.a(a(bundle.getString("test_wake_controll_url")));
                            cn.jiguang.f.b.b(bundle);
                        }
                        break;
                    case -504314929:
                        if (str.equals("open_log")) {
                            cn.jiguang.d.a.a(context, new JSONObject(t.b(bundle.getString("aes"), cn.jiguang.h.c$a.j)), true);
                        }
                        break;
                    case -50423372:
                        if (str.equals("GET_ANDROID_ID") && bundle.getInt("s_a_id") == 2000) {
                            cn.jiguang.av.a.a().c(context, true);
                        }
                        break;
                    case 98618:
                        if (str.equals("cmd")) {
                            a(context, bundle);
                        }
                        break;
                    case 112894784:
                        if (str.equals("waked")) {
                            int i = bundle.getInt("type", -1);
                            if (TextUtils.isEmpty(bundle.getString("from_package"))) {
                                str3 = "[waked]empty packageName waked from ";
                            } else if (i != -1) {
                                g.a(context, bundle, i);
                            } else {
                                str3 = "[waked]wrong waked type";
                            }
                            f.i("JCommonActionHelper", str3);
                        }
                        break;
                    case 1196294537:
                        if (str.equals("action_net_changed") && bundle.getBoolean("connected")) {
                            cn.jiguang.av.a.a().a(context, true);
                            cn.jiguang.av.a.a().b(context, true);
                        }
                        break;
                    case 1391522972:
                        str2 = "lbsforenry";
                        str.equals(str2);
                        break;
                    case 1995819041:
                        if (str.equals("set_wake_enable")) {
                            cn.jiguang.h.b.a(context, bundle.getBoolean("enable"));
                        }
                        break;
                    case 2063320150:
                        if (str.equals("set_sdktype_info")) {
                            new cn.jiguang.l.a().a(context, bundle);
                        }
                        break;
                    default:
                        break;
                }
            }
            return null;
        } catch (Throwable th) {
            f.i("JCommonActionHelper", "onEvent throwable:" + th.getMessage());
        }
    }

    public static String b(Context context, int i) {
        if (i != 53) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a(context));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(JThirdPlatFormInterface.KEY_ROM_TYPE, (int) cn.jiguang.ad.b.a().b(context));
            jSONObject2.put("regid", cn.jiguang.ad.b.a().c(context));
            jSONObject.put("rom_info", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("cmd", 53);
            jSONObject3.put("content", jSONObject);
            return jSONObject3.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    private static int b(Object obj) {
        return ((obj instanceof Bundle) && ((Bundle) obj).getBoolean("login")) ? 2 : 0;
    }

    private static void b(Context context, Object obj) {
        if (cn.jiguang.f.b.b(AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING)) {
            cn.jiguang.z.b.a(new a$2(context, obj), cn.jiguang.f.b.f(AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING));
        }
        cn.jiguang.m.a.a(context, "heartbeat");
        cn.jiguang.m.b.a(context, null);
        d.d().a(context);
    }

    public static /* synthetic */ int a(Object obj) {
        return b(obj);
    }

    public static String a(Context context) {
        try {
            cn.jiguang.ai.a aVarA = cn.jiguang.ai.a.a(context);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sim_slots", cn.jiguang.f.b.D());
            jSONObject.put("packagename", context.getPackageName());
            jSONObject.put("appkey", cn.jiguang.v.a.a(context));
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
            jSONObject.put("apkversion", aVarA.a);
            jSONObject.put("systemversion", aVarA.b);
            jSONObject.put("modelnumber", aVarA.c);
            jSONObject.put("basebandversion", aVarA.d);
            jSONObject.put("buildnumber", aVarA.e);
            jSONObject.put("channel", aVarA.f);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("PushSDKVer", cn.jiguang.ad.b.a().b(0));
            jSONObject2.put("StatisticSDKVer", cn.jiguang.ad.b.a().b(1));
            jSONObject2.put("ShareSDKVer", cn.jiguang.ad.b.a().b(2));
            jSONObject2.put("CoreSDKVer", cn.jiguang.ad.b.a().b(3));
            jSONObject2.put("SspSDKVer", cn.jiguang.ad.b.a().b(4));
            jSONObject2.put("VerificationSDKVer", cn.jiguang.ad.b.a().b(5));
            jSONObject.put("sdkver", jSONObject2);
            jSONObject.put("installation", aVarA.g);
            jSONObject.put("business", (int) cn.jiguang.ad.b.a().b());
            jSONObject.put("device_id_status", cn.jiguang.av.g.a);
            jSONObject.put("device_id", cn.jiguang.av.g.b(context));
            jSONObject.put("resolution", aVarA.h);
            jSONObject.put("android_id", aVarA.i);
            jSONObject.put("mac_address", cn.jiguang.av.a.a().a(context, "", false));
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    private static LinkedList<String> a(String str) {
        try {
            LinkedList<String> linkedList = new LinkedList<>();
            if (str != null && str.length() > 0) {
                for (String str2 : str.split(",")) {
                    if (!TextUtils.isEmpty(str2)) {
                        linkedList.add(str2);
                    }
                }
            }
            return linkedList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static JSONObject a(Bundle bundle) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bundle.getByteArray("RESPONSE_BODY"));
            b = byteBufferWrap.getLong();
            byte[] bArr = new byte[byteBufferWrap.getShort()];
            byteBufferWrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            f.c("JCommonActionHelper", "parseBundle2Json content: ".concat(str));
            return new JSONObject(str);
        } catch (Exception e) {
            f.i("JCommonActionHelper", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }

    public static void a(Context context, int i) {
        i.a().a(context, b.a(), 25, 1, b.a(b, b(context, i)), "JCOMMON");
    }

    private static void a(Context context, Bundle bundle) {
        a(context, a(bundle));
        cn.jiguang.f.b.c(bundle);
    }

    public static /* synthetic */ void a(Context context, Object obj) {
        b(context, obj);
    }

    public static void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("cmd");
        a(context, iOptInt);
        if (iOptInt == 50) {
            cn.jiguang.m.b.a(context, jSONObject);
        } else if (iOptInt == 70) {
            cn.jiguang.m.a.a(context);
        } else {
            if (iOptInt != 82) {
                return;
            }
            cn.jiguang.d.a.a(context, jSONObject, true);
        }
    }
}
