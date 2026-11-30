package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.lg4;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.db.AppDatabase;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SettingActivity$b implements Callback {
    public final /* synthetic */ SettingActivity a;

    public SettingActivity$b(SettingActivity settingActivity) {
        this.a = settingActivity;
    }

    public static /* synthetic */ void a(SettingActivity$b settingActivity$b) {
        settingActivity$b.b();
    }

    private /* synthetic */ void b() {
        AppDatabase.getInstance(this.a).deviceDao().clear();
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
                    new Thread(new lg4(this));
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
