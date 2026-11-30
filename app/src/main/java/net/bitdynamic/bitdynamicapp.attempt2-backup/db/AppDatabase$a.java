package net.bitdynamic.bitdynamicapp.db;

import defpackage.*;
import android.database.Cursor;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AppDatabase$a extends tz2 {
    public AppDatabase$a(int i, int i2) {
        super(i, i2);
    }

    public void a(cs4 cs4Var) {
        Cursor cursorK = cs4Var.K("PRAGMA table_info(ai_meeting)");
        HashSet hashSet = new HashSet();
        while (cursorK.moveToNext()) {
            hashSet.add(cursorK.getString(cursorK.getColumnIndexOrThrow("name")));
        }
        cursorK.close();
        if (!hashSet.contains("location")) {
            cs4Var.t("ALTER TABLE ai_meeting ADD COLUMN location TEXT");
        }
        if (hashSet.contains("img_url_list")) {
            return;
        }
        cs4Var.t("ALTER TABLE ai_meeting ADD COLUMN img_url_list TEXT");
    }
}
