package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.fy1;
import defpackage.zy0;
import java.io.IOException;
import java.util.ArrayList;
import net.bitdynamic.bitdynamicapp.model.Device;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceAddActivity$c implements Callback {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ DeviceAddActivity c;

    public DeviceAddActivity$c(DeviceAddActivity deviceAddActivity, String str, String str2) {
        this.c = deviceAddActivity;
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ void a(DeviceAddActivity$c deviceAddActivity.c) {
        deviceAddActivity.c.b();
    }

    private /* synthetic */ void b() {
        DeviceAddActivity.U0(this.c).d(new ArrayList(DeviceAddActivity.W0(this.c).values()));
        DeviceAddActivity.U0(this.c).notifyDataSetChanged();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        if (response.code() != 200) {
            response.code();
            return;
        }
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            if (object == null || object.getIntValue("code") != 200) {
                object.getString("msg");
                return;
            }
            object.toJSONString();
            JSONObject jSONObject = object.getJSONObject("data");
            if (jSONObject != null) {
                String string = jSONObject.getString("deviceModelUrl");
                Device device = new Device();
                device.name = this.a;
                device.bleAddress = "";
                String str = this.b;
                device.address = str;
                device.modelUrl = string;
                String str2 = fy1.c;
                device.state = (str2 == null || !str2.equals(str)) ? 0 : 1;
                if (!DeviceAddActivity.W0(this.c).containsKey(device.address) || !((Device) DeviceAddActivity.W0(this.c).get(device.address)).name.equals(this.a)) {
                    DeviceAddActivity.W0(this.c).put(device.address, device);
                    this.c.runOnUiThread(new zy0(this));
                    if (DeviceAddActivity.Z0(this.c) != null && DeviceAddActivity.Z0(this.c).size() > 0 && !DeviceAddActivity.Z0(this.c).containsKey(this.b)) {
                        DeviceAddActivity.Y0(this.c).l(this.b, new DeviceAddActivity$c$a(this));
                    }
                }
            }
            DeviceAddActivity.d1(this.c);
        } catch (Exception e) {
            e.toString();
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
    }
}
