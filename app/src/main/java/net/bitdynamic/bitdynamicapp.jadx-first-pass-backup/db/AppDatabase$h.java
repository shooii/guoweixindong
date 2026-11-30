package net.bitdynamic.bitdynamicapp.db;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AppDatabase$h extends tz2 {
    public AppDatabase$h(int i, int i2) {
        super(i, i2);
    }

    public void a(cs4 cs4Var) {
        cs4Var.t("CREATE TABLE IF NOT EXISTS `audio_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `file_name` TEXT, `record_time` INTEGER NOT NULL DEFAULT 0, `duration` INTEGER NOT NULL DEFAULT 0)");
    }
}
