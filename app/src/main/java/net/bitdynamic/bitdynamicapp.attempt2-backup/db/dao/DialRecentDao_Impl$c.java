package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import defpackage.r81;
import net.bitdynamic.bitdynamicapp.model.DialRecentModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DialRecentDao_Impl$c extends r81 {
    public final /* synthetic */ DialRecentDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialRecentDao_Impl$c(DialRecentDao_Impl dialRecentDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = dialRecentDao_Impl;
    }

    @Override // defpackage.r81
    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (DialRecentModel) obj);
    }

    public void c(gs4 gs4Var, DialRecentModel dialRecentModel) {
        gs4Var.H(1, dialRecentModel.id);
        String str = dialRecentModel.phone;
        if (str == null) {
            gs4Var.M(2);
        } else {
            gs4Var.D(2, str);
        }
        gs4Var.H(3, dialRecentModel.getRecordTime());
        gs4Var.H(4, dialRecentModel.id);
    }

    public String createQuery() {
        return "UPDATE OR ABORT `dial_recent` SET `id` = ?,`phone` = ?,`record_time` = ? WHERE `id` = ?";
    }
}
