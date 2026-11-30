package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import net.bitdynamic.bitdynamicapp.model.AudioHistoryModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AudioHistoryDao_Impl$a extends s81 {
    public final /* synthetic */ AudioHistoryDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioHistoryDao_Impl$a(AudioHistoryDao_Impl audioHistoryDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = audioHistoryDao_Impl;
    }

    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (AudioHistoryModel) obj);
    }

    public void c(gs4 gs4Var, AudioHistoryModel audioHistoryModel) {
        gs4Var.H(1, audioHistoryModel.getId());
        if (audioHistoryModel.getFileName() == null) {
            gs4Var.M(2);
        } else {
            gs4Var.D(2, audioHistoryModel.getFileName());
        }
        gs4Var.H(3, audioHistoryModel.getRecordTime());
        gs4Var.H(4, audioHistoryModel.getDuration());
    }

    public String createQuery() {
        return "INSERT OR ABORT INTO `audio_history` (`id`,`file_name`,`record_time`,`duration`) VALUES (nullif(?, 0),?,?,?)";
    }
}
