package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import io.netty.handler.codec.http.HttpHeaders$Values;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import java.util.Objects;
import okhttp3.FormBody$Builder;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class os3 {
    public static String a = "";
    public static String b = "";
    public static OkHttpClient c = new OkHttpClient$Builder().build();

    public static /* synthetic */ void a(String str) {
        r05.g(str);
    }

    public static void b(Request$Builder request$Builder, Map map, String str) {
        if (map == null) {
            return;
        }
        FormBody$Builder formBody$Builder = new FormBody$Builder(StandardCharsets.UTF_8);
        for (String str2 : map.keySet()) {
            String[] strArr = (String[]) map.get(str2);
            if (strArr != null) {
                for (String str3 : strArr) {
                    formBody$Builder.add(str2, str3);
                }
            }
        }
        request$Builder.method(str, formBody$Builder.build());
    }

    public static void c(Request$Builder request$Builder, Map map) {
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            String[] strArr = (String[]) map.get(str);
            if (strArr != null) {
                for (String str2 : strArr) {
                    request$Builder.addHeader(str, str2);
                }
            }
        }
    }

    public static Map d(ByteArrayOutputStream byteArrayOutputStream, cj2 cj2Var, cj2 cj2Var2) throws IOException {
        if (cj2Var == null) {
            cj2Var = gj2.l;
        }
        String speechCode = cj2Var.getSpeechCode();
        String translateCode = cj2Var2 == null ? gj2.m.getTranslateCode() : cj2Var2.getTranslateCode();
        String strEncodeToString = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
        byteArrayOutputStream.close();
        return new os3$a(strEncodeToString, speechCode, translateCode, "1", "1");
    }

    public static byte[] e(String str, Map map, Map map2, String str2) {
        Request$Builder request$BuilderUrl = new Request$Builder().url(str);
        c(request$BuilderUrl, map);
        b(request$BuilderUrl, map2, "POST");
        return g(request$BuilderUrl.build(), str2);
    }

    public static String f(Activity activity, ByteArrayOutputStream byteArrayOutputStream, cj2 cj2Var, cj2 cj2Var2) {
        JSONObject object;
        try {
            Map mapD = d(byteArrayOutputStream, cj2Var, cj2Var2);
            zh.a(a, b, mapD);
            byte[] bArrE = e("https://openapi.youdao.com/ocrtransapi", null, mapD, HttpHeaders$Values.APPLICATION_JSON);
            if (bArrE != null && (object = JSON.parseObject(new String(bArrE, StandardCharsets.UTF_8))) != null) {
                int intValue = object.getIntValue("errorCode");
                if (intValue == 0) {
                    String string = object.getString("render_image");
                    if (!TextUtils.isEmpty(string)) {
                        return h(new File(activity.getExternalCacheDir(), String.format("temp/images/render_image_%d.png", Long.valueOf(System.currentTimeMillis()))).getAbsolutePath(), string);
                    }
                    i("Invalid render image");
                } else {
                    i("errorCode: " + intValue);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static byte[] g(Request request, String str) {
        Objects.requireNonNull(request, "okHttp request is null");
        try {
            Response responseExecute = c.newCall(request).execute();
            try {
                responseExecute.code();
                if (responseExecute.code() == 200) {
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody != null) {
                        byte[] bArrBytes = responseBodyBody.bytes();
                        responseExecute.close();
                        return bArrBytes;
                    }
                } else {
                    i("request failed, http code: " + responseExecute.code());
                    responseExecute.code();
                }
                responseExecute.close();
                return null;
            } catch (Throwable th) {
                if (responseExecute != null) {
                    try {
                        responseExecute.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            e.getMessage();
            return null;
        }
    }

    public static String h(String str, String str2) throws IOException {
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (!file.exists()) {
            file.createNewFile();
        }
        byte[] bArrDecode = Base64.getDecoder().decode(str2);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(bArrDecode);
        fileOutputStream.close();
        return str;
    }

    public static void i(String str) {
        try {
            new Handler(Looper.getMainLooper()).post(new ns3(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
