package cn.jpush.android.ad;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.d.d$a;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.Arrays;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i {
    private static String c;
    private static final byte[] d = {84, 85, 108, 72, 90, 107, Command.COMMAND_TRANSPARENCY_GAIN, 66, 77, 69, 100, 68, 85, Command.COMMAND_MULTIPOINT, 70, 72, 85, Command.COMMAND_ANC_GAIN, 108, 105, 77, Command.COMMAND_ANC_GAIN, 82, 82, 82, 85, 74, 66, 85, 86, 86, 66, 81, 84, 82, 72, 84, 107, 70, 69, 81, Command.COMMAND_ANC_GAIN, 74, 112, 85, 85, 116, 67, 90, Command.COMMAND_TRANSPARENCY_GAIN, 70, 68, 99, 108, 108, 108, 81, 122, 78, 81, 90, 69, 120, 122, 89, 88, 90, 77, 90, 106, 104, 69, 90, 84, 108, 71, 89, 122, 81, Command.COMMAND_MULTIPOINT, 78, 50, 104, 78, 83, 119, 112, 110, 100, 108, 90, 68, 78, 72, 104, 85, 99, 50, Command.COMMAND_ANC, 89, 87, 71, 86, 78, 99, 85, 104, 111, 87, 85, 120, 68, 98, 88, 108, 77, 82, 72, 85, Command.COMMAND_MULTIPOINT, 81, 122, 90, 82, 78, 70, 107, 120, 77, 71, 82, Command.COMMAND_TRANSPARENCY_GAIN, 100, 106, 100, 76, 98, 108, 112, 105, 99, 105, 116, 110, 98, Command.COMMAND_MULTIPOINT, 100, 90, 82, 87, 81, Command.COMMAND_ANC, 85, 122, 82, 78, 77, Command.COMMAND_ANC_GAIN, 108, 72, 98, 122, 100, 110, 90, 106, 66, 118, 99, 85, 112, 117, 67, 107, 120, 77, 100, 107, 90, Command.COMMAND_BASS_ENGINE, 83, 69, 116, Command.COMMAND_BASS_ENGINE, 90, 70, 74, 106, 99, 87, 115, Command.COMMAND_TRANSPARENCY_GAIN, 99, 88, 112, 117, 89, 87, 57, 118, 90, 50, 120, 68, 81, 122, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, Command.COMMAND_ANC_GAIN, 82, 109, 104, 74, 97, 108, 74, 80, 87, 72, 104, 50, 81, 108, 90, Command.COMMAND_BASS_ENGINE, 79, 71, 100, 66, 98, Command.COMMAND_MULTIPOINT, 90, 104, 90, 107, Command.COMMAND_ANC, 90, 99, 109, 120, 76, 78, 109, 104, 105, 90, 85, 82, 79, 84, 107, Command.COMMAND_TRANSPARENCY_GAIN, 78, 84, 50, 57, 73, 83, 108, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 75, 82, 50, 100, 112, 85, 71, 82, 87, 97, 50, 70, 109, 89, 108, 82, 107, 81, 108, 78, 89, 97, 110, 112, Command.COMMAND_MULTIPOINT, 83, 85, 82, 66, 85, 85, 70, 67};
    private static final String e = e.b(new byte[]{68, 66, 113, 15, 87, 103, 120, 116, Command.INFO_BASS_ENGINE_VALUE, 112, 82, 75, 69, 32, 96, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 125, 108, 127, 127, 87});
    private final int A;
    private final int B;
    private int C;
    private Context a;
    private final String b;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final String q;
    private final String r;
    private final String s;
    private final String t;
    private final int u;
    private final int v;
    private final int w;
    private final int x;
    private final int y;
    private final int z;

    private i() {
        this.b = "JPUSH_JUMP";
        this.f = JThirdPlatFormInterface.KEY_MSG_ID;
        this.g = JThirdPlatFormInterface.KEY_ROM_TYPE;
        this.h = "n_title";
        this.i = "n_content";
        this.j = "m_content";
        this.k = "n_extras";
        this.l = "n_intent";
        this.m = "n_url";
        this.n = "n_ssl";
        this.o = "n_fail_handle_type";
        this.p = "n_fail_handle_url";
        this.q = "n_package_name";
        this.r = "notification_id";
        this.s = "_j_data_";
        this.t = "n_type";
        this.u = 1;
        this.v = 2;
        this.w = 3;
        this.x = 4;
        this.y = 1;
        this.z = 2;
        this.A = 3;
        this.B = 4;
        this.C = 0;
    }

    private boolean a(cn.jpush.android.d.d dVar, Intent intent, boolean z) {
        int i;
        try {
            String str = dVar.i;
            Logger.d("JumpManager", "handleOriginalMessage msg content is= ".concat(String.valueOf(str)));
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("m_content");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("n_intent");
            Logger.d("JumpManager", "handleOriginalMessage n_intent=" + jSONObjectOptJSONObject2);
            if (jSONObjectOptJSONObject2 == null && !z) {
                cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, intent);
                Logger.d("JumpManager", "handleOriginalMessage n_intent is null, sendToUserReceiver");
                return false;
            }
            int iOptInt = jSONObjectOptJSONObject2.optInt("n_type");
            String strOptString = jSONObjectOptJSONObject2.optString("n_url");
            Logger.d("JumpManager", "handleOriginalMessage url=" + strOptString);
            Logger.d("JumpManager", "handleOriginalMessage jumpType=" + iOptInt);
            if (!a(strOptString, iOptInt)) {
                Logger.e("JumpManager", "illegal jump,so return");
                cn.jpush.android.helper.d.a(dVar.d, 1107L, this.a);
                return false;
            }
            String strOptString2 = jSONObjectOptJSONObject2.optString("n_package_name", "");
            if (iOptInt == 0 && !TextUtils.isEmpty(strOptString)) {
                iOptInt = strOptString.startsWith("intent") ? 1 : 2;
            }
            if (iOptInt != 3 && TextUtils.isEmpty(strOptString) && !z) {
                cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, intent);
                Logger.d("JumpManager", "handleOriginalMessage url is null, sendToUserReceiver");
                return false;
            }
            if (cn.jpush.android.cache.a.q(this.a) && !z) {
                cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, intent);
                Logger.d("JumpManager", "notification callback enable, sendToUserReceiver");
            }
            Logger.d("JumpManager", "handleOriginalMessage targetPkgName=" + strOptString2);
            jSONObjectOptJSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, dVar.d);
            jSONObjectOptJSONObject.put(JThirdPlatFormInterface.KEY_ROM_TYPE, "0");
            jSONObjectOptJSONObject.put("notification_id", cn.jpush.android.x.b.a(dVar));
            jSONObjectOptJSONObject.put("_j_data_", jSONObject.optString("_j_data_"));
            jSONObjectOptJSONObject.remove("n_intent");
            String string = jSONObjectOptJSONObject.toString();
            Logger.d("JumpManager", "handleOriginalMessage extraData=" + string);
            boolean zA = a(iOptInt, 2, strOptString, string, strOptString2);
            if (zA || !z) {
                Logger.d("JumpManager", "handleOriginalMessage jump ".concat(zA ? "success" : "fail"));
                return zA;
            }
            int iOptInt2 = jSONObjectOptJSONObject2.optInt("n_fail_handle_type", 3);
            String strOptString3 = jSONObjectOptJSONObject2.optString("n_fail_handle_url", "");
            if (iOptInt2 == 0) {
                i = 3;
            } else if (iOptInt2 != 1) {
                i = 2;
                if (iOptInt2 != 2) {
                    i = iOptInt2;
                }
            } else {
                i = 2;
            }
            Logger.d("JumpManager", "handleOriginalMessage inapp jump  failed use failedJumpUrl= " + strOptString3 + " failedJumpType=" + i);
            return a(i, 2, strOptString3, string, strOptString2);
        } catch (Throwable th) {
            Logger.d("JumpManager", "handleOriginalMessage throwable " + th);
            return false;
        }
    }

    private boolean b(Context context, int i, String str, String str2) {
        String str3;
        Intent intentA;
        if (TextUtils.isEmpty(str)) {
            Logger.d("JumpManager", "jumpWebUrl link uri is empty");
            return false;
        }
        Logger.d("JumpManager", "jumpWebUrl:" + str);
        try {
            if (b.c(context, "com.android.browser")) {
                Logger.d("JumpManager", "start android default browser ");
                intentA = new Intent();
                intentA.setAction("android.intent.action.VIEW");
                intentA.setData(Uri.parse(str));
                intentA.setClassName("com.android.browser", "com.android.browser.BrowserActivity");
            } else {
                Logger.d("JumpManager", "start browser by android ");
                intentA = b.a(str, 0);
            }
            a(context, intentA, i, str2);
            return true;
        } catch (ActivityNotFoundException e2) {
            try {
                a(context, b.a(str, 0), i, str2);
                return true;
            } catch (Throwable unused) {
                str3 = "start ActivityNotFoundException  fail=" + e2;
                Logger.d("JumpManager", str3);
                return false;
            }
        } catch (Throwable th) {
            str3 = "start uri fail=" + th;
            Logger.d("JumpManager", str3);
            return false;
        }
    }

    private static String d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("jg_c")) {
                    return new String(p.a(Base64.decode(jSONObject.optString("jg_c"), 2)));
                }
            } catch (Throwable unused) {
            }
        }
        return str;
    }

    public void c(Context context, Intent intent) {
        String str;
        b(context);
        Logger.d("JumpManager", "third user click notification");
        try {
            String strA = a(intent);
            Logger.d("JumpManager", "handleThirdNotificationClick msg content is= ".concat(String.valueOf(strA)));
            if (TextUtils.isEmpty(strA)) {
                cn.jpush.android.x.b.a(context, intent.getAction(), (cn.jpush.android.d.d) null, intent);
                return;
            }
            JSONObject jSONObject = new JSONObject(strA);
            if (jSONObject.has("o-l-l")) {
                Bundle bundle = new Bundle();
                bundle.putString("aes", jSONObject.optString("aes"));
                JCoreHelper.openLog(context, bundle);
                return;
            }
            String strOptString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID);
            byte bOptInt = (byte) jSONObject.optInt(JThirdPlatFormInterface.KEY_ROM_TYPE);
            Logger.d("JumpManager", "通道：" + a(bOptInt));
            boolean zHas = jSONObject.has(JThirdPlatFormInterface.KEY_MSG_ID);
            boolean zHas2 = jSONObject.has(JThirdPlatFormInterface.KEY_ROM_TYPE);
            boolean zHas3 = jSONObject.has("n_title");
            boolean zHas4 = jSONObject.has("n_content");
            Logger.d("JumpManager", "hasMsgid:" + zHas);
            Logger.d("JumpManager", "hasWhich:" + zHas2);
            Logger.d("JumpManager", "hasTitle:" + zHas3);
            Logger.d("JumpManager", "hasContent:" + zHas4);
            if (zHas && zHas2 && zHas3 && zHas4) {
                a(context, jSONObject);
                cn.jpush.android.helper.d.a(context, strOptString, bOptInt, strA);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("n_intent");
                jSONObject.remove("n_intent");
                if (jSONObjectOptJSONObject == null) {
                    str = "handleThirdNotificationClick n_intent is null,sendToUserReceiver";
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString("n_url", "");
                    String strOptString3 = jSONObjectOptJSONObject.optString("n_ssl", "");
                    int iOptInt = jSONObjectOptJSONObject.optInt("n_type", 1);
                    Logger.d("JumpManager", "n_url:" + strOptString2);
                    Logger.d("JumpManager", "n_ssl:" + strOptString3);
                    Logger.d("JumpManager", "n_type:" + iOptInt);
                    if (iOptInt == 3 || !TextUtils.isEmpty(strOptString2)) {
                        if (cn.jpush.android.cache.a.q(this.a)) {
                            Logger.d("JumpManager", "notification callback enable, sendToUserReceiver");
                            a(context, jSONObject, bOptInt);
                        }
                        String str2 = new String(Base64.decode(strOptString2, 0));
                        if (!TextUtils.isEmpty(strOptString2) && !a(context, strOptString2, strOptString3, iOptInt)) {
                            Logger.e("JumpManager", "illegal jump,so return url_intent=".concat(str2));
                            cn.jpush.android.helper.d.a(strOptString, "", bOptInt, 1107L, context, strA, null);
                            return;
                        }
                        Logger.d("JumpManager", "url_intent:".concat(str2));
                        String string = jSONObject.toString();
                        Logger.d("JumpManager", "extraData:" + string);
                        a(iOptInt, this.C, str2, string, "");
                        return;
                    }
                    str = "handleThirdNotificationClick url is null,sendToUserReceiver";
                }
                Logger.d("JumpManager", str);
                a(context, jSONObject, bOptInt);
                return;
            }
            Logger.d("JumpManager", "参数缺失");
        } catch (Throwable th) {
            Logger.w("JumpManager", "handleThirdNotificationClick  error : " + th.getMessage());
        }
    }

    private void d(Context context, Intent intent) {
        if ("com.mt.mtxx.mtxx".equals(context.getPackageName())) {
            intent.putExtra("infoProvider", "JPush");
        }
    }

    public /* synthetic */ i(i$1 i_1) {
        this();
    }

    private String b(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        return extras.getString("jg_button");
    }

    private String b(String str) {
        try {
            Intent intentA = a(str);
            intentA.setPackage(this.a.getPackageName());
            return this.a.getPackageManager().resolveActivity(intentA, 0).activityInfo.name;
        } catch (Throwable unused) {
            return "";
        }
    }

    private void b(Context context) {
        if (this.a == null) {
            this.a = context;
        }
    }

    public void b(Context context, cn.jpush.android.d.d dVar, Intent intent) {
        b(context);
        try {
            Logger.d("JumpManager", "JG user click notification");
            if (dVar.m != 1) {
                byte b = dVar.ai;
                String str = dVar.d;
                if (b == 0) {
                    cn.jpush.android.helper.d.a(str, 1000L, context);
                } else {
                    cn.jpush.android.helper.d.a(context, str, b, (String) null);
                }
            }
            cn.jpush.android.k.a.a(context, dVar);
            a(dVar, intent, false);
        } catch (Throwable th) {
            Logger.w("JumpManager", "handleNotificationClick  error : " + th.getMessage());
        }
    }

    private void b(Context context, JSONObject jSONObject, byte b) {
        Objects.toString(jSONObject);
        Bundle bundle = new Bundle();
        bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, b);
        bundle.putString(JThirdPlatFormInterface.KEY_DATA, jSONObject.toString());
        JThirdPlatFormInterface.doAction(context, JThirdPlatFormInterface.ACTION_NOTIFICATION_CUSTOM_BUTTON_CLCKED, bundle);
    }

    private String b() {
        return new String(Base64.decode(d, 2));
    }

    private boolean b(Context context, int i, String str, String str2, String str3) {
        try {
            Intent intentA = a(str);
            intentA.setFlags(268435456);
            if (!TextUtils.isEmpty(str2)) {
                intentA.setPackage(str2);
            }
            if (context.getPackageManager().resolveActivity(intentA, 0) == null) {
                Logger.d("JumpManager", "deeplink is wrong, " + str);
                return false;
            }
            if (i == 1) {
                i = 2;
            }
            if (i != -1 && !TextUtils.isEmpty(str3)) {
                a(i, str3, intentA);
            }
            d(context, intentA);
            context.startActivity(intentA);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean b(Context context, Intent intent) {
        b(context);
        Logger.d("JumpManager", "third user Custom Button click notification");
        try {
            String strB = b(intent);
            Logger.d("JumpManager", "handleThirdNotificationCustomButtonClick data is= ".concat(String.valueOf(strB)));
            if (TextUtils.isEmpty(strB)) {
                return false;
            }
            d$a d_aA = d$a.a(strB);
            StringBuilder sb = new StringBuilder("handleThirdNotificationCustomButtonClick: customButton = ");
            sb.append(d_aA != null ? d_aA.toString() : "null");
            Logger.d("JumpManager", sb.toString());
            if (d_aA == null) {
                return true;
            }
            a().a(context, d_aA, intent);
            return true;
        } catch (Throwable th) {
            Logger.w("JumpManager", "handleThirdNotificationCustomButtonClick  error : " + th.getMessage());
            return false;
        }
    }

    public static i a() {
        return i$a.a();
    }

    private String a(byte b) {
        if (b == 16) {
            return "nio";
        }
        switch (b) {
            case 1:
                return "xiaomi";
            case 2:
                return "huawei";
            case 3:
                return "meizu";
            case 4:
                return "oppo";
            case 5:
                return "vivo";
            case 6:
                return "asus";
            case 7:
                return "HONOR";
            case 8:
                return "fcm";
            default:
                return "jpush";
        }
    }

    private String a(Intent intent) {
        String string;
        if (intent.getData() != null) {
            string = intent.getData().toString();
            Logger.d("JumpManager", "华为：" + string);
            this.C = 1;
        } else {
            string = null;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (TextUtils.isEmpty(string)) {
                string = extras.getString("JMessageExtra");
                Logger.d("JumpManager", "fcm、oppo、vivo、华硕、小米、HONOR：" + string);
                this.C = 2;
            }
            if (TextUtils.isEmpty(string)) {
                string = extras.getString("key_app_data");
                Logger.d("JumpManager", "nio_data：" + string);
                this.C = 2;
            }
            if (TextUtils.isEmpty(string)) {
                string = extras.getString("asus_data");
                Logger.d("JumpManager", "asus_data：" + string);
                this.C = 3;
            }
        }
        String strD = d(string);
        Logger.d("JumpManager", "data：" + strD);
        return strD;
    }

    private void a(int i, String str, Intent intent) {
        if (i == 1) {
            intent.setData(Uri.parse(str));
            intent.putExtra("JMessageExtra", str);
        } else {
            if (i == 2) {
                intent.putExtra("JMessageExtra", str);
                return;
            }
            if (i == 3) {
                intent.putExtra("asus_data", str);
                intent.putExtra("JMessageExtra", str);
            } else {
                if (i != 4) {
                    return;
                }
                intent.putExtra("JMessageButtonExtra", str);
            }
        }
    }

    public void a(Context context) {
        Logger.d("JumpManager", " init config");
        this.a = context;
        c(context);
    }

    private void a(Context context, Intent intent, int i, String str) {
        intent.setFlags(268435456);
        if (i == 1) {
            i = 2;
        }
        if (i != -1 && !TextUtils.isEmpty(str)) {
            a(i, str, intent);
        }
        d(context, intent);
        context.startActivity(intent);
    }

    private void a(Context context, d$a d_a) {
        cn.jpush.android.x.b.d(context, cn.jpush.android.x.b.a(d_a.a, d_a.b));
    }

    private void a(Context context, d$a d_a, Intent intent) {
        b(context);
        try {
            Logger.d("JumpManager", "Handle custom button click");
            if (d_a == null) {
                Logger.w("JumpManager", "Parse custom button failed");
                return;
            }
            byte b = d_a.b;
            String str = d_a.a;
            if (b == 0) {
                cn.jpush.android.helper.d.a(str, 1000L, context);
            } else {
                cn.jpush.android.helper.d.a(context, str, b, (String) null);
            }
            Logger.d("JumpManager", "Custom button clicked: " + d_a.toString());
            if (d_a.b == 0) {
                cn.jpush.android.x.b.a(this.a, "cn.jpush.android.intent.NOTIFICATION_OPENED_CUSTOM_BUTTON", (cn.jpush.android.d.d) null, intent);
            } else {
                b(context, d_a.a(), d_a.b);
            }
            if (a(d_a.e, d_a.d)) {
                a(d_a.d, 4, d_a.e, d_a.a().toString(), "");
                a(context, d_a);
            } else {
                Logger.e("JumpManager", "illegal jump, so return");
                cn.jpush.android.helper.d.a(d_a.a, 1107L, context);
            }
        } catch (Exception e2) {
            Logger.e("JumpManager", "Handle custom button click error: " + e2.getMessage());
        }
    }

    public void a(Context context, cn.jpush.android.d.d dVar) {
        b(context);
        try {
            Logger.d("JumpManager", "Notification to InApp click notification");
            cn.jpush.android.helper.d.a(dVar.d, 1601L, context);
            cn.jpush.android.k.a.a(context, dVar);
            cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_IN_APP_MSG_CLICK, dVar, (Intent) null, (String) null);
            cn.jpush.android.helper.d.a(dVar.d, a(dVar, (Intent) null, true) ? 1605L : 1606L, context);
        } catch (Throwable th) {
            Logger.w("JumpManager", "handleNotificationToInAppClick  error : " + th.getMessage());
        }
    }

    public void a(Context context, cn.jpush.android.d.d dVar, Intent intent) {
        b(context);
        try {
            Logger.d("JumpManager", "JG user dismiss notification");
            if (dVar.m != 1) {
                byte b = dVar.ai;
                String str = dVar.d;
                if (b == 0) {
                    cn.jpush.android.helper.d.a(str, 1800L, context);
                } else {
                    cn.jpush.android.helper.d.b(context, str, b, null);
                }
            }
            cn.jpush.android.x.b.a(context, intent.getAction(), dVar, intent);
        } catch (Throwable th) {
            Logger.w("JumpManager", "handleNotificationDismiss  error : " + th.getMessage());
        }
    }

    private void a(Context context, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID);
            String strOptString2 = jSONObject.optString("n_title");
            String strOptString3 = jSONObject.optString("n_content");
            String strOptString4 = jSONObject.optString("n_extras");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("n_target_event");
            cn.jpush.android.d.d dVar = new cn.jpush.android.d.d();
            dVar.v = strOptString2;
            dVar.d = strOptString;
            dVar.y = strOptString3;
            dVar.G = strOptString4;
            dVar.w = jSONArrayOptJSONArray;
            cn.jpush.android.k.a.a(context, dVar);
        } catch (Throwable unused) {
        }
    }

    private void a(Context context, JSONObject jSONObject, byte b) {
        Objects.toString(jSONObject);
        Bundle bundle = new Bundle();
        bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, b);
        bundle.putString(JThirdPlatFormInterface.KEY_DATA, jSONObject.toString());
        JThirdPlatFormInterface.doAction(context, JThirdPlatFormInterface.ACTION_NOTIFICATION_CLCKED, bundle);
    }

    private boolean a(int i, int i2, String str, String str2, String str3) {
        if (i == 1) {
            boolean zContains = str.contains("android.intent.action.MAIN");
            Context context = this.a;
            return zContains ? a(context, i2, str2) : a(context, i2, str, str2);
        }
        if (i == 2) {
            return a(this.a, i2, str, str3, str2);
        }
        if (i != 3) {
            return false;
        }
        return a(this.a, i2, str2);
    }

    private boolean a(Context context, int i, String str) {
        Intent intentG = b.g(context);
        if (intentG == null) {
            return false;
        }
        try {
            a(i, str, intentG);
            context.startActivity(intentG);
            return true;
        } catch (Throwable th) {
            Logger.ww("JumpManager", "start main intent error:" + th.getMessage());
            return false;
        }
    }

    private boolean a(Context context, int i, String str, String str2) {
        try {
            Intent intentA = a(str);
            intentA.setFlags(268435456);
            intentA.setPackage(context.getPackageName());
            a(i, str2, intentA);
            context.startActivity(intentA);
            return true;
        } catch (Throwable th) {
            Logger.ww("JumpManager", "jumpIntent Throwable:" + th.getMessage());
            return false;
        }
    }

    public boolean a(Context context, int i, String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "jumpDeepLink link uri is empty";
        } else {
            try {
                Logger.d("JumpManager", "jumpDeepLink url:" + str);
                if (str.startsWith("http")) {
                    return b(context, i, str, str3);
                }
                Logger.d("JumpManager", "jumpDeepLink intent:".concat(str));
                return b(context, i, str, str2, str3);
            } catch (Throwable th) {
                str4 = "jumpDeepLink start fail uri error:" + th.getMessage();
            }
        }
        Logger.d("JumpManager", str4);
        return false;
    }

    public boolean a(Context context, Intent intent) {
        if (!"cn.jpush.android.intent.NOTIFICATION_OPENED_CUSTOM_BUTTON".equals(intent.getAction())) {
            return b(context, intent);
        }
        Logger.d("JumpManager", "handleNotificationIntent: parsing custom button data");
        d$a d_aC = cn.jpush.android.x.b.c(context, intent);
        StringBuilder sb = new StringBuilder("handleNotificationIntent: customButton = ");
        sb.append(d_aC != null ? d_aC.toString() : "null");
        Logger.d("JumpManager", sb.toString());
        if (d_aC == null) {
            return true;
        }
        a().a(context, d_aC, intent);
        return true;
    }

    private boolean a(Context context, String str, String str2, int i) {
        b(context);
        Logger.d("JumpManager", "checkConfig url=" + str + " ssl=" + str2);
        StringBuilder sb = new StringBuilder("checkConfig user jump Config=");
        sb.append(c);
        Logger.d("JumpManager", sb.toString());
        try {
            String strD = b.d(str);
            Logger.d("JumpManager", "checkConfig url hash=" + strD);
            String strC = c(str2);
            Logger.d("JumpManager", "checkConfig decodeData=" + strC);
            if (!TextUtils.isEmpty(strC) && !TextUtils.isEmpty(strD) && strC.equalsIgnoreCase(strD)) {
                return a(new String(Base64.decode(str.getBytes(), 2)), i);
            }
            Logger.dd("JumpManager", "checkConfig fail, so return");
            return false;
        } catch (Throwable th) {
            Logger.dd("JumpManager", "checkConfig Throwable=" + th);
            return false;
        }
    }

    private Intent a(String str) {
        return b.a(str, 4);
    }

    private boolean a(String str, int i) {
        if (i == 2) {
            return true;
        }
        if (c == null) {
            Logger.dd("JumpManager", "jumpConfig is null goto get config");
            c(this.a);
        }
        String str2 = c;
        if (str2 == null) {
            Logger.dd("JumpManager", "jumpConfig is null,return true");
            return true;
        }
        try {
            String[] strArrSplit = str2.split("/");
            Logger.d("JumpManager", "jumpConfig =" + Arrays.toString(strArrSplit));
            String strB = b(str);
            Logger.d("JumpManager", " origin className=" + strB);
            int length = strArrSplit.length;
            for (int i2 = 0; i2 < length; i2++) {
                String str3 = strArrSplit[i2];
                if (!TextUtils.isEmpty(strB) && str3.equals(strB)) {
                    Logger.d("JumpManager", " match user config className");
                    return true;
                }
            }
        } catch (Throwable th) {
            Logger.dd("JumpManager", "jumpConfig Throwable=" + th);
        }
        return false;
    }

    private void c(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
            if (bundle != null) {
                c = bundle.getString("JPUSH_JUMP");
                Logger.d("JumpManager", "getJumpConfig config =" + c);
            }
        } catch (Throwable th) {
            Logger.d("JumpManager", "getJumpConfig =" + th.getMessage());
        }
    }

    private String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return n.b(str, b(), e);
        } catch (Throwable th) {
            Logger.dd("JumpManager", "checkJumpConfig rsa=" + th);
            return "";
        }
    }
}
