package defpackage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kt$d implements Callback {
    public final /* synthetic */ kt a;

    public kt$d(kt ktVar) {
        this.a = ktVar;
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        if (response.code() == 200) {
            try {
                JSONObject object = JSON.parseObject(response.body().string());
                if (object == null || object.getIntValue("code") != 200) {
                    return;
                }
                object.toJSONString();
                JSONObject jSONObject = object.getJSONObject("data");
                if (jSONObject != null) {
                    new nw3().n(jSONObject);
                    new m42().I();
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
    }
}
