package defpackage;

import net.bitdynamic.bitdynamicapp.view.DeviceAddActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class xy0 implements Runnable {
    public final /* synthetic */ DeviceAddActivity$a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ xy0(DeviceAddActivity$a deviceAddActivity$a, String str, String str2) {
        this.a = deviceAddActivity$a;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceAddActivity$a.a(this.a, this.b, this.c);
    }
}
