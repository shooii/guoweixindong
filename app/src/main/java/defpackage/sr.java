package defpackage;

import net.bitdynamic.bitdynamicapp.BleServices;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class sr implements Runnable {
    public final /* synthetic */ BleServices a;

    public /* synthetic */ sr(BleServices bleServices) {
        this.a = bleServices;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BleServices.m(this.a);
    }
}
