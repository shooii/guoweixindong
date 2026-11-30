package defpackage;

import net.bitdynamic.bitdynamicapp.model.Device;
import net.bitdynamic.bitdynamicapp.view.DeviceListActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class yz0 implements Runnable {
    public final /* synthetic */ DeviceListActivity a;
    public final /* synthetic */ Device b;

    public /* synthetic */ yz0(DeviceListActivity deviceListActivity, Device device) {
        this.a = deviceListActivity;
        this.b = device;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceListActivity.R0(this.a, this.b);
    }
}
