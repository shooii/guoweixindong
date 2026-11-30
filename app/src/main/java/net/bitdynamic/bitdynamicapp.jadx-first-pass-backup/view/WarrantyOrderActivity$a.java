package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WarrantyOrderActivity$a implements Callback {
    public final /* synthetic */ WarrantyOrderActivity a;

    public WarrantyOrderActivity$a(WarrantyOrderActivity warrantyOrderActivity) {
        this.a = warrantyOrderActivity;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        if (response.code() != 200 || response.body() == null) {
            return;
        }
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            if (object == null || object.getIntValue("code") != 200) {
                return;
            }
            Intent intent = new Intent((Context) this.a, (Class<?>) OrderResultActivity.class);
            intent.putExtra("state", 0);
            this.a.startActivity(intent);
            this.a.finish();
        } catch (Exception unused) {
        }
    }
}
