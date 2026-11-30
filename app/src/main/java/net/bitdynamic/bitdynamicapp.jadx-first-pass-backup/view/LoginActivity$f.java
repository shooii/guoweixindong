package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.appcompat.app.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.nw3;
import defpackage.uo2;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LoginActivity$f implements Callback {
    public final /* synthetic */ a a;
    public final /* synthetic */ LoginActivity b;

    public LoginActivity$f(LoginActivity loginActivity, a aVar) {
        this.b = loginActivity;
        this.a = aVar;
    }

    public static /* synthetic */ void a(LoginActivity$f loginActivity.f) {
        loginActivity.f.b();
    }

    private /* synthetic */ void b() {
        SystemClock.sleep(500L);
        this.b.startActivity(new Intent((Context) this.b, (Class<?>) MainActivity.class));
        this.b.finish();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        a aVar = this.a;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        this.a.dismiss();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        response.toString();
        if (response.code() == 200) {
            JSONObject object = JSON.parseObject(response.body().string());
            object.toJSONString();
            if (object.containsKey("code") && object.getInteger("code").intValue() == 200) {
                object.toJSONString();
                new nw3().s(object);
                this.b.runOnUiThread(new uo2(this));
            } else {
                this.b.z0("", object.toJSONString());
            }
        }
        a aVar = this.a;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        this.a.dismiss();
    }
}
