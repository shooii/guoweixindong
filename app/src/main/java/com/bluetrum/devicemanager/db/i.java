package com.bluetrum.devicemanager.db;

import defpackage.gs4;
import defpackage.v84;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i extends r81 {
    public i(v84 v84Var) {
        super(v84Var);
    }

    public final void bind(gs4 gs4Var, Object obj) {
        BlockRecord blockRecord = (BlockRecord) obj;
        if (blockRecord.getAddress() == null) {
            gs4Var.M(1);
        } else {
            gs4Var.D(1, blockRecord.getAddress());
        }
        gs4Var.H(2, blockRecord.getBlockTime());
        if (blockRecord.getAddress() == null) {
            gs4Var.M(3);
        } else {
            gs4Var.D(3, blockRecord.getAddress());
        }
    }

    public final String createQuery() {
        return "UPDATE OR REPLACE `block_record` SET `address` = ?,`block_time` = ? WHERE `address` = ?";
    }
}
