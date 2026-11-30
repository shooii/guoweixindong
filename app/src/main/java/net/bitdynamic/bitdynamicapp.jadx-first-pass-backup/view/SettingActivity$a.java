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
public class SettingActivity$a implements Callback {
    public final /* synthetic */ SettingActivity a;

    public SettingActivity$a(SettingActivity settingActivity) {
        this.a = settingActivity;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        SettingActivity.W0(this.a);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        try {
            if (response.code() == 200) {
                JSONObject object = JSON.parseObject(response.body().string());
                if (object.containsKey("code") && object.getInteger("code").intValue() == 200) {
                    this.a.o1();
                } else {
                    object.toJSONString();
                }
            } else {
                response.message();
            }
            SettingActivity.W0(this.a);
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
