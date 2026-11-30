package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import net.bitdynamic.bitdynamicapp.model.XunfeiKeyModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ci5$a implements Callback {
    public final /* synthetic */ ci5 a;

    public ci5$a(ci5 ci5Var) {
        this.a = ci5Var;
    }

    public static /* synthetic */ void a(ci5$a ci5_a) {
        ci5_a.b();
    }

    private /* synthetic */ void b() {
        ci5.b(this.a);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        try {
            if (response.code() == 200) {
                JSONObject object2 = JSON.parseObject(response.body().string());
                if (object2.getIntValue("status") == 200) {
                    String string = object2.getString("result");
                    if (!TextUtils.isEmpty(string) && (object = JSON.parseObject(new String(Base64.getDecoder().decode(string), StandardCharsets.UTF_8))) != null) {
                        JSONObject jSONObject = object.getJSONObject("providerConfig");
                        if (jSONObject != null) {
                            String string2 = jSONObject.getString("apiKey");
                            String string3 = jSONObject.getString("appId");
                            String string4 = jSONObject.getString("apiSecret");
                            if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
                                XunfeiKeyModel xunfeiKeyModel = new XunfeiKeyModel();
                                fy1.x = xunfeiKeyModel;
                                xunfeiKeyModel.setApiKey(string2);
                                fy1.x.setAppId(string3);
                                fy1.x.setApiSecret(string4);
                            }
                        }
                        JSONArray jSONArray = object.getJSONArray("providerLanguageList");
                        if (jSONArray != null) {
                            fy1.y.clear();
                            for (int i = 0; i < jSONArray.size(); i++) {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                                XunfeiKeyModel xunfeiKeyModel2 = new XunfeiKeyModel();
                                xunfeiKeyModel2.setId(jSONObject2.getIntValue("id"));
                                xunfeiKeyModel2.setAppId(jSONObject2.getString("appId"));
                                xunfeiKeyModel2.setApiKey(jSONObject2.getString("apiKey"));
                                xunfeiKeyModel2.setApiSecret(jSONObject2.getString("apiSecret"));
                                xunfeiKeyModel2.setSpeaker(jSONObject2.getString("speaker"));
                                xunfeiKeyModel2.setLanguage(jSONObject2.getString("language"));
                                xunfeiKeyModel2.setIdentifyCode(jSONObject2.getString("identifyCode"));
                                xunfeiKeyModel2.setTranslateCode(jSONObject2.getString("translateCode"));
                                fy1.y.put(xunfeiKeyModel2.getIdentifyCode(), xunfeiKeyModel2);
                            }
                        }
                    }
                    new Thread(new bi5(this)).start();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
