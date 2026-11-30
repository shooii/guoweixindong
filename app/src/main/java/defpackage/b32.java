package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import androidx.appcompat.app.a;
import net.bitdynamic.bitdynamicapp.model.AdvertisingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class b32 implements View$OnClickListener {
    public final /* synthetic */ t32 a;
    public final /* synthetic */ AdvertisingModel b;
    public final /* synthetic */ a c;

    public /* synthetic */ b32(t32 t32Var, AdvertisingModel advertisingModel, a aVar) {
        this.a = t32Var;
        this.b = advertisingModel;
        this.c = aVar;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        t32.o2(this.a, this.b, this.c, view);
    }
}
