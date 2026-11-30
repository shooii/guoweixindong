package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.eb;
import defpackage.fc;
import defpackage.gb;
import defpackage.ib;
import defpackage.ls2;
import defpackage.oc;
import defpackage.sc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MaterialComponentsViewInflater extends sc {
    @Override // defpackage.sc
    public eb c(Context context, AttributeSet attributeSet) {
        return new ls2(context, attributeSet);
    }

    @Override // defpackage.sc
    public gb d(Context context, AttributeSet attributeSet) {
        return new ms2(context, attributeSet);
    }

    @Override // defpackage.sc
    public ib e(Context context, AttributeSet attributeSet) {
        return new os2(context, attributeSet);
    }

    @Override // defpackage.sc
    public fc k(Context context, AttributeSet attributeSet) {
        return new rs2(context, attributeSet);
    }

    @Override // defpackage.sc
    public oc o(Context context, AttributeSet attributeSet) {
        return new vs2(context, attributeSet);
    }
}
