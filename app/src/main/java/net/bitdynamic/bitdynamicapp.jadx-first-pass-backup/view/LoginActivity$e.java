package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import androidx.appcompat.app.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.nw3;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LoginActivity$e implements Callback {
    public final /* synthetic */ a a;
    public final /* synthetic */ LoginActivity b;

    public LoginActivity$e(LoginActivity loginActivity, a aVar) {
        this.b = loginActivity;
        this.a = aVar;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONArray jSONArray;
        try {
            if (response.code() == 200) {
                LoginActivity.j1(this.b, this.a);
                JSONObject object = JSON.parseObject(response.body().string());
                if (object == null || !object.containsKey("code") || object.getInteger("code").intValue() != 200 || (jSONArray = object.getJSONArray("data")) == null || jSONArray.size() <= 0) {
                    return;
                }
                nw3 nw3Var = new nw3();
                for (int i = 0; i < jSONArray.size(); i++) {
                    String string = jSONArray.getJSONObject(i).getString("customizationDeviceName");
                    if (string != null && !string.equals("")) {
                        nw3Var.v(string);
                        nw3Var.u(jSONArray.getJSONObject(i).getString("deviceModelUrl"));
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.toString();
        }
    }
}
