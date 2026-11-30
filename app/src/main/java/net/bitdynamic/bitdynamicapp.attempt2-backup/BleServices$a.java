package net.bitdynamic.bitdynamicapp;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.g85;
import defpackage.pw3;
import defpackage.xg4;
import io.netty.handler.codec.rtsp.RtspHeaders.Values;
import java.io.IOException;
import java.text.SimpleDateFormat;
import net.bitdynamic.bitdynamicapp.model.AdvertisingModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BleServices$a implements Callback {
    public final /* synthetic */ BleServices a;

    public BleServices$a(BleServices bleServices) {
        this.a = bleServices;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        response.code();
        if (response.code() != 200 || response.body() == null) {
            return;
        }
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            if (object == null || object.getIntValue("code") != 200) {
                return;
            }
            JSONArray jSONArray = object.getJSONArray("data");
            if (jSONArray == null) {
                pw3.A(null);
                return;
            }
            for (int i = 0; i < jSONArray.size(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject != null) {
                        AdvertisingModel advertisingModel = new AdvertisingModel();
                        advertisingModel.setAdvertisingId(jSONObject.getString("adId"));
                        SimpleDateFormat simpleDateFormat = g85.a;
                        advertisingModel.setAdvertisingBeginDate(simpleDateFormat.parse(jSONObject.getString("advertisingBeginDate")));
                        advertisingModel.setAdvertisingEndDate(simpleDateFormat.parse(jSONObject.getString("advertisingEndDate")));
                        advertisingModel.setAdvertisingLink(jSONObject.getString("advertisingLink"));
                        advertisingModel.setLinkType(jSONObject.getString("linkType"));
                        advertisingModel.setAdvertisingImage(jSONObject.getJSONObject("advertisingImage").getString(RtspHeaders.Values.URL));
                        String string = jSONObject.getString("advertisingType");
                        if ("10".equals(string)) {
                            JSON.toJSONString(advertisingModel);
                            pw3.A(JSON.toJSONString(advertisingModel));
                        } else if ("20".equals(string)) {
                            xg4.f().L(advertisingModel);
                        } else if (NodeServiceModel.SERVICE_XF2.equals(string)) {
                            xg4.f().K(advertisingModel);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
