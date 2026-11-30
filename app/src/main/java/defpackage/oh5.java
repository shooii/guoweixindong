package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class oh5 implements View$OnClickListener {
    public final /* synthetic */ WormDotsIndicator a;
    public final /* synthetic */ int b;

    public /* synthetic */ oh5(WormDotsIndicator wormDotsIndicator, int i) {
        this.a = wormDotsIndicator;
        this.b = i;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        WormDotsIndicator.u(this.a, this.b, view);
    }
}
