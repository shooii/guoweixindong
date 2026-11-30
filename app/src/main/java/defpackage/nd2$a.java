package defpackage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class nd2$a implements Callback {
    public final /* synthetic */ nd2 a;

    public nd2$a(nd2 nd2Var) {
        this.a = nd2Var;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        try {
            if (response.body() != null) {
                String strString = response.body().string();
                if (response.code() == 200 && (object = JSON.parseObject(strString)) != null && object.getIntValue("code") == 200) {
                    xg4.f().F(Boolean.valueOf(object.getIntValue("total") > 0));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
