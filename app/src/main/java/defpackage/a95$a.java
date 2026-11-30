package defpackage;

import android.app.Activity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.util.Date;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class a95$a implements Callback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ a95 b;

    public a95$a(a95 a95Var, Activity activity) {
        this.b = a95Var;
        this.a = activity;
    }

    public static /* synthetic */ void a(a95$a a95_a, Activity activity, String str, String str2) {
        a95_a.b(activity, str, str2);
    }

    public final /* synthetic */ void b(Activity activity, String str, String str2) {
        this.b.d(activity, str, "0".equals(str2));
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            object.toJSONString();
            if (object.containsKey("code") && object.getInteger("code").intValue() == 200) {
                fy1.q = true;
                if (!object.containsKey("data")) {
                    pw3.M(null);
                    return;
                }
                JSONObject jSONObject = object.getJSONObject("data");
                if (jSONObject == null) {
                    pw3.M(null);
                    return;
                }
                String string = jSONObject.getString("version");
                if (string != null) {
                    pw3.M(string);
                }
                String string2 = jSONObject.getString("hasForce");
                String string3 = jSONObject.getString("remark");
                if (!"0".equals(string2) || fy1.o.equals(string)) {
                    pw3.K(new Date().getTime());
                }
                if (fy1.o.equals(string)) {
                    return;
                }
                Activity activity = this.a;
                activity.runOnUiThread(new z85(this, activity, string3, string2));
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
