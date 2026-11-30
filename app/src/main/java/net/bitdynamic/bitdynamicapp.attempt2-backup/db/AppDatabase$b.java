package net.bitdynamic.bitdynamicapp.db;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AppDatabase$b extends tz2 {
    public AppDatabase$b(int i, int i2) {
        super(i, i2);
    }

    public void a(cs4 cs4Var) {
        cs4Var.t("CREATE TABLE IF NOT EXISTS `device` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `ble_address` TEXT, `address` TEXT, `icon_url` TEXT, `model_url` TEXT)");
    }
}
