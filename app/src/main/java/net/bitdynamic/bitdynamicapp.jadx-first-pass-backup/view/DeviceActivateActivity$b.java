package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import defpackage.fy1;
import defpackage.nw3;
import defpackage.xg4;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceActivateActivity$b implements Callback {
    public final /* synthetic */ DeviceActivateActivity a;

    public DeviceActivateActivity$b(DeviceActivateActivity deviceActivateActivity) {
        this.a = deviceActivateActivity;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        JSONArray jSONArray;
        try {
            if (response.code() != 200 || (object = JSON.parseObject(response.body().string())) == null || object.getIntValue("code") != 200 || (jSONArray = object.getJSONArray("data")) == null) {
                return;
            }
            for (int i = 0; i < jSONArray.size(); i++) {
                String string = jSONArray.getJSONObject(i).getString("deviceMac");
                if (string.equals(fy1.f.getAddress())) {
                    String string2 = jSONArray.getJSONObject(i).getString("deviceModelUrl");
                    new nw3().u(string2);
                    DeviceInfoRepository.getInstance().updateModelUrl(string2);
                    if (string.equals(fy1.c)) {
                        xg4.f().B(string);
                        return;
                    }
                    return;
                }
            }
        } catch (Exception e) {
            e.toString();
        }
    }
}
