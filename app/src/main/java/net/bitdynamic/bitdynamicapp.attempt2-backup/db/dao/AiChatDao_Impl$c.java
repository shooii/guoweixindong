package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import defpackage.r81;
import net.bitdynamic.bitdynamicapp.model.AiChatModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiChatDao_Impl$c extends r81 {
    public final /* synthetic */ AiChatDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiChatDao_Impl$c(AiChatDao_Impl aiChatDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = aiChatDao_Impl;
    }

    @Override // defpackage.r81
    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (AiChatModel) obj);
    }

    public void c(gs4 gs4Var, AiChatModel aiChatModel) {
        gs4Var.H(1, aiChatModel.getId());
        if (aiChatModel.getUserMessage() == null) {
            gs4Var.M(2);
        } else {
            gs4Var.D(2, aiChatModel.getUserMessage());
        }
        if (aiChatModel.getAiMessage() == null) {
            gs4Var.M(3);
        } else {
            gs4Var.D(3, aiChatModel.getAiMessage());
        }
        gs4Var.H(4, aiChatModel.getRecordTime());
        gs4Var.H(5, aiChatModel.getId());
    }

    public String createQuery() {
        return "UPDATE OR ABORT `ai_chat` SET `id` = ?,`user_message` = ?,`ai_message` = ?,`record_time` = ? WHERE `id` = ?";
    }
}
