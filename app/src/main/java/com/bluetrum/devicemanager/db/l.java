package com.bluetrum.devicemanager.db;

import defpackage.v84;
import defpackage.vg4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l extends vg4 {
    public l(v84 v84Var) {
        super(v84Var);
    }

    @Override // defpackage.vg4
    public final String createQuery() {
        return "UPDATE block_record SET block_time = ? WHERE address = ?";
    }
}
