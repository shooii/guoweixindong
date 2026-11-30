package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceDao_Impl$e extends vg4 {
    public final /* synthetic */ DeviceDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDao_Impl$e(DeviceDao_Impl deviceDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = deviceDao_Impl;
    }

    public String createQuery() {
        return "DELETE FROM device";
    }
}
