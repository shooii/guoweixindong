package net.bitdynamic.bitdynamicapp.db;

import defpackage.*;
import android.content.Context;
import net.bitdynamic.bitdynamicapp.db.dao.AiChatDao;
import net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao;
import net.bitdynamic.bitdynamicapp.db.dao.AudioHistoryDao;
import net.bitdynamic.bitdynamicapp.db.dao.DeviceDao;
import net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao;
import net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao;
import net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao;
import net.bitdynamic.bitdynamicapp.db.dao.VideoTranslationDao;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class AppDatabase extends v84 {
    private static volatile AppDatabase INSTANCE;
    public static final tz2 MIGRATION_1_2 = new AppDatabase$a(1, 2);
    public static final tz2 MIGRATION_2_3 = new AppDatabase$b(2, 3);
    public static final tz2 MIGRATION_3_4 = new AppDatabase$c(3, 4);
    public static final tz2 MIGRATION_4_5 = new AppDatabase$d(4, 5);
    public static final tz2 MIGRATION_5_6 = new AppDatabase$e(5, 6);
    public static final tz2 MIGRATION_6_7 = new AppDatabase$f(6, 7);
    public static final tz2 MIGRATION_7_8 = new AppDatabase$g(7, 8);
    public static final tz2 MIGRATION_8_9 = new AppDatabase$h(8, 9);

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = (AppDatabase) r84.a(context.getApplicationContext(), AppDatabase.class, "roomDataBase").a(new tz2[]{MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6, MIGRATION_6_7, MIGRATION_7_8, MIGRATION_8_9}).c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    public abstract AiChatDao aiChatDao();

    public abstract AiMeetingDao aiMeetingDao();

    public abstract AudioHistoryDao audioHistoryDao();

    public abstract DeviceDao deviceDao();

    public abstract DialRecentDao dialRecentDao();

    public abstract FaceDialogueDao faceDialogueDao();

    public abstract InterpretationDao interpretationDao();

    public abstract VideoTranslationDao videoTranslationDao();
}
