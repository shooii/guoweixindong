package defpackage;

import android.os.Handler;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class as3$a implements Callback {
    public final /* synthetic */ as3 a;

    public as3$a(as3 as3Var) {
        this.a = as3Var;
    }

    public static /* synthetic */ void a(as3$a as3_a) {
        as3_a.d();
    }

    public static /* synthetic */ void b(as3$a as3_a) {
        as3_a.c();
    }

    public final /* synthetic */ void c() {
        as3.l2(this.a);
    }

    public final /* synthetic */ void d() {
        new Handler().postDelayed(new zr3(this), 500L);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        if (response.code() == 200 && (object = JSON.parseObject(response.body().string())) != null && object.getIntValue("code") == 200) {
            try {
                object.toJSONString();
                new nw3().s(object);
                this.a.v1().runOnUiThread(new yr3(this));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
    }
}
