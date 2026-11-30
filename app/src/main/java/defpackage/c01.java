package defpackage;

import java.util.List;
import net.bitdynamic.bitdynamicapp.view.DeviceListActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class c01 implements Runnable {
    public final /* synthetic */ DeviceListActivity$a a;
    public final /* synthetic */ List b;

    public /* synthetic */ c01(DeviceListActivity$a deviceListActivity$a, List list) {
        this.a = deviceListActivity$a;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceListActivity$a.b(this.a, this.b);
    }
}
