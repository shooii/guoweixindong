package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.R.layout;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MainActivity$b implements Callback {
    public final /* synthetic */ MainActivity a;

    public MainActivity$b(MainActivity mainActivity) {
        this.a = mainActivity;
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
            String string = jSONObject.getString("feedbackId");
            String string2 = jSONObject.getString("modelName");
            Intent intent = new Intent((Context) this.a, (Class<?>) BasicFullScreenDialogActivity.class);
            intent.putExtra("layoutResId", R.layout.s1);
            intent.putExtra("feedbackId", string);
            intent.putExtra("modelName", string2);
            this.a.startActivity(intent);
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }
}
