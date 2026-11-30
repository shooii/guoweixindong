package cn.jpush.android.helper;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import java.util.Map;
import java.util.Map$Entry;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    public static void a(String str, String str2, byte b, long j, Context context, String str3, String str4) {
        if (context == null) {
            Logger.d("JPushReportHelper", "context did not init, return");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("action:reportThirdSDKMsgActionResult - messageId: " + str + ", code: " + j);
        if (!TextUtils.isEmpty(str4)) {
            stringBuffer.append("， report content: " + str4);
        }
        String strC = cn.jpush.android.d.d.c(str);
        if (TextUtils.isEmpty(strC) && !TextUtils.isEmpty(str3)) {
            try {
                strC = new JSONObject(str3).optString("_j_data_", "");
                Logger.d("JPushReportHelper", "get jdata from third push msg:" + strC);
            } catch (Throwable th) {
                Logger.d("JPushReportHelper", "get jdata from third push msg error:" + th.getMessage());
            }
        }
        if (!TextUtils.isEmpty(strC)) {
            stringBuffer.append("， report jData:" + strC);
        }
        Logger.d("JPushReportHelper", stringBuffer.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, str);
            jSONObject.put("tmsg_id", str2);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put(JThirdPlatFormInterface.KEY_DATA, str4);
            }
            jSONObject.put("result", j);
            jSONObject.put("sdk_type", (int) b);
            if (!TextUtils.isEmpty(strC)) {
                jSONObject.put("_j_data_", strC);
            }
            JSONObject jSONObjectFillBase = JCoreHelper.fillBase(context, jSONObject, "third_msg_status");
            if (jSONObjectFillBase != null) {
                jSONObjectFillBase.put("type", "third_msg_status");
                a(context, jSONObjectFillBase);
            } else {
                Logger.ww("JPushReportHelper", "report third sdk msg json is null, code: " + j);
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context, String str, byte b, String str2) {
        if (!TextUtils.isEmpty(str)) {
            a(str, "", b, 1800L, context, str2, null);
            return;
        }
        Logger.ee("JPushReportHelper", "The msgId is not valid - " + str);
    }

    public static void a(Context context, String str, long j, int i) {
        a(str, f.a(i, j), (String) null, context);
    }

    public static void a(Context context, JSONObject jSONObject) {
        if (context == null) {
            xm5.a("NULL context");
            return;
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        Logger.d("JPushReportHelper", "action:reportOperation - content:" + jSONObject.toString());
        JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 14, null, null, jSONObject);
    }

    public static void a(String str, long j, Context context) {
        a(str, j, (String) null, context);
    }

    public static void a(String str, long j, String str2, Context context) {
        if (context == null) {
            Logger.d("JPushReportHelper", "context did not init, return");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("action:reportActionResult - messageId: " + str + ", code: " + j + "-" + f.a(j));
        if (!TextUtils.isEmpty(str2)) {
            stringBuffer.append("， report content: " + str2);
        }
        String strC = cn.jpush.android.d.d.c(str);
        if (!TextUtils.isEmpty(strC)) {
            stringBuffer.append("， report jData:" + strC);
        }
        Logger.d("JPushReportHelper", stringBuffer.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, str);
            jSONObject.put("result", j);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(JThirdPlatFormInterface.KEY_DATA, str2);
            }
            if (!TextUtils.isEmpty(strC)) {
                jSONObject.put("_j_data_", strC);
            }
            JSONObject jSONObjectFillBase = JCoreHelper.fillBase(context, jSONObject, "msg_status");
            if (jSONObjectFillBase != null) {
                jSONObjectFillBase.put("type", "msg_status");
                a(context, jSONObjectFillBase);
            } else {
                Logger.ww("JPushReportHelper", "report msg json is null, code: " + j);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, String str2, byte b, long j, Context context) {
        a(str, str2, b, j, context, null, null);
    }

    public static void a(Context context, String str, byte b, String str2) {
        if (!TextUtils.isEmpty(str)) {
            a(str, "", b, 1000L, context, str2, null);
            return;
        }
        Logger.ee("JPushReportHelper", "The msgId is not valid - " + str);
    }

    public static boolean a(Context context, Map<String, Integer> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            JCoreHelper.fillBase(context, jSONObject, "api_record");
            JSONArray jSONArray = new JSONArray();
            for (Map$Entry<String, Integer> map$Entry : map.entrySet()) {
                Integer value = map$Entry.getValue();
                if ((value instanceof Integer) && value.intValue() != 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("method", map$Entry.getKey());
                    jSONObject2.put("count", value);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("record_list", jSONArray);
            a(context, jSONObject);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
