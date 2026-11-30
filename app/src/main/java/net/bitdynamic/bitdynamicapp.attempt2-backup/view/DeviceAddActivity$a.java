package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.xy0;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.Device;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceAddActivity$a implements Callback {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ DeviceAddActivity c;

    public DeviceAddActivity$a(DeviceAddActivity deviceAddActivity, String str, String str2) {
        this.c = deviceAddActivity;
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ void a(DeviceAddActivity$a deviceAddActivity$a, String str, String str2) {
        deviceAddActivity$a.b(str, str2);
    }

    public final /* synthetic */ void b(String str, String str2) {
        DeviceAddActivity.c1(this.c, str, str2);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        try {
            if (response.code() == 200 && (object = JSON.parseObject(response.body().string())) != null && object.containsKey("code") && object.getInteger("code").intValue() == 200) {
                JSONArray jSONArray = object.getJSONArray("data");
                if (jSONArray != null) {
                    for (int i = 0; i < jSONArray.size(); i++) {
                        Device device = new Device();
                        device.address = jSONArray.getJSONObject(i).getString("deviceMac");
                        device.name = jSONArray.getJSONObject(i).getString("customizationDeviceName");
                        device.modelUrl = jSONArray.getJSONObject(i).getString("deviceModelUrl");
                        DeviceAddActivity.Z0(this.c).put(device.address, device);
                    }
                }
                String str = this.a;
                if (str == null || str.isEmpty()) {
                    return;
                }
                new Thread(new xy0(this, this.b, this.a)).start();
            }
        } catch (Exception e) {
            e.toString();
        }
    }
}
