package defpackage;

import net.bitdynamic.bitdynamicapp.view.DeviceActivateActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class jy0 implements Runnable {
    public final /* synthetic */ DeviceActivateActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ jy0(DeviceActivateActivity deviceActivateActivity, String str) {
        this.a = deviceActivateActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceActivateActivity.M0(this.a, this.b);
    }
}
