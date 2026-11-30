package defpackage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import io.netty.handler.codec.rtsp.RtspHeaders$Values;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kt3$a implements Callback {
    public final /* synthetic */ kt3 a;

    public kt3$a(kt3 kt3Var) {
        this.a = kt3Var;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
        if (kt3.a(this.a) != null) {
            kt3.a(this.a).onFailure(iOException);
        }
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject jSONObject;
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            if (object == null || object.getIntValue("code") != 200 || (jSONObject = object.getJSONObject("data")) == null) {
                return;
            }
            long longValue = jSONObject.getLongValue("ossId");
            String string = jSONObject.getString(RtspHeaders$Values.URL);
            if (kt3.a(this.a) != null) {
                kt3.a(this.a).a(string, longValue);
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (kt3.a(this.a) != null) {
                kt3.a(this.a).onFailure(e);
            }
        }
    }
}
