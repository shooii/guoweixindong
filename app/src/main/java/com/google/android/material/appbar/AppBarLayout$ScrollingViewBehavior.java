package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.o24;
import defpackage.sz1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AppBarLayout$ScrollingViewBehavior extends sz1 {
    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o24.W0);
        a(typedArrayObtainStyledAttributes.getDimensionPixelSize(o24.X0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public AppBarLayout$ScrollingViewBehavior() {
    }
}
