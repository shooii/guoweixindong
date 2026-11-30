package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.x13;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {
    public final x13 b;
    public final x13 c;

    public FabTransformationScrimBehavior() {
        this.b = new x13(75L, 150L);
        this.c = new x13(0L, 150L);
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new x13(75L, 150L);
        this.c = new x13(0L, 150L);
    }
}
