package com.google.android.datatransport.cct;

import defpackage.a90;
import defpackage.fm;
import defpackage.hl0;
import defpackage.p35;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CctBackendFactory implements fm {
    @Override // defpackage.fm
    public p35 create(hl0 hl0Var) {
        return new a90(hl0Var.b(), hl0Var.e(), hl0Var.d());
    }
}
