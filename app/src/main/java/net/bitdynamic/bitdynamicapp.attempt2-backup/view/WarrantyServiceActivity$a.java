package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.lf5;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.WarrantyInfoModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WarrantyServiceActivity$a implements Callback {
    public final /* synthetic */ WarrantyServiceActivity a;

    public WarrantyServiceActivity$a(WarrantyServiceActivity warrantyServiceActivity) {
        this.a = warrantyServiceActivity;
    }

    public static /* synthetic */ void a(WarrantyServiceActivity$a warrantyServiceActivity$a) {
        warrantyServiceActivity$a.b();
    }

    private /* synthetic */ void b() {
        WarrantyServiceActivity.N0(this.a).l();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        if (response.code() != 200 || response.body() == null || (object = JSON.parseObject(response.body().string())) == null || object.getInteger("code").intValue() != 200) {
            return;
        }
        JSONArray jSONArray = object.getJSONArray("rows");
        if (jSONArray != null && !jSONArray.isEmpty()) {
            for (int i = 0; i < jSONArray.size(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                JSONObject jSONObject2 = jSONObject.getJSONObject("orderDetails");
                WarrantyInfoModel warrantyInfoModel = new WarrantyInfoModel();
                if (jSONObject2 != null) {
                    warrantyInfoModel.setOrderNo(jSONObject2.getString("orderNo"));
                    warrantyInfoModel.setWarrantyExpiryDate(jSONObject2.getString("warrantyExpiryDate"));
                }
                warrantyInfoModel.setId(jSONObject.getString("id"));
                warrantyInfoModel.setStatus(jSONObject.getIntValue("status"));
                warrantyInfoModel.setProductModelName(jSONObject.getString("productModelName"));
                warrantyInfoModel.setSubmitTime(jSONObject.getString("submitTime"));
                warrantyInfoModel.setRemark(jSONObject.getString("auditRemark"));
                WarrantyServiceActivity.O0(this.a).add(warrantyInfoModel);
            }
        }
        if (WarrantyServiceActivity.O0(this.a).isEmpty()) {
            return;
        }
        WarrantyServiceActivity.N0(this.a).B(WarrantyServiceActivity.O0(this.a));
        this.a.runOnUiThread(new lf5(this));
    }
}
