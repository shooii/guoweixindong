package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceAddActivity$c$a implements Callback {
    public final /* synthetic */ DeviceAddActivity$c a;

    public DeviceAddActivity$c$a(DeviceAddActivity$c deviceAddActivity.c) {
        this.a = deviceAddActivity.c;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        response.toString();
    }
}
