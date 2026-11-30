package defpackage;

import net.bitdynamic.bitdynamicapp.model.AdvertisingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class f32 implements Runnable {
    public final /* synthetic */ t32 a;
    public final /* synthetic */ AdvertisingModel b;

    public /* synthetic */ f32(t32 t32Var, AdvertisingModel advertisingModel) {
        this.a = t32Var;
        this.b = advertisingModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t32.d3(this.a, this.b);
    }
}
