package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import defpackage.r81;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationDao_Impl$b extends r81 {
    public final /* synthetic */ InterpretationDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterpretationDao_Impl$b(InterpretationDao_Impl interpretationDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = interpretationDao_Impl;
    }

    @Override // defpackage.r81
    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (InterpretationModel) obj);
    }

    public void c(gs4 gs4Var, InterpretationModel interpretationModel) {
        gs4Var.H(1, interpretationModel.getId());
    }

    public String createQuery() {
        return "DELETE FROM `interpretation` WHERE `id` = ?";
    }
}
