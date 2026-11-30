package defpackage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class m42$a implements Callback {
    public final /* synthetic */ PackageUsageModel a;
    public final /* synthetic */ m42 b;

    public m42$a(m42 m42Var, PackageUsageModel packageUsageModel) {
        this.b = m42Var;
        this.a = packageUsageModel;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        try {
            if (response.code() != 200 || response.body() == null) {
                response.message();
                return;
            }
            JSONObject object = JSON.parseObject(response.body().string());
            if (object != null) {
                if (object.getIntValue("code") != 200) {
                    object.toJSONString();
                    return;
                }
                m42.a(this.b, this.a.getServiceType());
                nw3 nw3Var = new nw3();
                nw3Var.r();
                nw3Var.s(object);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
