package defpackage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.util.Base64;
import java.util.Comparator;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class m42$d implements Callback {
    public final /* synthetic */ m42 a;

    public m42$d(m42 m42Var) {
        this.a = m42Var;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        if (response.code() == 200) {
            try {
                JSONObject object = JSON.parseObject(response.body().string());
                if (object != null && object.getIntValue("code") == 200) {
                    String string = object.getString("data");
                    String strX = pw3.x();
                    if (strX.length() > 16) {
                        strX = strX.substring(0, 16);
                    }
                    JSONArray array = JSON.parseArray(new String(m42.k(Base64.getDecoder().decode(string), "XusUO0IZoXINDUmM".concat(strX).getBytes())));
                    fy1.E.clear();
                    for (int i = 0; i < array.size(); i++) {
                        NodeInfoModel nodeInfoModel = (NodeInfoModel) array.getObject(i, NodeInfoModel.class);
                        if (nodeInfoModel != null) {
                            fy1.E.add(nodeInfoModel);
                        }
                    }
                }
                if (fy1.E.size() > 1) {
                    fy1.E.sort(Comparator.comparingInt(new n42()));
                }
            } catch (Exception e) {
                e.getMessage();
                e.printStackTrace();
            }
        }
    }
}
