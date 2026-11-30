package defpackage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.VoiceTypeModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class hj4$b implements Callback {
    public final /* synthetic */ hj4 a;

    public hj4$b(hj4 hj4Var) {
        this.a = hj4Var;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        response.code();
        if (response.code() != 200 || response.body() == null) {
            response.code();
            hj4.S1(this.a);
            return;
        }
        JSONArray jSONArray = JSON.parseObject(response.body().string()).getJSONArray("data");
        if (jSONArray != null) {
            try {
                fy1.A.clear();
                for (int i = 0; i < jSONArray.size(); i++) {
                    VoiceTypeModel voiceTypeModel = (VoiceTypeModel) JSON.parseObject(jSONArray.getString(i), VoiceTypeModel.class);
                    JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("childrens");
                    if (jSONArray2 != null) {
                        for (int i2 = 0; i2 < jSONArray2.size(); i2++) {
                            JSONObject jSONObject = jSONArray2.getJSONObject(i2);
                            hj4.U1(this.a, jSONObject.getString("voiceTypeId"), jSONObject.getJSONArray("voiceList"));
                        }
                    }
                    fy1.A.add(voiceTypeModel);
                }
                hj4.T1(this.a);
                hj4.S1(this.a);
            } catch (Exception e) {
                hj4.S1(this.a);
                e.getMessage();
                e.printStackTrace();
            }
        }
    }
}
