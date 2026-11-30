package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaceDialogueDao_Impl$a extends s81 {
    public final /* synthetic */ FaceDialogueDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceDialogueDao_Impl$a(FaceDialogueDao_Impl faceDialogueDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = faceDialogueDao_Impl;
    }

    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (FaceDialogueModel) obj);
    }

    public void c(gs4 gs4Var, FaceDialogueModel faceDialogueModel) {
        gs4Var.H(1, faceDialogueModel.getId());
        gs4Var.H(2, faceDialogueModel.getMode());
        gs4Var.H(3, faceDialogueModel.getSide());
        if (faceDialogueModel.getOriginText() == null) {
            gs4Var.M(4);
        } else {
            gs4Var.D(4, faceDialogueModel.getOriginText());
        }
        if (faceDialogueModel.getTranslateText() == null) {
            gs4Var.M(5);
        } else {
            gs4Var.D(5, faceDialogueModel.getTranslateText());
        }
        gs4Var.H(6, faceDialogueModel.getRecordTime());
    }

    public String createQuery() {
        return "INSERT OR ABORT INTO `face_dialogue` (`id`,`mode`,`side`,`origin_text`,`translate_text`,`record_time`) VALUES (nullif(?, 0),?,?,?,?,?)";
    }
}
