package cn.jiguang.aj;

import android.content.Context;
import android.os.Build$VERSION;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.av.n;
import cn.jiguang.av.t;
import cn.jiguang.av.v;
import cn.jiguang.internal.JConstants;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jiguang.v.l$b;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.bluetrum.devicemanager.cmd.Command;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import org.repackage.com.miui.deviceid.BuildConfig;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i {
    public static final String a;
    public static final String b;
    public static final String c;
    private static final String d;
    private static final String e;
    private static AtomicBoolean f;
    private static AtomicBoolean g;
    private static AtomicBoolean h;
    private static LinkedList<String> i;

    static {
        String strB = cn.jiguang.av.k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 69, Command.COMMAND_FIND_DEVICE, 109, 33, Command.COMMAND_FACTORY_RESET, 84, Command.INFO_ALL_EQ_SETTINGS, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120, 62, 83, 90, Command.COMMAND_BASS_ENGINE, 106, Command.COMMAND_LED_MODE, Command.COMMAND_FACTORY_RESET, 86, 68, Command.COMMAND_BLUETOOTH_NAME, 109, Command.COMMAND_AUTO_SHUTDOWN, Command.COMMAND_DEVICE_INFO, 8, 24, Command.COMMAND_FIND_DEVICE, Command.COMMAND_OPUS_STATE, 115, Command.COMMAND_NOTIFY, 2});
        d = strB;
        String strB2 = cn.jiguang.av.k.b(new byte[]{96, 98, 101, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 83, Command.COMMAND_AUTO_SHUTDOWN, Command.COMMAND_DEVICE_INFO, 57, 114, 85, Command.INFO_ANC_GAIN_NUM, 124, Command.COMMAND_GESTURE_DISABLED, Command.COMMAND_AUTO_SHUTDOWN, 117, 5, Command.INFO_IS_TWS, 112, 120, 96, Command.COMMAND_DEVICE_INFO, 30, 74, 105, 125, 101, 121, 30, 67, 119, Command.COMMAND_DEVICE_INFO, 117, 107, Command.INFO_BASS_ENGINE_VALUE, 66, 33, 61, 112, 117, 4, 69, Command.COMMAND_ANC_MODE, 62, Command.COMMAND_LED_MODE, Command.COMMAND_LANGUAGE, 3, Command.INFO_ANC_GAIN_NUM, 124, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_FACTORY_RESET});
        e = strB2;
        f = new AtomicBoolean(false);
        g = new AtomicBoolean(false);
        h = new AtomicBoolean(false);
        i = new LinkedList<>();
        a = cn.jiguang.av.k.b(new byte[]{33, 0, Command.INFO_FW_CHECKSUM, Command.COMMAND_LANGUAGE, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_IN_EAR_DETECT, 33, 0, Command.INFO_FW_CHECKSUM, Command.COMMAND_LANGUAGE, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_IN_EAR_DETECT, 33, 0, Command.INFO_FW_CHECKSUM, Command.COMMAND_LANGUAGE});
        i.clear();
        i.add(strB);
        i.add(strB2);
        b = cn.jiguang.av.k.b(new byte[]{109, 80, 79, 112, 92, 113, Command.INFO_FW_CHECKSUM, 94, 75, 69, 96, 119, 115, 80, 106, Command.COMMAND_WORK_MODE, 85, 97, 101, 91, 73, 71, 68, 113, 97, Command.COMMAND_BLUETOOTH_NAME, 79, 88, 80, 116, 99, 91, 97, 71, 90, 114, 71, 72, 75, 81, 89, 94, 111, 83, 98, 112, 32, 73, 100, Command.COMMAND_LED_MODE, 91, 89, 70, 68, Command.INFO_FW_CHECKSUM, 110, Command.COMMAND_RECORD_STATE, 103, Command.COMMAND_FACTORY_RESET, 106, 81, 92, 90, 61, 71, 125, 111, 77, 66, Command.COMMAND_CLEAR_PAIR_RECORD, 126, 96, 72, 50, Command.COMMAND_TRANSPARENCY_GAIN, 66, 95, 87, 119, 33, 95, 102, 73, 71, 99, 114, 100, 69, 93, 72, 102, 93, 69, 34, Command.COMMAND_DEVICE_INFO, 85, 104, 78, 114, 66, Command.COMMAND_AUTO_SHUTDOWN, 100, 118, Command.COMMAND_BLUETOOTH_NAME, 62, 113, 75, 0, 97, Command.COMMAND_CLEAR_PAIR_RECORD, 112, 66, 95, 102, 104, 82, 80, 34, 107, 113, 119, Command.COMMAND_CLEAR_PAIR_RECORD, 58, Command.COMMAND_DEVICE_INFO, 123, 86, 66, Command.COMMAND_CLEAR_PAIR_RECORD, 121, 108, 125, 90, 116, 111, 127, 108, 92, 5, 99, 97, 105, Command.COMMAND_AUTO_SHUTDOWN, 127, 2, Command.INFO_TRANSPARENCY_GAIN_NUM, Command.COMMAND_BLUETOOTH_NAME, Command.COMMAND_LE_AUDIO_BIS_SELECT, 125, 68, 8, 104, 95, Command.COMMAND_DEVICE_INFO, 83, 85, 69, Command.INFO_FW_CHECKSUM, Command.COMMAND_BLUETOOTH_NAME, 113, 103, 68, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 119, 90, 123, 88, 73, 67, Command.INFO_AUTO_ANSWER, 115, 89, 82, Command.COMMAND_WORK_MODE, 98, 18, 126, 98, 81, 84, 2, Command.INFO_FW_CHECKSUM, Command.COMMAND_FIND_DEVICE, 68, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, Command.COMMAND_LANGUAGE, 7, 70, 91, 97, 96, 124, 86, 81, Command.COMMAND_LANGUAGE, 101, 110, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 70, 105, 75, Command.COMMAND_TRANSPARENCY_GAIN, 34, 68, 84, 107, 127, 57, Command.COMMAND_IN_EAR_DETECT, 72, 97, 105, 93, 73, 71, 80, 114});
        c = cn.jiguang.av.k.b(new byte[]{89, 93, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 122, 91, 94, 80, 2, Command.INFO_ALL_EQ_SETTINGS, Command.COMMAND_CLEAR_PAIR_RECORD});
    }

    private static boolean a(HttpRequest httpRequest, Context context, byte[] bArr, String str) {
        httpRequest.setConnectTimeout(30000);
        httpRequest.setReadTimeout(30000);
        httpRequest.setDoOutPut(true);
        httpRequest.setDoInPut(true);
        httpRequest.setUseCaches(false);
        httpRequest.setHaveRspData(true);
        httpRequest.setRspDatazip(true);
        httpRequest.setNeedErrorInput(true);
        String strEncodeToString = Base64.encodeToString(t.a(bArr, str, a, true), 2);
        httpRequest.setBody(strEncodeToString);
        httpRequest.setRequestProperty("Content-Length", String.valueOf(strEncodeToString.length()));
        httpRequest.setNeedRetryIfHttpsFailed(true);
        httpRequest.setRequestProperty("Accept-Encoding", "gzip");
        httpRequest.setRequestProperty("Charset", "UTF-8");
        httpRequest.setRequestProperty("x-jg-version", BuildConfig.f);
        String str2 = System.currentTimeMillis() + "";
        httpRequest.setRequestProperty("x-jg-timestamp", str2);
        String strE = cn.jiguang.d.a.e(context);
        String strA = a(str);
        if (strA == null) {
            cn.jiguang.w.f.c("SentryEntryHelper", "authForSentryEntry is null");
            return false;
        }
        String str3 = "Basic " + Base64.encodeToString((strE + ":" + strA).getBytes(), 2);
        httpRequest.setRequestProperty("Authorization", str3);
        httpRequest.setRequestProperty("x-jg-sign", a(v.d(strE + str2), str3 + str2 + BuildConfig.f + strEncodeToString));
        return true;
    }

    public static JSONObject b(Context context) {
        g.set(false);
        try {
            if (n.a()) {
                String strA = cn.jiguang.v.a.a(context);
                if (!TextUtils.isEmpty(strA)) {
                    v.a(context, i);
                    for (String str : i) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
                        jSONObject.put("app_key", strA);
                        jSONObject.put("core_sdk_ver", cn.jiguang.a.a.c);
                        jSONObject.put("os_ver", Integer.toString(Build$VERSION.SDK_INT));
                        String strS = cn.jiguang.av.a.a().s(context);
                        if (TextUtils.isEmpty(strS)) {
                            strS = "";
                        }
                        jSONObject.put("brand", strS);
                        String string = jSONObject.toString();
                        cn.jiguang.w.f.c("SentryEntryHelper", "url:" + str + ", param json:" + string);
                        try {
                            byte[] bytes = string.getBytes("UTF-8");
                            HttpRequest httpRequest = new HttpRequest(str);
                            httpRequest.setRequestProperty("Content-Type", "application/json");
                            httpRequest.setRequestProperty("Accept", "application/json");
                            httpRequest.setRequestProperty("X-Http-Platform", "android");
                            httpRequest.setRequestProperty("X-Http-Appkey", strA);
                            httpRequest.setRequestProperty("Charset", "UTF-8");
                            String strSubstring = t.a(t.a()).substring(0, 16);
                            if (a(httpRequest, context, bytes, strSubstring)) {
                                HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                                int responseCode = httpResponseHttpPost.getResponseCode();
                                cn.jiguang.w.f.c("SentryEntryHelper", "responseCode:" + responseCode);
                                String responseBody = httpResponseHttpPost.getResponseBody();
                                cn.jiguang.w.f.c("SentryEntryHelper", "responseBody:" + responseBody);
                                if (200 == responseCode && !TextUtils.isEmpty(responseBody)) {
                                    JSONObject jSONObject2 = new JSONObject(responseBody);
                                    String strOptString = jSONObject2.optString(JThirdPlatFormInterface.KEY_DATA, null);
                                    if (jSONObject2.has(JThirdPlatFormInterface.KEY_CODE) && jSONObject2.getInt(JThirdPlatFormInterface.KEY_CODE) == 0 && !TextUtils.isEmpty(strOptString)) {
                                        String str2 = new String(t.a(strOptString, strSubstring, a), "UTF-8");
                                        cn.jiguang.w.f.c("SentryEntryHelper", "request sentry sample success, decrypt data:" + str2);
                                        JSONObject jSONObject3 = new JSONObject(str2);
                                        g.set(true);
                                        return jSONObject3;
                                    }
                                }
                            } else {
                                cn.jiguang.w.f.c("SentryEntryHelper", "configRequestReport is false");
                            }
                        } catch (Throwable th) {
                            cn.jiguang.w.f.l("SentryEntryHelper", "Throwable UnsupportedEncodingException - " + th.getMessage());
                        }
                    }
                    return null;
                }
                cn.jiguang.w.f.i("SentryEntryHelper", "request sentry sample failed because can't get appKey");
            }
            g.set(true);
            return null;
        } catch (Throwable th2) {
            try {
                cn.jiguang.w.f.i("SentryEntryHelper", "sentry sample error is " + th2.getMessage());
            } finally {
                g.set(true);
            }
        }
    }

    public static void c(Context context) {
        if (context == null) {
            cn.jiguang.w.f.i("SentryEntryHelper", "updateImmediately failed: ".concat(context == null ? "context is null" : "Sentry feature is disabled"));
            return;
        }
        if (!e(context)) {
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aP().a(0L)});
            cn.jiguang.w.f.c("SentryEntryHelper", "Reset sentry config last request time");
        }
        a(context);
    }

    public static /* synthetic */ void d(Context context) {
        f(context);
    }

    private static boolean e(Context context) {
        if (context == null) {
            cn.jiguang.w.f.i("SentryEntryHelper", "isTimeToUpdate failed: context is null");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aP())).longValue();
        cn.jiguang.w.f.c("SentryEntryHelper", "currentTime is : " + jCurrentTimeMillis + ", lastTime is : " + jLongValue);
        return jCurrentTimeMillis - jLongValue > JConstants.DAY;
    }

    private static void f(Context context) {
        if (a()) {
            h.a().a(context);
            b.a(context);
        }
        h.a().b();
    }

    public static /* synthetic */ AtomicBoolean d() {
        return f;
    }

    public static /* synthetic */ AtomicBoolean c() {
        return g;
    }

    public static String a(String str, String str2) {
        try {
            String str3 = c;
            Mac mac = Mac.getInstance(str3);
            Charset charset = StandardCharsets.UTF_8;
            mac.init(new SecretKeySpec(str.getBytes(charset), str3));
            return v.b(mac.doFinal(str2.getBytes(charset))).toLowerCase();
        } catch (Throwable th) {
            cn.jiguang.w.f.l("SentryEntryHelper", "HMAC failed:" + th);
            return "";
        }
    }

    public static void a(Context context) {
        if (e(context)) {
            b(context, true);
        } else {
            f.set(((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aQ())).booleanValue());
            f(context);
            cn.jiguang.al.d.a().a(context);
        }
        cn.jiguang.al.b.a().a(context);
        cn.jiguang.al.c.a().a(true);
    }

    public static /* synthetic */ void a(Context context, boolean z) {
        b(context, z);
    }

    public static boolean a() {
        Context contextA;
        if (h.compareAndSet(false, true) && (contextA = cn.jiguang.av.c.a()) != null) {
            boolean zBooleanValue = ((Boolean) cn.jiguang.e.b.a(contextA, cn.jiguang.e.a.aQ())).booleanValue();
            f.set(zBooleanValue);
            cn.jiguang.w.f.c("SentryEntryHelper", "isSentrySample value: " + zBooleanValue);
        }
        return f.get();
    }

    public static String a(String str) {
        try {
            return t.b(str, b, t.f);
        } catch (Throwable th) {
            cn.jiguang.w.f.l("SentryEntryHelper", "basic authorization encode failed:" + th);
            return null;
        }
    }

    public static Integer b() {
        return null;
    }

    private static void b(Context context, boolean z) {
        if (l$b.a(context, z, System.currentTimeMillis(), ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aP())).longValue(), JConstants.DAY, "sentry", new i$1(context))) {
            return;
        }
        cn.jiguang.au.d.a("FUTURE_TASK", new i$2(context));
    }
}
