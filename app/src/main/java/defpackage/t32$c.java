package defpackage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.R$string;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class t32$c implements Callback {
    public final /* synthetic */ t32 a;

    public t32$c(t32 t32Var) {
        this.a = t32Var;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        t32.m3(this.a);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        if (response.code() != 200 || response.body() == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a.W(R$string.H2));
            sb.append(response.message() != null ? response.message() : Integer.valueOf(response.code()));
            r05.g(sb.toString());
            response.code();
            return;
        }
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            if (object == null || object.getIntValue("code") != 200) {
                object.getString("msg");
                t32.h3(this.a).u("");
                t32.m3(this.a);
            } else {
                object.toJSONString();
                JSONObject jSONObject = object.getJSONObject("data");
                if (jSONObject != null) {
                    t32.h3(this.a).n(jSONObject);
                } else {
                    object.toString();
                }
                t32.o3(this.a);
            }
        } catch (Exception e) {
            e.toString();
            t32.m3(this.a);
        }
    }
}
