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
public class MainActivity$a implements Callback {
    public final /* synthetic */ MainActivity a;

    public MainActivity$a(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        try {
            if (response.code() != 200) {
                response.message();
                return;
            }
            JSONObject object = JSON.parseObject(response.body().string());
            if (!object.containsKey("code") || object.getInteger("code").intValue() != 200) {
                object.toJSONString();
                return;
            }
            nw3 nw3Var = new nw3();
            nw3Var.r();
            nw3Var.s(object);
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
