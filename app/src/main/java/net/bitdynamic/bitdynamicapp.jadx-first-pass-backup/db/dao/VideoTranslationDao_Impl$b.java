package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import defpackage.r81;
import net.bitdynamic.bitdynamicapp.model.VideoTranslationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VideoTranslationDao_Impl$b extends r81 {
    public final /* synthetic */ VideoTranslationDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTranslationDao_Impl$b(VideoTranslationDao_Impl videoTranslationDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = videoTranslationDao_Impl;
    }

    @Override // defpackage.r81
    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (VideoTranslationModel) obj);
    }

    public void c(gs4 gs4Var, VideoTranslationModel videoTranslationModel) {
        gs4Var.H(1, videoTranslationModel.getId());
    }

    public String createQuery() {
        return "DELETE FROM `video_translation` WHERE `id` = ?";
    }
}
