package defpackage;

import net.bitdynamic.bitdynamicapp.BleServices;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class mr implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ mr(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BleServices.l(this.a, this.b);
    }
}
