package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import defpackage.r81;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationDao_Impl$c extends r81 {
    public final /* synthetic */ InterpretationDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterpretationDao_Impl$c(InterpretationDao_Impl interpretationDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = interpretationDao_Impl;
    }

    @Override // defpackage.r81
    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (InterpretationModel) obj);
    }

    public void c(gs4 gs4Var, InterpretationModel interpretationModel) {
        gs4Var.H(1, interpretationModel.getId());
        if (interpretationModel.getOriginText() == null) {
            gs4Var.M(2);
        } else {
            gs4Var.D(2, interpretationModel.getOriginText());
        }
        if (interpretationModel.getTranslateText() == null) {
            gs4Var.M(3);
        } else {
            gs4Var.D(3, interpretationModel.getTranslateText());
        }
        if (interpretationModel.getOriginSummary() == null) {
            gs4Var.M(4);
        } else {
            gs4Var.D(4, interpretationModel.getOriginSummary());
        }
        if (interpretationModel.getTranslateSummary() == null) {
            gs4Var.M(5);
        } else {
            gs4Var.D(5, interpretationModel.getTranslateSummary());
        }
        if (interpretationModel.getOriginLanguage() == null) {
            gs4Var.M(6);
        } else {
            gs4Var.D(6, interpretationModel.getOriginLanguage());
        }
        if (interpretationModel.getTranslateLanguage() == null) {
            gs4Var.M(7);
        } else {
            gs4Var.D(7, interpretationModel.getTranslateLanguage());
        }
        if (interpretationModel.getLocation() == null) {
            gs4Var.M(8);
        } else {
            gs4Var.D(8, interpretationModel.getLocation());
        }
        gs4Var.H(9, interpretationModel.getRecordTime());
        gs4Var.H(10, interpretationModel.getDuration());
        if (interpretationModel.getTopic() == null) {
            gs4Var.M(11);
        } else {
            gs4Var.D(11, interpretationModel.getTopic());
        }
        gs4Var.H(12, interpretationModel.getId());
    }

    public String createQuery() {
        return "UPDATE OR ABORT `interpretation` SET `id` = ?,`origin_text` = ?,`translate_text` = ?,`origin_summary` = ?,`translate_summary` = ?,`origin_language` = ?,`translate_language` = ?,`location` = ?,`record_time` = ?,`duration` = ?,`topic` = ? WHERE `id` = ?";
    }
}
