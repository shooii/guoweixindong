package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import io.netty.handler.codec.http.HttpHeaders$Values;
import java.io.File;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Headers$Builder;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.MultipartBody$Builder;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class m42 {
    public static String V = "https://console.bitdynamic.net/prod-api/";
    public final OkHttpClient U;
    public final String a = "resource/user/sendCode";
    public final String b = "auth/loginOrRegister";
    public final String c = "bitdynamic/user/getUserInfo";
    public final String d = "bitdynamic/user/sendPackageUsage";
    public final String e = "auth/cancelAccount";
    public final String f = "auth/logout";
    public final String g = "bitdynamic/user/queryUserDeviceBindInfo";
    public final String h = "bitdynamic/user/queryUserDeviceBindInfoList";
    public final String i = "bitdynamic/user/delUserDeviceBindInfo";
    public final String j = "system/version/upgrade";
    public final String k = "bitdynamic/voice/play/";
    public final String l = "bitdynamic/user/qrcode";
    public final String m = "bitdynamic/user/jwt";
    public final String n = "bitdynamic/voice/selectAdvertisingInfo";
    public final String o = "bitdynamic/user/report";
    public final String p = "bitdynamic/voice/pageListByFaq";
    public final String q = "bitdynamic/user/getNodeRangeService";
    public final String r = "bitdynamic/voice/appCategorys";
    public final String s = "bitdynamic/call/v1/translate";
    public final String t = "resource/user/sendFullCode";
    public final String u = "auth/appLogin";
    public final String v = "bitdynamic/common/v1/getSimpleshares";
    public final String w = "bitdynamic/common/v1/submit/feedback";
    public final String x = "bitdynamic/common/tickets/pageList";
    public final String y = "bitdynamic/common/tickets/pageListV2";
    public final String z = "bitdynamic/common/tickets/save";
    public final String A = "bitdynamic/common/tickets/";
    public final String B = "resource/oss/upload";
    public final String C = "bitdynamic/user/reportJgId/";
    public final String D = "bitdynamic/common/queryMessageByBatchId/";
    public final String E = "bitdynamic/common/queryMessageListByUserId";
    public final String F = "bitdynamic/common/allRead";
    public final String G = "bitdynamic/im/getUserToken/2/";
    public final String H = "bitdynamic/im/searchUser";
    public final String I = "bitdynamic/user/edit";
    public final String J = "bitdynamic/common/defalutFaces";
    public final String K = "bitdynamic/user/sendFriendMail/en_US/";
    public final String L = "bitdynamic/user/friendShare";
    public final String M = "bitdynamic/user/friendRecommend";
    public final String N = "bitdynamic/order/extension/submit";
    public final String O = "bitdynamic/order/extension/list";
    public final String P = "bitdynamic/adEvent/report";
    public final String Q = "bitdynamic/interpretation/save";
    public final String R = "bitdynamic/voice/allList";
    public final String S = "resource/user/sendEmailCode";
    public final String T = "bitdynamic/aiModelConfig/list";

    public m42() {
        OkHttpClient$Builder okHttpClient$Builder = new OkHttpClient$Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.U = okHttpClient$Builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).protocols(Collections.singletonList(Protocol.HTTP_1_1)).build();
    }

    public static /* bridge */ /* synthetic */ void a(m42 m42Var, String str) {
        m42Var.w(str);
    }

    public static byte[] k(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (bArr2.length != 16 && bArr2.length != 24 && bArr2.length != 32) {
            xm5.a("Invalid AES key length (must be 16/24/32 bytes)");
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
        cipher.init(2, secretKeySpec);
        return cipher.doFinal(bArr);
    }

    public String A(String str, String str2) {
        String strC = pw3.c();
        if (TextUtils.isEmpty(strC)) {
            return null;
        }
        return V + "bitdynamic/voice/play/" + str + "/" + str2 + "?token=" + strC;
    }

    public void B(String str, String str2, String str3, String str4, String str5, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (str4 != null && !str4.isEmpty()) {
                jSONObject.put("deviceName", str4);
            }
            if (str != null && !str.isEmpty()) {
                jSONObject.put("cid", str);
            }
            if (str2 != null && !str2.isEmpty()) {
                jSONObject.put("bid", str2);
            }
            if (str3 != null && !str3.isEmpty()) {
                jSONObject.put("pid", str3);
            }
            jSONObject.put("deviceMac", str5);
            jSONObject.toString();
            Request requestI = i("bitdynamic/user/queryUserDeviceBindInfo", jSONObject.toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void C(Callback callback) {
        try {
            Request requestI = i("bitdynamic/user/queryUserDeviceBindInfoList", new JSONObject().toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void D(String str, Callback callback) {
        try {
            Request requestH = h("bitdynamic/common/queryMessageByBatchId/" + str);
            if (requestH == null) {
                return;
            }
            this.U.newCall(requestH).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void E(String str, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str);
            jSONObject.put("pageSize", 200);
            jSONObject.put("pageNum", 1);
            jSONObject.put("isAsc", "0");
            if (!"0".equals(str)) {
                jSONObject.put("ltOrGt", "1");
            }
            Request requestI = i("bitdynamic/common/tickets/pageListV2", jSONObject.toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void F(Callback callback) {
        try {
            Request requestI = i("bitdynamic/voice/allList", new JSONObject().toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void G(int i, String str, String str2, Callback callback) {
        try {
            JSONArray jSONArray = new JSONArray();
            com.alibaba.fastjson.JSONObject jSONObject = new com.alibaba.fastjson.JSONObject();
            jSONObject.put("durationSeconds", Integer.valueOf(i));
            jSONObject.put("topic", str);
            jSONObject.put("sourceLanguage", str2);
            jSONArray.add(jSONObject);
            Request requestI = i("bitdynamic/interpretation/save", jSONArray.toJSONString());
            if (requestI == null) {
                return;
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public void H(String str) {
        try {
            Request requestH = h("bitdynamic/user/reportJgId/" + str);
            if (requestH == null) {
                return;
            }
            this.U.newCall(requestH).enqueue(new m42$f(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void I() {
        try {
            u(new m42$c(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void J(String str, Callback callback) {
        try {
            if (fy1.f == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceName", fy1.f.getName());
            jSONObject.put("deviceMac", fy1.f.getAddress());
            jSONObject.put("qrcode", str);
            jSONObject.toString();
            Request requestI = i("bitdynamic/user/qrcode", jSONObject.toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void K(Callback callback) {
        try {
            Request requestI = i("bitdynamic/voice/selectAdvertisingInfo", new JSONObject().toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void L(String str, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("accountNo", str);
            this.U.newCall(g("resource/user/sendEmailCode", jSONObject.toString())).enqueue(callback);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void M(String str, String str2, int i, Callback callback) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("telephoneAreaCode", str);
            }
            jSONObject.put("accountNo", str2);
            jSONObject.put("accountType", i);
            jSONObject.put("captcha", "1234");
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.U.newCall(g("resource/user/sendFullCode", jSONObject.toString())).enqueue(callback);
    }

    public void N(int i, int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        if (i > 18800) {
            try {
                i = (i % 1000) + 18000;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        jSONObject.put("usedTranslateDuration", i);
        jSONObject.put("usedChatsNum", i2);
        if (i3 > 18800) {
            i3 = (i3 % 1000) + 18000;
        }
        jSONObject.put("useTranscriptionSpeechText", i3);
        Request requestI = i("bitdynamic/user/sendPackageUsage", jSONObject.toString());
        if (requestI == null) {
            return;
        }
        this.U.newCall(requestI).enqueue(new m42$b(this));
        new nw3().r();
    }

    public void O(int i, int i2, int i3, Callback callback) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("usedTranslateDuration", i);
            jSONObject.put("usedChatsNum", i2);
            jSONObject.put("useTranscriptionSpeechText", i3);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Request requestI = i("bitdynamic/user/sendPackageUsage", jSONObject.toString());
        if (requestI == null) {
            callback.onFailure(null, new IOException("access token loss"));
        }
        this.U.newCall(requestI).enqueue(callback);
    }

    public void P(PackageUsageModel packageUsageModel) {
        nw3 nw3Var;
        try {
            if (packageUsageModel == null) {
                w(packageUsageModel.getServiceType());
                nw3Var = new nw3();
            } else {
                try {
                    if (fy1.G == null || !Objects.equals(packageUsageModel.toString(), fy1.G.toString())) {
                        JSONObject jSONObject = new JSONObject();
                        packageUsageModel.toString();
                        int usedTranslateDuration = packageUsageModel.getUsedTranslateDuration();
                        if (usedTranslateDuration > 18800) {
                            usedTranslateDuration = (usedTranslateDuration % 1000) + 18000;
                        }
                        jSONObject.put("usedTranslateDuration", usedTranslateDuration);
                        jSONObject.put("usedChatsNum", packageUsageModel.getUsedChatsNum());
                        int useTranscriptionSpeechText = packageUsageModel.getUseTranscriptionSpeechText();
                        if (useTranscriptionSpeechText > 18800) {
                            useTranscriptionSpeechText = (useTranscriptionSpeechText % 1000) + 18000;
                        }
                        jSONObject.put("useTranscriptionSpeechText", useTranscriptionSpeechText);
                        String strB = gj2.n;
                        if (strB == null) {
                            strB = gj2.b();
                        }
                        jSONObject.put("appLanguage", strB);
                        String str = (String) DeviceInfoRepository.getInstance().getDeviceName().e();
                        if (str != null) {
                            jSONObject.put("deviceName", str);
                        }
                        jSONObject.put("rptTime", g85.a.format(new Date()));
                        if (packageUsageModel.getServiceType() != null) {
                            jSONObject.put("serviceType", packageUsageModel.getServiceType());
                            jSONObject.put("sourceLanguage", packageUsageModel.getSourceLanguage());
                            jSONObject.put("targetLanguage", packageUsageModel.getTargetLanguage());
                        }
                        Request requestI = i("bitdynamic/user/sendPackageUsage", jSONObject.toString());
                        if (requestI == null) {
                            w(packageUsageModel.getServiceType());
                            nw3Var = new nw3();
                        } else {
                            this.U.newCall(requestI).enqueue(new m42$a(this, packageUsageModel));
                            w(packageUsageModel.getServiceType());
                            nw3Var = new nw3();
                        }
                    } else {
                        w(packageUsageModel.getServiceType());
                        nw3Var = new nw3();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    w(packageUsageModel.getServiceType());
                    nw3Var = new nw3();
                }
            }
            nw3Var.r();
        } catch (Throwable th) {
            w(packageUsageModel.getServiceType());
            new nw3().r();
            throw th;
        }
    }

    public void Q(String str, String str2, int i, Callback callback) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("feedbackId", str);
            jSONObject.put("satisfaction", str2);
            jSONObject.put("starRating", i);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.U.newCall(i("bitdynamic/common/v1/submit/feedback", jSONObject.toString())).enqueue(callback);
    }

    public void R(File file, Callback callback) {
        String strC;
        try {
            if (file.exists() && (strC = pw3.c()) != null) {
                this.U.newCall(new Request$Builder().url(V + "resource/oss/upload").headers(f(strC)).post(new MultipartBody$Builder().setType(MultipartBody.FORM).addFormDataPart("file", file.getName(), RequestBody.create(file, MediaType.parse("image/jpeg"))).build()).build()).enqueue(callback);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void S(byte[] bArr, String str, String str2, Callback callback) {
        if (bArr == null) {
            return;
        }
        try {
            String strC = pw3.c();
            if (strC == null) {
                return;
            }
            if (str == null) {
                str = "image/jpeg";
            }
            this.U.newCall(new Request$Builder().url(V + "resource/oss/upload").headers(f(strC)).post(new MultipartBody$Builder().setType(MultipartBody.FORM).addFormDataPart("file", str2, RequestBody.create(bArr, MediaType.parse(str))).build()).build()).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void T(String str, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userRegion", str);
            Request requestI = i("bitdynamic/user/report", jSONObject.toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public void U(Callback callback) {
        try {
            String str = "system/version/upgrade?type=20&version=" + fy1.o;
            this.U.newCall(new Request$Builder().headers(f(null)).url(V + str).build()).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
        }
    }

    public void b(String str, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adId", str);
            jSONObject.put("eventType", i);
            Request requestI = i("bitdynamic/adEvent/report", jSONObject.toString());
            if (requestI == null) {
                return;
            }
            this.U.newCall(requestI).enqueue(new m42$g(this));
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public void c(Callback callback) {
        try {
            Request requestH = h("bitdynamic/common/allRead");
            if (requestH == null) {
                return;
            }
            this.U.newCall(requestH).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void d(String str, String str2, int i, String str3, Callback callback) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("telephoneAreaCode", str);
            }
            jSONObject.put("accountNo", str2);
            jSONObject.put("accountType", i);
            jSONObject.put("verificationCode", str3);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.U.newCall(g("auth/appLogin", jSONObject.toString())).enqueue(callback);
    }

    public final Request e(String str) {
        try {
            String strC = pw3.c();
            if (strC == null) {
                return null;
            }
            return new Request$Builder().url(V + str).headers(f(strC)).delete().build();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Headers f(String str) {
        String strB = gj2.n;
        if (strB == null) {
            strB = gj2.b();
        }
        Headers$Builder headers$BuilderAdd = new Headers$Builder().add("Content-Type", HttpHeaders$Values.APPLICATION_JSON).add("os-platform", "Android").add("app-version", fy1.o).add("content-language", strB);
        if (str != null) {
            headers$BuilderAdd.add("Authorization", "Bearer ".concat(str));
        }
        return headers$BuilderAdd.build();
    }

    public final Request g(String str, String str2) {
        return new Request$Builder().url(V + str).headers(f(null)).post(RequestBody.create(str2, MediaType.parse(HttpHeaders$Values.APPLICATION_JSON))).build();
    }

    public final Request h(String str) {
        String strC = pw3.c();
        if (strC == null) {
            return null;
        }
        return new Request$Builder().headers(f(strC)).url(V + str).get().build();
    }

    public final Request i(String str, String str2) {
        String strC = pw3.c();
        if (strC == null) {
            return null;
        }
        return new Request$Builder().url(V + str).headers(f(strC)).post(RequestBody.create(str2, MediaType.parse(HttpHeaders$Values.APPLICATION_JSON))).build();
    }

    public void j(Callback callback) {
        Request requestE = e("auth/cancelAccount");
        if (requestE == null) {
            callback.onFailure(null, new IOException("access token loss"));
        }
        this.U.newCall(requestE).enqueue(callback);
    }

    public void l(String str, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceMac", str);
            Request requestI = i("bitdynamic/user/delUserDeviceBindInfo", jSONObject.toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void m(String str, String str2, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "";
            }
            jSONObject.put("accountName", str);
            String strB = gj2.n;
            if (strB == null) {
                strB = gj2.b();
            }
            jSONObject.put("ex", strB);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("faceUrl", str2);
            jSONObject.toString();
            Request requestI = i("bitdynamic/user/edit", jSONObject.toString());
            if (requestI != null) {
                this.U.newCall(requestI).enqueue(callback);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void n() {
        Request requestH = h("bitdynamic/aiModelConfig/list");
        if (requestH != null) {
            this.U.newCall(requestH).enqueue(new m42$h(this));
        }
    }

    public void o() {
        Request requestI = i("bitdynamic/voice/appCategorys", new JSONObject().toString());
        if (requestI != null) {
            this.U.newCall(requestI).enqueue(new m42$e(this));
        }
    }

    public void p(Callback callback) {
        try {
            Request requestH = h("bitdynamic/common/defalutFaces");
            if (requestH == null) {
                return;
            }
            this.U.newCall(requestH).enqueue(callback);
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public void q(int i, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pageSize", 10);
            jSONObject.put("pageNum", i);
            Request requestI = i("bitdynamic/voice/pageListByFaq", jSONObject.toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void r(String str, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pageSize", 20);
            jSONObject.put("pageNum", 1);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("status", str);
            }
            Request requestI = i("bitdynamic/common/queryMessageListByUserId", jSONObject.toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void s() {
        Request requestI = i("bitdynamic/user/getNodeRangeService", new JSONObject().toString());
        if (requestI != null) {
            this.U.newCall(requestI).enqueue(new m42$d(this));
        }
    }

    public void t(Callback callback) {
        try {
            String strC = pw3.c();
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            this.U.newCall(new Request$Builder().headers(f(strC)).url(V + "bitdynamic/common/v1/getSimpleshares").build()).enqueue(callback);
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
        }
    }

    public void u(Callback callback) {
        Request requestI = i("bitdynamic/user/getUserInfo", new JSONObject().toString());
        if (requestI == null) {
            callback.onFailure(null, new IOException("access token loss"));
        } else {
            this.U.newCall(requestI).enqueue(callback);
        }
    }

    public void v(String str, String str2, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("language", str);
            jSONObject.put("input", str2);
            Request requestI = i("bitdynamic/call/v1/translate", jSONObject.toString());
            if (requestI == null) {
                callback.onFailure(null, new IOException("access token loss"));
            } else {
                this.U.newCall(requestI).enqueue(callback);
            }
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public final void w(String str) {
        if (str != null) {
            if (yo3.a.equals(str)) {
                zo3.p(null);
                return;
            }
            if (yo3.b.equals(str)) {
                zo3.q(null);
                return;
            }
            if (yo3.c.equals(str)) {
                zo3.r(null);
                return;
            }
            if (yo3.d.equals(str)) {
                zo3.l(null);
                return;
            }
            if (yo3.e.equals(str)) {
                zo3.m(null);
                return;
            }
            if (yo3.f.equals(str)) {
                zo3.o(null);
                return;
            }
            if (yo3.g.equals(str)) {
                zo3.k(null);
                return;
            }
            if (yo3.h.equals(str)) {
                zo3.j(null);
            } else if (yo3.i.equals(str)) {
                zo3.n(null);
            } else if (yo3.j.equals(str)) {
                zo3.s(null);
            }
        }
    }

    public void x(Callback callback) {
        Request requestE = e("auth/logout");
        if (requestE == null) {
            callback.onFailure(null, new IOException("access token loss"));
        }
        this.U.newCall(requestE).enqueue(callback);
    }

    public void y(Callback callback) {
        try {
            Request requestH = h("bitdynamic/order/extension/list?pageNum=1&pageSize=20");
            if (requestH == null) {
                return;
            }
            this.U.newCall(requestH).enqueue(callback);
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public void z(String str, String str2, String str3, long j, Callback callback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orderNo", str);
            jSONObject.put("purchaseDate", str2);
            jSONObject.put("purchaseChannel", str3);
            jSONObject.put("orderScreenshotFileId", j);
            Request requestI = i("bitdynamic/order/extension/submit", jSONObject.toString());
            if (requestI == null) {
                return;
            }
            this.U.newCall(requestI).enqueue(callback);
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }
}
