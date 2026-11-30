package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import defpackage.r81;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingDao_Impl$d extends r81 {
    public final /* synthetic */ AiMeetingDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiMeetingDao_Impl$d(AiMeetingDao_Impl aiMeetingDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = aiMeetingDao_Impl;
    }

    @Override // defpackage.r81
    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (AiMeetingModel) obj);
    }

    public void c(gs4 gs4Var, AiMeetingModel aiMeetingModel) {
        gs4Var.H(1, aiMeetingModel.getId());
        if (aiMeetingModel.getTitle() == null) {
            gs4Var.M(2);
        } else {
            gs4Var.D(2, aiMeetingModel.getTitle());
        }
        if (aiMeetingModel.getContent() == null) {
            gs4Var.M(3);
        } else {
            gs4Var.D(3, aiMeetingModel.getContent());
        }
        if (aiMeetingModel.getLanguage() == null) {
            gs4Var.M(4);
        } else {
            gs4Var.D(4, aiMeetingModel.getLanguage());
        }
        gs4Var.H(5, aiMeetingModel.getTime());
        if (aiMeetingModel.getFileName() == null) {
            gs4Var.M(6);
        } else {
            gs4Var.D(6, aiMeetingModel.getFileName());
        }
        gs4Var.H(7, aiMeetingModel.getDuration());
        if (aiMeetingModel.getSummary() == null) {
            gs4Var.M(8);
        } else {
            gs4Var.D(8, aiMeetingModel.getSummary());
        }
        if (aiMeetingModel.getLocation() == null) {
            gs4Var.M(9);
        } else {
            gs4Var.D(9, aiMeetingModel.getLocation());
        }
        if (aiMeetingModel.getImgUrlList() == null) {
            gs4Var.M(10);
        } else {
            gs4Var.D(10, aiMeetingModel.getImgUrlList());
        }
        gs4Var.H(11, aiMeetingModel.getId());
    }

    public String createQuery() {
        return "UPDATE OR ABORT `ai_meeting` SET `id` = ?,`title` = ?,`content` = ?,`language` = ?,`time` = ?,`file_name` = ?,`duration` = ?,`summary` = ?,`location` = ?,`img_url_list` = ? WHERE `id` = ?";
    }
}
