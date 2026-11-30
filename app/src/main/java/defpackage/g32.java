package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.model.AdvertisingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class g32 implements View$OnClickListener {
    public final /* synthetic */ t32 a;
    public final /* synthetic */ AdvertisingModel b;

    public /* synthetic */ g32(t32 t32Var, AdvertisingModel advertisingModel) {
        this.a = t32Var;
        this.b = advertisingModel;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        t32.V1(this.a, this.b, view);
    }
}
