package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ei extends eh {
    private Context a;
    private boolean b = false;

    public ei(Context context) {
        this.a = context;
    }

    @Override // com.amap.api.col.s.eh
    public final boolean a() {
        return bv.n(this.a) == 1 || this.b;
    }
}
