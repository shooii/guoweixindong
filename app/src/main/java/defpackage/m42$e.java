package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import io.netty.handler.codec.rtsp.RtspHeaders$Values;
import java.io.IOException;
import java.util.ArrayList;
import net.bitdynamic.bitdynamicapp.model.AppCategoryModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class m42$e implements Callback {
    public final /* synthetic */ m42 a;

    public m42$e(m42 m42Var) {
        this.a = m42Var;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        try {
            if (response.code() == 200 && (object = JSON.parseObject(response.body().string())) != null && object.getIntValue("code") == 200) {
                JSONArray jSONArray = object.getJSONArray("data");
                ArrayList arrayList = new ArrayList();
                if (jSONArray != null) {
                    for (int i = 0; i < jSONArray.size(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        AppCategoryModel appCategoryModel = new AppCategoryModel();
                        appCategoryModel.setId(jSONObject.getString("id"));
                        appCategoryModel.setName(jSONObject.getString("name"));
                        appCategoryModel.setSort(jSONObject.getIntValue("sort"));
                        appCategoryModel.setUrl(jSONObject.getString(RtspHeaders$Values.URL));
                        appCategoryModel.setParameter(jSONObject.getString("parameter"));
                        JSONObject jSONObject2 = jSONObject.getJSONObject("logoFile");
                        if (jSONObject2 != null) {
                            appCategoryModel.setIcon(jSONObject2.getString(RtspHeaders$Values.URL));
                        }
                        if (!TextUtils.isEmpty(appCategoryModel.getIcon()) && !TextUtils.isEmpty(appCategoryModel.getUrl()) && !TextUtils.isEmpty(appCategoryModel.getName())) {
                            arrayList.add(appCategoryModel);
                        }
                    }
                }
                xg4.f().z(arrayList);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
