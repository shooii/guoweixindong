package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.nw3;
import defpackage.pl4;
import defpackage.pw3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SplashActivity$c implements Callback {
    public final /* synthetic */ SplashActivity$d a;
    public final /* synthetic */ SplashActivity b;

    public SplashActivity$c(SplashActivity splashActivity, SplashActivity$d splashActivity.d) {
        this.b = splashActivity;
        this.a = splashActivity.d;
    }

    public static /* synthetic */ void a(SplashActivity$c splashActivity.c, SplashActivity$d splashActivity.d) {
        splashActivity.c.b(splashActivity.d);
    }

    public final /* synthetic */ void b(SplashActivity$d splashActivity.d) {
        SplashActivity.I0(this.b, true);
        if (SplashActivity.F0(this.b)) {
            SplashActivity.L0(this.b);
            SplashActivity.D0(this.b).removeCallbacks(splashActivity.d);
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) throws IllegalAccessException, IOException, InvocationTargetException {
        if (response.code() == 200) {
            String strString = response.body().string();
            JSONObject object = JSON.parseObject(strString);
            if (object != null && object.getIntValue("code") == 200) {
                new nw3().s(object);
                this.b.runOnUiThread(new pl4(this, this.a));
                return;
            }
            this.b.N0("", strString);
        }
        SplashActivity.D0(this.b).removeCallbacks(this.a);
        pw3.B(null);
        SplashActivity.K0(this.b);
    }
}
