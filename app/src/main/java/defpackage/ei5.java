package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.gson.Gson;
import io.netty.handler.codec.http.HttpHeaders$Values;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.bitdynamic.bitdynamicapp.model.XunfeiKeyModel;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ei5 {
    public static String a = "https://itrans.xf-yun.com/v1/its";
    public static String b;
    public static String c;
    public static String d;
    public static final Gson e = new Gson();

    public final String a(String str, String str2, String str3) {
        return "{    \"header\": {        \"app_id\": \"" + b + "\",        \"status\": 3    },    \"parameter\": {        \"its\": {            \"from\": \"" + str + "\",            \"to\": \"" + str2 + "\",            \"result\": {}        }    },    \"payload\": {        \"input_data\": {            \"encoding\": \"utf8\",            \"status\": 3,            \"text\": \"" + Base64.getEncoder().encodeToString(str3.getBytes(StandardCharsets.UTF_8)) + "\"        }    }}";
    }

    public String b() {
        try {
            URL url = new URL(a);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            String str = simpleDateFormat.format(new Date());
            String host = url.getHost();
            Charset charsetForName = Charset.forName("UTF-8");
            Mac mac = Mac.getInstance("hmacsha256");
            mac.init(new SecretKeySpec(c.getBytes(charsetForName), "hmacsha256"));
            return String.format("%s?authorization=%s&host=%s&date=%s", a, URLEncoder.encode(Base64.getEncoder().encodeToString(String.format("api_key=\"%s\", algorithm=\"%s\", headers=\"%s\", signature=\"%s\"", d, "hmac-sha256", "host date request-line", Base64.getEncoder().encodeToString(mac.doFinal(("host: " + host + "\ndate: " + str + "\nPOST " + url.getPath() + " HTTP/1.1").getBytes(charsetForName)))).getBytes(charsetForName))), URLEncoder.encode(host), URLEncoder.encode(str));
        } catch (Exception e2) {
            q84.a("assemble requestUrl error:", e2.getMessage());
            return null;
        }
    }

    public String c(String str, String str2, String str3) {
        try {
            String strE = e(str);
            String strE2 = e(str2);
            if ("cn".equals(strE)) {
                return i(strE, strE2, str3);
            }
            if ("cn".equals(strE2)) {
                return i(strE, strE2, str3);
            }
            String strI = i(strE, "cn", str3);
            return strI != null ? i("cn", strE2, strI) : str3;
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            return str3;
        }
    }

    public String d(String str) {
        JSONObject jSONObject;
        try {
            JSONObject jSONObjectG = g(str);
            if (jSONObjectG == null || (jSONObject = jSONObjectG.getJSONObject("trans_result")) == null) {
                return null;
            }
            return jSONObject.getString("dst");
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public final String e(String str) {
        if ("pt-pt".equals(str)) {
            return "pt";
        }
        return "fil".equals(str) ? "tl" : str;
    }

    public void f() {
        XunfeiKeyModel xunfeiKeyModel = fy1.x;
        if (xunfeiKeyModel != null) {
            b = xunfeiKeyModel.getAppId();
            c = fy1.x.getApiSecret();
            d = fy1.x.getApiKey();
        }
    }

    public JSONObject g(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            JSONObject object = JSON.parseObject(str);
            JSONObject jSONObject3 = object.getJSONObject("header");
            if (jSONObject3 == null || jSONObject3.getIntValue("code") != 0 || (jSONObject = object.getJSONObject("payload")) == null || (jSONObject2 = jSONObject.getJSONObject("result")) == null) {
                return null;
            }
            String string = jSONObject2.getString("text");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return JSON.parseObject(new String(Base64.getDecoder().decode(string), "UTF-8"));
        } catch (Exception e2) {
            e2.toString();
            e2.printStackTrace();
            return null;
        }
    }

    public final String h(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return sb.toString();
            }
            sb.append(new String(bArr, 0, i, "utf-8"));
        }
    }

    public String i(String str, String str2, String str3) throws Exception {
        if (d == null || b == null || c == null) {
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(b()).openConnection();
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Content-type", HttpHeaders$Values.APPLICATION_JSON);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(a(str, str2, str3).getBytes());
        outputStream.flush();
        try {
            return d(h(httpURLConnection.getInputStream()));
        } catch (Exception unused) {
            InputStream errorStream = httpURLConnection.getErrorStream();
            throw new Exception("make request error:code is " + httpURLConnection.getResponseMessage() + h(errorStream));
        }
    }
}
