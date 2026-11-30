package net.bitdynamic.bitdynamicapp.db;

import defpackage.*;
import android.database.Cursor;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AppDatabase$d extends tz2 {
    public AppDatabase$d(int i, int i2) {
        super(i, i2);
    }

    public void a(cs4 cs4Var) {
        Cursor cursorK = cs4Var.K("PRAGMA table_info(interpretation)");
        HashSet hashSet = new HashSet();
        while (cursorK.moveToNext()) {
            hashSet.add(cursorK.getString(cursorK.getColumnIndexOrThrow("name")));
        }
        cursorK.close();
        if (!hashSet.contains("origin_summary")) {
            cs4Var.t("ALTER TABLE interpretation ADD COLUMN origin_summary TEXT");
        }
        if (hashSet.contains("translate_summary")) {
            return;
        }
        cs4Var.t("ALTER TABLE interpretation ADD COLUMN translate_summary TEXT");
    }
}
