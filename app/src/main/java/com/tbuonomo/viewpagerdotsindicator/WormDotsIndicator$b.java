package com.tbuonomo.viewpagerdotsindicator;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class WormDotsIndicator$b extends pq1 {
    public final /* synthetic */ WormDotsIndicator b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WormDotsIndicator$b(WormDotsIndicator wormDotsIndicator) {
        super("DotsWidth");
        this.b = wormDotsIndicator;
    }

    public /* bridge */ /* synthetic */ float a(Object obj) {
        return c((View) obj);
    }

    public /* bridge */ /* synthetic */ void b(Object obj, float f) {
        d((View) obj, f);
    }

    public float c(View view) {
        view.getClass();
        ImageView imageViewV = WormDotsIndicator.v(this.b);
        imageViewV.getClass();
        return imageViewV.getLayoutParams().width;
    }

    public void d(View view, float f) {
        view.getClass();
        ImageView imageViewV = WormDotsIndicator.v(this.b);
        imageViewV.getClass();
        imageViewV.getLayoutParams().width = (int) f;
        ImageView imageViewV2 = WormDotsIndicator.v(this.b);
        imageViewV2.getClass();
        imageViewV2.requestLayout();
    }
}
