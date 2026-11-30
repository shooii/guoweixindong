package defpackage;

import net.bitdynamic.bitdynamicapp.model.Device;
import net.bitdynamic.bitdynamicapp.view.DeviceListActivity$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class f01 implements Runnable {
    public final /* synthetic */ DeviceListActivity$b a;
    public final /* synthetic */ Device b;

    public /* synthetic */ f01(DeviceListActivity$b deviceListActivity$b, Device device) {
        this.a = deviceListActivity$b;
        this.b = device;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceListActivity$b.a(this.a, this.b);
    }
}
