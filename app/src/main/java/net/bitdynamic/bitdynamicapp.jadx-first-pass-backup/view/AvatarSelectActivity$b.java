package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.nw3;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AvatarSelectActivity$b implements Callback {
    public final /* synthetic */ AvatarSelectActivity a;

    public AvatarSelectActivity$b(AvatarSelectActivity avatarSelectActivity) {
        this.a = avatarSelectActivity;
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        if (response.code() != 200 || response.body() == null || (object = JSON.parseObject(response.body().string())) == null || object.getIntValue("code") != 200) {
            return;
        }
        try {
            new nw3().s(object);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
    }
}
