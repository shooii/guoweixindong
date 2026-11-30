package com.tbuonomo.viewpagerdotsindicator;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import defpackage.lj5;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class WormDotsIndicator$a extends cm3 {
    public final /* synthetic */ WormDotsIndicator c;

    public WormDotsIndicator$a(WormDotsIndicator wormDotsIndicator) {
        this.c = wormDotsIndicator;
    }

    public int a() {
        return this.c.a.size();
    }

    public void c(int i, int i2, float f) {
        float dotsSize;
        ViewParent parent = ((ImageView) this.c.a.get(i)).getParent();
        if (parent == null) {
            lj5.a("null cannot be cast to non-null type android.view.ViewGroup");
            return;
        }
        float left = ((ViewGroup) parent).getLeft();
        ArrayList arrayList = this.c.a;
        if (i2 != -1) {
            i = i2;
        }
        ViewParent parent2 = ((ImageView) arrayList.get(i)).getParent();
        if (parent2 == null) {
            lj5.a("null cannot be cast to non-null type android.view.ViewGroup");
            return;
        }
        float left2 = ((ViewGroup) parent2).getLeft();
        if (0.0f <= f && f <= 0.1f) {
            dotsSize = this.c.getDotsSize();
        } else if (0.1f > f || f > 0.9f) {
            left = left2;
            dotsSize = this.c.getDotsSize();
        } else {
            dotsSize = (left2 - left) + this.c.getDotsSize();
        }
        xl4 xl4VarX = WormDotsIndicator.x(this.c);
        if (xl4VarX != null) {
            xl4VarX.k(left);
        }
        xl4 xl4VarW = WormDotsIndicator.w(this.c);
        if (xl4VarW != null) {
            xl4VarW.k(dotsSize);
        }
    }

    public void d(int i) {
    }
}
