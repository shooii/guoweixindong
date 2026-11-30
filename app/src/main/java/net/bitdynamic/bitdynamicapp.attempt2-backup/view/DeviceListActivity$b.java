package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.f01;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.Device;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceListActivity$b implements Callback {
    public final /* synthetic */ Device a;
    public final /* synthetic */ DeviceListActivity b;

    public DeviceListActivity$b(DeviceListActivity deviceListActivity, Device device) {
        this.b = deviceListActivity;
        this.a = device;
    }

    public static /* synthetic */ void a(DeviceListActivity$b deviceListActivity$b, Device device) {
        deviceListActivity$b.b(device);
    }

    public final /* synthetic */ void b(Device device) {
        DeviceListActivity.U0(this.b).h(device);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        try {
            if (response.code() != 200) {
                response.message();
                return;
            }
            if (response.body() == null) {
                return;
            }
            JSONObject object = JSON.parseObject(response.body().string());
            object.toJSONString();
            if (object.getIntValue("code") != 200) {
                object.toJSONString();
                return;
            }
            this.b.runOnUiThread(new f01(this, this.a));
            DeviceListActivity.X0(this.b).dismiss();
            DeviceListActivity.a1(this.b, null);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
    }
}
