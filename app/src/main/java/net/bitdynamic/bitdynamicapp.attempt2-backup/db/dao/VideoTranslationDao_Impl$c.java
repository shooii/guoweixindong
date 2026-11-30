package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import defpackage.r81;
import net.bitdynamic.bitdynamicapp.model.VideoTranslationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VideoTranslationDao_Impl$c extends r81 {
    public final /* synthetic */ VideoTranslationDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTranslationDao_Impl$c(VideoTranslationDao_Impl videoTranslationDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = videoTranslationDao_Impl;
    }

    @Override // defpackage.r81
    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (VideoTranslationModel) obj);
    }

    public void c(gs4 gs4Var, VideoTranslationModel videoTranslationModel) {
        gs4Var.H(1, videoTranslationModel.getId());
        if (videoTranslationModel.getTitle() == null) {
            gs4Var.M(2);
        } else {
            gs4Var.D(2, videoTranslationModel.getTitle());
        }
        if (videoTranslationModel.getName() == null) {
            gs4Var.M(3);
        } else {
            gs4Var.D(3, videoTranslationModel.getName());
        }
        if (videoTranslationModel.getOriginText() == null) {
            gs4Var.M(4);
        } else {
            gs4Var.D(4, videoTranslationModel.getOriginText());
        }
        if (videoTranslationModel.getTranslateText() == null) {
            gs4Var.M(5);
        } else {
            gs4Var.D(5, videoTranslationModel.getTranslateText());
        }
        if (videoTranslationModel.getOriginLanguage() == null) {
            gs4Var.M(6);
        } else {
            gs4Var.D(6, videoTranslationModel.getOriginLanguage());
        }
        if (videoTranslationModel.getTranslateLanguage() == null) {
            gs4Var.M(7);
        } else {
            gs4Var.D(7, videoTranslationModel.getTranslateLanguage());
        }
        if (videoTranslationModel.getLocation() == null) {
            gs4Var.M(8);
        } else {
            gs4Var.D(8, videoTranslationModel.getLocation());
        }
        gs4Var.H(9, videoTranslationModel.getRecordTime());
        gs4Var.H(10, videoTranslationModel.getDuration());
        gs4Var.H(11, videoTranslationModel.getDataType());
        gs4Var.H(12, videoTranslationModel.getId());
    }

    public String createQuery() {
        return "UPDATE OR ABORT `video_translation` SET `id` = ?,`title` = ?,`name` = ?,`origin_text` = ?,`translate_text` = ?,`origin_language` = ?,`translate_language` = ?,`location` = ?,`record_time` = ?,`duration` = ?,`data_type` = ? WHERE `id` = ?";
    }
}
