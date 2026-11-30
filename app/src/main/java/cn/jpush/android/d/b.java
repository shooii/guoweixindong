package cn.jpush.android.d;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.io.LineNumberReader;
import java.io.StringReader;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static void a(Context context, cn.jpush.android.z.c cVar) {
        String strD = d.d(cVar.c());
        Context context2 = context;
        a(context2, cVar.a(), cVar.b(), cVar.getRid(), strD);
        long jB = cVar.b();
        int iA = cVar.a();
        String strC = cVar.c();
        Logger.d("MessageHelper", "msgType = " + iA + ", msgId = " + jB + ", jdata = " + strD);
        Logger.v("MessageHelper", "msgContent: \n" + strC);
        Logger.d("MessageHelper", "msgContent size:" + strC.getBytes().length);
        LineNumberReader lineNumberReader = new LineNumberReader(new StringReader(strC));
        String str = cVar.b() + "";
        try {
            String line = lineNumberReader.readLine();
            String line2 = lineNumberReader.readLine();
            if (line == null) {
                Logger.e("MessageHelper", "NO appId");
                cn.jpush.android.helper.d.a(str, 1700L, context2);
                return;
            }
            if (line2 == null) {
                Logger.e("MessageHelper", "NO senderId");
                cn.jpush.android.helper.d.a(str, 1701L, context2);
                return;
            }
            int length = line.length() + line2.length();
            int i = length + 2;
            if (strC.length() <= length + 3) {
                Logger.d("MessageHelper", "No msgContent");
                cn.jpush.android.helper.d.a(str, 1702L, context2);
                return;
            }
            String strSubstring = strC.substring(i);
            if (!line2.equals(JCoreHelper.getAppKey(context2))) {
                Logger.e("MessageHelper", "msg senderId is not mine appkey,senderId:" + line2 + ",appkey:" + JCoreHelper.getAppKey(context2));
                cn.jpush.android.helper.d.a(str, 1703L, context2);
                return;
            }
            Logger.v("MessageHelper", "Message Fields - appId:" + line + ", senderId:" + line2 + ", msgContent:" + strSubstring + ", contentLen: " + strSubstring.length());
            if (iA != 0 && iA != 2) {
                if (iA == 20) {
                    try {
                        cn.jpush.android.ab.b.a(context2, strSubstring, 0, -1L, -1);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        context2 = context;
                        Logger.e("MessageHelper", "Parse msgContent failed", th);
                        cn.jpush.android.helper.d.a(str, 1704L, context2);
                        return;
                    }
                }
                if (iA != 115 && iA != 100 && iA != 101 && iA != 103 && iA != 104) {
                    Logger.d("MessageHelper", "unknown msg type, type: " + iA);
                    return;
                }
            }
            a(context, iA, strSubstring, line, line2, jB, (byte) 0);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void b(Context context, d dVar) {
        try {
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            if (TextUtils.isEmpty(messageReceiverClass)) {
                Logger.dd("MessageHelper", "not found user push message,use old action to user");
                Intent intent = new Intent(JPushInterface.ACTION_MESSAGE_RECEIVED);
                intent.putExtra(JPushInterface.EXTRA_APP_KEY, dVar.c);
                intent.putExtra(JPushInterface.EXTRA_MESSAGE, dVar.n);
                intent.putExtra(JPushInterface.EXTRA_CONTENT_TYPE, dVar.o);
                intent.putExtra(JPushInterface.EXTRA_TITLE, dVar.p);
                intent.putExtra(JPushInterface.EXTRA_EXTRA, dVar.q);
                intent.putExtra(JPushInterface.EXTRA_MSG_ID, dVar.d);
                if (JPushConstants.SDK_VERSION_CODE >= 387) {
                    intent.putExtra(JPushInterface.EXTRA_TYPE_PLATFORM, dVar.ai);
                }
                intent.addCategory(dVar.b);
                intent.setPackage(context.getPackageName());
                Locale locale = Locale.ENGLISH;
                context.sendBroadcast(intent, String.format(locale, "%s.permission.JPUSH_MESSAGE", dVar.b));
                Logger.i("MessageHelper", "Send broadcast to app: ".concat(String.format(locale, "%s.permission.JPUSH_MESSAGE", dVar.b)));
            } else {
                Intent intent2 = new Intent(context, Class.forName(messageReceiverClass));
                intent2.setAction(cn.jpush.android.ad.b.e(context, "custom_msg"));
                intent2.putExtra(JThirdPlatFormInterface.KEY_DATA, dVar.i);
                intent2.putExtra("msgid", dVar.d);
                intent2.putExtra("appId", dVar.b);
                intent2.putExtra("senderId", dVar.c);
                intent2.putExtra(JThirdPlatFormInterface.KEY_PLATFORM, dVar.ai);
                intent2.putExtra("_j_data_", dVar.g);
                if (JPushConstants.getPushMessageReceiver(context) != null) {
                    JPushConstants.getPushMessageReceiver(context).onMessage(context, a(intent2));
                } else {
                    cn.jpush.android.helper.b.a(context, intent2);
                }
            }
            byte b = dVar.ai;
            String str = dVar.d;
            if (b != 0) {
                cn.jpush.android.helper.d.a(str, "", b, 1106L, context);
            } else {
                cn.jpush.android.helper.d.a(str, 1106L, context);
            }
        } catch (Throwable th) {
            Logger.e("MessageHelper", "sendBroadcastToApp error:" + th.getMessage());
        }
    }

    private static cn.jpush.android.b.b a(d dVar) {
        try {
            cn.jpush.android.b.b bVarA = cn.jpush.android.b.b.a(new JSONObject(dVar.i).optJSONObject("geofence"));
            if (bVarA == null) {
                return null;
            }
            bVarA.t = dVar;
            return bVarA;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void a(Context context, int i, long j, long j2, String str) {
        JCoreHelper.sendData(context, JPushConstants.SDK_TYPE, 4, 3, j2, cn.jpush.android.z.b.a(0, (byte) i, j, str));
        try {
            int iOptInt = new JSONObject(str).optInt("data_msgtype");
            Logger.d("MessageHelper", " data_msgtype=" + iOptInt);
            if (1 == iOptInt || 3 == iOptInt || 5 == iOptInt) {
                cn.jpush.android.helper.d.a(j + "", 1108L, context);
                return;
            }
            if (32 == iOptInt) {
                cn.jpush.android.helper.d.a(context, j + "", 1000L, 4);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, int i, String str, String str2, String str3, long j, byte b) {
        if (!str2.equals(context.getPackageName())) {
            Logger.e("MessageHelper", "msg appId is not mine pkgname,appid:" + str2 + ",pkgname:" + context.getPackageName());
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            sb.append("");
            cn.jpush.android.helper.d.a(sb.toString(), 1706L, context);
            return;
        }
        Logger.d("MessageHelper", "action:receivedPushMessage msgId = " + j);
        d dVarA = d.a(str, str2, str3, j);
        if (dVarA == null) {
            cn.jpush.android.helper.d.a(j + "", 1707L, context);
            return;
        }
        dVarA.a = i;
        if (a(i, dVarA)) {
            Logger.d("MessageHelper", "ssp notification, msgType: " + i);
            cn.jpush.android.helper.d.a(j + "", 1708L, context);
            return;
        }
        if (c.a(context, dVarA.a())) {
            cn.jpush.android.helper.d.a(j + "", 1709L, context);
            return;
        }
        if (cn.jpush.android.x.d.a(context, dVarA.d, dVarA.h, i)) {
            cn.jpush.android.helper.d.a(j + "", 1710L, context);
            return;
        }
        if (b != 0) {
            dVarA.ai = b;
        }
        dVarA.a = i;
        cn.jpush.android.b.b bVarA = a(dVarA);
        if (bVarA != null && !TextUtils.isEmpty(bVarA.a)) {
            cn.jpush.android.b.d.a().a(bVarA);
            return;
        }
        if (i == 115) {
            cn.jpush.android.q.a.a().a(context, d.a(dVarA), dVarA.d);
            return;
        }
        if (!a(i) || !a(i, context)) {
            a(context, dVarA);
            return;
        }
        a(context, dVarA, i);
        cn.jpush.android.helper.d.a(j + "", 1712L, context);
    }

    public static void a(Context context, d dVar) {
        int i;
        Logger.d("MessageHelper", "processBasicEntity type:" + dVar.f);
        if (dVar.k) {
            i = dVar.j == 4 ? 3 : 1;
        } else {
            i = 2;
        }
        dVar.f = i;
        if ((i & 2) != 0) {
            Logger.d("MessageHelper", "processBasicEntity user-defined message.");
            if (TextUtils.isEmpty(dVar.n) && TextUtils.isEmpty(dVar.q)) {
                Logger.ww("MessageHelper", "no message or extra send to user");
            } else {
                b(context, dVar);
            }
        }
        if ((dVar.f & 1) != 0) {
            Logger.d("MessageHelper", "processBasicEntity notification");
            if (cn.jpush.android.cache.a.d(context)) {
                Logger.i("MessageHelper", "Service is stoped, give up all the message");
                cn.jpush.android.helper.d.a(dVar.d, 1711L, context);
                return;
            }
            dVar.a(context);
            boolean zB = cn.jpush.android.x.b.b(context);
            String str = dVar.d;
            if (zB) {
                cn.jpush.android.x.d.b(context, str);
                cn.jpush.android.x.b.a(context, dVar);
            } else {
                cn.jpush.android.helper.d.a(str, 986L, context);
                Logger.ii("MessageHelper", "push is invalidPushTime，Intercept the message");
            }
        }
    }

    private static void a(Context context, d dVar, int i) {
        d dVarA = d.a(context, dVar);
        if (dVarA == null) {
            Logger.ee("MessageHelper", "msgType:" + i + " inapp message pushEntity: " + dVar);
            return;
        }
        Logger.dd("MessageHelper", "msgType:" + i + " inapp message received");
        dVarA.a = i;
        dVarA.az = i;
        cn.jpush.android.q.a.a().a(context, dVar, dVar.d);
    }

    public static CustomMessage a(Intent intent) {
        CustomMessage customMessage = null;
        try {
            String stringExtra = intent.getStringExtra("msgid");
            CustomMessage customMessage2 = new CustomMessage();
            try {
                customMessage2.messageId = stringExtra;
                customMessage2.appId = intent.getStringExtra("appId");
                customMessage2.senderId = intent.getStringExtra("senderId");
                String stringExtra2 = intent.getStringExtra(JThirdPlatFormInterface.KEY_DATA);
                if (stringExtra2 != null) {
                    JSONObject jSONObject = new JSONObject(stringExtra2);
                    customMessage2.message = jSONObject.optString("message", "");
                    customMessage2.contentType = jSONObject.optString("content_type", "");
                    customMessage2.title = jSONObject.optString("title", "");
                    customMessage2.extra = jSONObject.optString("extras", "");
                }
                if (JPushConstants.SDK_VERSION_CODE >= 387) {
                    customMessage2.platform = intent.getByteExtra(JThirdPlatFormInterface.KEY_PLATFORM, (byte) 0);
                }
                d.a(stringExtra, intent.getStringExtra("_j_data_"));
                return customMessage2;
            } catch (Throwable th) {
                th = th;
                customMessage = customMessage2;
                Logger.w("MessageHelper", "processMessage failed:" + th.getMessage());
                return customMessage;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean a(int i) {
        return i == 104 || i == 103;
    }

    private static boolean a(int i, Context context) {
        if (i == 104) {
            return 1 != cn.jpush.android.x.b.d(context);
        }
        return i == 103;
    }

    public static boolean a(int i, d dVar) {
        String strOptString = "";
        if (dVar == null || i != 0) {
            return false;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(dVar.i).optJSONObject("m_content");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("n_source", "");
            }
        } catch (Throwable unused) {
        }
        return TextUtils.equals(strOptString, "ssp");
    }
}
