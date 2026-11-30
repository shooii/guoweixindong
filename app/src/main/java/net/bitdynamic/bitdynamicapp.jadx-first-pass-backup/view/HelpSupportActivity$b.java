package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HelpSupportActivity$b implements Callback {
    public final /* synthetic */ HelpSupportActivity a;

    public HelpSupportActivity$b(HelpSupportActivity helpSupportActivity) {
        this.a = helpSupportActivity;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject jSONObject;
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            if (object == null || object.getIntValue("code") != 200 || (jSONObject = object.getJSONObject("data")) == null) {
                return;
            }
            HelpSupportActivity.a1(this.a, null, String.valueOf(jSONObject.getLongValue("ossId")));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
