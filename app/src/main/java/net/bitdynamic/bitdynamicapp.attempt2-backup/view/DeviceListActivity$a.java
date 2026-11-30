package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.c01;
import defpackage.d01;
import defpackage.e01;
import defpackage.r05;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.Device;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceListActivity$a implements Callback {
    public final /* synthetic */ DeviceListActivity a;

    public DeviceListActivity$a(DeviceListActivity deviceListActivity) {
        this.a = deviceListActivity;
    }

    public static /* synthetic */ void a(DeviceListActivity$a deviceListActivity$a, List list) {
        deviceListActivity$a.e(list);
    }

    public static /* synthetic */ void b(DeviceListActivity$a deviceListActivity$a, List list) {
        deviceListActivity$a.d(list);
    }

    public static /* synthetic */ void c(DeviceListActivity$a deviceListActivity$a, JSONObject jSONObject, int i) {
        deviceListActivity$a.f(jSONObject, i);
    }

    public final /* synthetic */ void d(List list) {
        DeviceListActivity.U0(this.a).d(list);
        DeviceListActivity.U0(this.a).notifyDataSetChanged();
    }

    public final /* synthetic */ void e(List list) {
        DeviceListActivity.U0(this.a).d(list);
        DeviceListActivity.U0(this.a).notifyDataSetChanged();
    }

    public final /* synthetic */ void f(JSONObject jSONObject, int i) {
        r05.f(this.a, String.format("%s(%d)", jSONObject.getString("msg"), Integer.valueOf(i)));
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Activity, net.bitdynamic.bitdynamicapp.view.DeviceListActivity] */
    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        try {
            if (response.code() != 200 || response.body() == null || (object = JSON.parseObject(response.body().string())) == null) {
                return;
            }
            object.toJSONString();
            int intValue = object.getIntValue("code");
            DeviceListActivity r1 = this.a;
            if (intValue != 200) {
                r1.runOnUiThread(new e01(this, object, intValue));
                return;
            }
            DeviceListActivity.V0(r1).clear();
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = object.getJSONArray("data");
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.size(); i++) {
                    Device device = new Device();
                    device.address = jSONArray.getJSONObject(i).getString("deviceMac");
                    device.name = jSONArray.getJSONObject(i).getString("customizationDeviceName");
                    device.modelUrl = jSONArray.getJSONObject(i).getString("deviceModelUrl");
                    device.iconUrl = jSONArray.getJSONObject(i).getString("deviceIconUrl");
                    Device deviceB1 = DeviceListActivity.b1(this.a, device);
                    if (deviceB1 != null) {
                        arrayList.add(deviceB1);
                    } else {
                        device.state = DeviceListActivity.T0(this.a).contains(device.address) ? 1 : 2;
                        arrayList.add(device);
                        DeviceListActivity.V0(this.a).insert(device);
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.a.runOnUiThread(new c01(this, arrayList));
                }
            }
            this.a.runOnUiThread(new d01(this, arrayList));
        } catch (Exception e) {
            e.toString();
        }
    }
}
