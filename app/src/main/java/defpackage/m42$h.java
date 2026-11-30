package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.util.Base64;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class m42$h implements Callback {
    public final /* synthetic */ m42 a;

    public m42$h(m42 m42Var) {
        this.a = m42Var;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        if (response.code() == 200) {
            try {
                JSONObject object = JSON.parseObject(response.body().string());
                if (object == null || object.getIntValue("code") != 200) {
                    return;
                }
                String string = object.getString("data");
                String strX = pw3.x();
                if (strX.length() > 16) {
                    strX = strX.substring(0, 16);
                }
                JSONArray array = JSON.parseArray(new String(m42.k(Base64.getDecoder().decode(string), "XusUO0IZoXINDUmM".concat(strX).getBytes())));
                String strB = gj2.n;
                if (strB == null) {
                    strB = gj2.b();
                }
                String str = null;
                for (int i = 0; i < array.size(); i++) {
                    JSONObject jSONObject = array.getJSONObject(i);
                    String string2 = jSONObject.getString("modelParams");
                    if (!TextUtils.isEmpty(string2)) {
                        String string3 = jSONObject.getString("apiKey");
                        String string4 = jSONObject.getString("endpoint");
                        String string5 = jSONObject.getString("modelName");
                        String string6 = jSONObject.getString("platform");
                        JSONObject object2 = JSON.parseObject(string2);
                        if (object2.getBooleanValue("chat")) {
                            if ("deepseek".equalsIgnoreCase(string6)) {
                                sp0.g = true;
                                sp0.i(string3, string4, string5);
                            } else if ("gpt".equalsIgnoreCase(string6)) {
                                sp0.i = true;
                                sp0.k(string3, string4, string5);
                            } else if ("doubao".equalsIgnoreCase(string6)) {
                                sp0.h = true;
                                sp0.j(string3, string4, string5);
                            }
                        }
                        if (object2.getBooleanValue("summary")) {
                            if ("deepseek".equalsIgnoreCase(string6)) {
                                if (str == null || !"zh_CN".equals(strB)) {
                                    sp0.l(2, string3, string4, string5);
                                    str = string5;
                                }
                            } else if ("gpt".equalsIgnoreCase(string6)) {
                                sp0.l(3, string3, string4, string5);
                            } else if ("doubao".equalsIgnoreCase(string6) && (str == null || "zh_CN".equals(strB))) {
                                sp0.l(1, string3, string4, string5);
                                str = string5;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.getMessage();
                e.printStackTrace();
            }
        }
    }
}
