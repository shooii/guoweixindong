package com.bluetrum.devicemanager.db;

import defpackage.gs4;
import defpackage.v84;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b extends r81 {
    public b(v84 v84Var) {
        super(v84Var);
    }

    public final void bind(gs4 gs4Var, Object obj) {
        BaseDevice baseDevice = (BaseDevice) obj;
        if (baseDevice.getAddress() == null) {
            gs4Var.M(1);
        } else {
            gs4Var.D(1, baseDevice.getAddress());
        }
    }

    public final String createQuery() {
        return "DELETE FROM `base_device` WHERE `address` = ?";
    }
}
