package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import android.widget.ImageView;
import net.bitdynamic.bitdynamicapp.BleServices;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class tr implements View$OnClickListener {
    public final /* synthetic */ BleServices a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ ImageView c;

    public /* synthetic */ tr(BleServices bleServices, ImageView imageView, ImageView imageView2) {
        this.a = bleServices;
        this.b = imageView;
        this.c = imageView2;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        BleServices.p(this.a, this.b, this.c, view);
    }
}
