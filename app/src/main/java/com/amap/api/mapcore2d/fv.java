package com.amap.api.mapcore2d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fv extends fu {
    private Context b;
    private boolean c;

    public fv(Context context, boolean z) {
        this.b = context;
        this.c = z;
    }

    @Override // com.amap.api.mapcore2d.fu
    public boolean a() {
        return cu.r(this.b) == 1 || this.c;
    }
}
