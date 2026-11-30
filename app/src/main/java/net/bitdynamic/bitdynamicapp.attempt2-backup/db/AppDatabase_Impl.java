package net.bitdynamic.bitdynamicapp.db;

import defpackage.*;
import androidx.room.c;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.bitdynamic.bitdynamicapp.db.dao.AiChatDao;
import net.bitdynamic.bitdynamicapp.db.dao.AiChatDao_Impl;
import net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao;
import net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao_Impl;
import net.bitdynamic.bitdynamicapp.db.dao.AudioHistoryDao;
import net.bitdynamic.bitdynamicapp.db.dao.AudioHistoryDao_Impl;
import net.bitdynamic.bitdynamicapp.db.dao.DeviceDao;
import net.bitdynamic.bitdynamicapp.db.dao.DeviceDao_Impl;
import net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao;
import net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao_Impl;
import net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao;
import net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao_Impl;
import net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao;
import net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao_Impl;
import net.bitdynamic.bitdynamicapp.db.dao.VideoTranslationDao;
import net.bitdynamic.bitdynamicapp.db.dao.VideoTranslationDao_Impl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AppDatabase_Impl extends AppDatabase {
    private volatile AiChatDao _aiChatDao;
    private volatile AiMeetingDao _aiMeetingDao;
    private volatile AudioHistoryDao _audioHistoryDao;
    private volatile DeviceDao _deviceDao;
    private volatile DialRecentDao _dialRecentDao;
    private volatile FaceDialogueDao _faceDialogueDao;
    private volatile InterpretationDao _interpretationDao;
    private volatile VideoTranslationDao _videoTranslationDao;

    public static /* synthetic */ List access$000(AppDatabase_Impl appDatabase_Impl) {
        return ((v84) appDatabase_Impl).mCallbacks;
    }

    public static /* synthetic */ List access$100(AppDatabase_Impl appDatabase_Impl) {
        return ((v84) appDatabase_Impl).mCallbacks;
    }

    public static /* synthetic */ List access$1000(AppDatabase_Impl appDatabase_Impl) {
        return ((v84) appDatabase_Impl).mCallbacks;
    }

    public static /* synthetic */ List access$200(AppDatabase_Impl appDatabase_Impl) {
        return ((v84) appDatabase_Impl).mCallbacks;
    }

    public static /* synthetic */ List access$300(AppDatabase_Impl appDatabase_Impl) {
        return ((v84) appDatabase_Impl).mCallbacks;
    }

    public static /* synthetic */ List access$400(AppDatabase_Impl appDatabase_Impl) {
        return ((v84) appDatabase_Impl).mCallbacks;
    }

    public static /* synthetic */ List access$500(AppDatabase_Impl appDatabase_Impl) {
        return ((v84) appDatabase_Impl).mCallbacks;
    }

    public static /* synthetic */ cs4 access$602(AppDatabase_Impl appDatabase_Impl, cs4 cs4Var) {
        ((v84) appDatabase_Impl).mDatabase = cs4Var;
        return cs4Var;
    }

    public static /* synthetic */ void access$700(AppDatabase_Impl appDatabase_Impl, cs4 cs4Var) {
        appDatabase_Impl.internalInitInvalidationTracker(cs4Var);
    }

    public static /* synthetic */ List access$800(AppDatabase_Impl appDatabase_Impl) {
        return ((v84) appDatabase_Impl).mCallbacks;
    }

    public static /* synthetic */ List access$900(AppDatabase_Impl appDatabase_Impl) {
        return ((v84) appDatabase_Impl).mCallbacks;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.AppDatabase
    public AiChatDao aiChatDao() {
        AiChatDao aiChatDao;
        if (this._aiChatDao != null) {
            return this._aiChatDao;
        }
        synchronized (this) {
            try {
                if (this._aiChatDao == null) {
                    this._aiChatDao = new AiChatDao_Impl(this);
                }
                aiChatDao = this._aiChatDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aiChatDao;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.AppDatabase
    public AiMeetingDao aiMeetingDao() {
        AiMeetingDao aiMeetingDao;
        if (this._aiMeetingDao != null) {
            return this._aiMeetingDao;
        }
        synchronized (this) {
            try {
                if (this._aiMeetingDao == null) {
                    this._aiMeetingDao = new AiMeetingDao_Impl(this);
                }
                aiMeetingDao = this._aiMeetingDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aiMeetingDao;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.AppDatabase
    public AudioHistoryDao audioHistoryDao() {
        AudioHistoryDao audioHistoryDao;
        if (this._audioHistoryDao != null) {
            return this._audioHistoryDao;
        }
        synchronized (this) {
            try {
                if (this._audioHistoryDao == null) {
                    this._audioHistoryDao = new AudioHistoryDao_Impl(this);
                }
                audioHistoryDao = this._audioHistoryDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return audioHistoryDao;
    }

    public void clearAllTables() {
        super.assertNotMainThread();
        cs4 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.t("DELETE FROM `ai_meeting`");
            writableDatabase.t("DELETE FROM `interpretation`");
            writableDatabase.t("DELETE FROM `face_dialogue`");
            writableDatabase.t("DELETE FROM `ai_chat`");
            writableDatabase.t("DELETE FROM `device`");
            writableDatabase.t("DELETE FROM `video_translation`");
            writableDatabase.t("DELETE FROM `dial_recent`");
            writableDatabase.t("DELETE FROM `audio_history`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.K("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.O()) {
                writableDatabase.t("VACUUM");
            }
        }
    }

    public c createInvalidationTracker() {
        return new c(this, new HashMap(0), new HashMap(0), new String[]{"ai_meeting", "interpretation", "face_dialogue", "ai_chat", "device", "video_translation", "dial_recent", "audio_history"});
    }

    public ds4 createOpenHelper(wn0 wn0Var) {
        return wn0Var.a.a(ds4$b.a(wn0Var.b).c(wn0Var.c).b(new x84(wn0Var, new AppDatabase_Impl$a(this, 9), "a62f5000027fd523fa10b7a679db8586", "b4a51b3c669ece735f3ece242c9c38c6")).a());
    }

    @Override // net.bitdynamic.bitdynamicapp.db.AppDatabase
    public DeviceDao deviceDao() {
        DeviceDao deviceDao;
        if (this._deviceDao != null) {
            return this._deviceDao;
        }
        synchronized (this) {
            try {
                if (this._deviceDao == null) {
                    this._deviceDao = new DeviceDao_Impl(this);
                }
                deviceDao = this._deviceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return deviceDao;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.AppDatabase
    public DialRecentDao dialRecentDao() {
        DialRecentDao dialRecentDao;
        if (this._dialRecentDao != null) {
            return this._dialRecentDao;
        }
        synchronized (this) {
            try {
                if (this._dialRecentDao == null) {
                    this._dialRecentDao = new DialRecentDao_Impl(this);
                }
                dialRecentDao = this._dialRecentDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dialRecentDao;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.AppDatabase
    public FaceDialogueDao faceDialogueDao() {
        FaceDialogueDao faceDialogueDao;
        if (this._faceDialogueDao != null) {
            return this._faceDialogueDao;
        }
        synchronized (this) {
            try {
                if (this._faceDialogueDao == null) {
                    this._faceDialogueDao = new FaceDialogueDao_Impl(this);
                }
                faceDialogueDao = this._faceDialogueDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return faceDialogueDao;
    }

    public List<tz2> getAutoMigrations(Map<Class<Object>, Object> map) {
        return Arrays.asList(new tz2[0]);
    }

    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(AiMeetingDao.class, AiMeetingDao_Impl.getRequiredConverters());
        map.put(InterpretationDao.class, InterpretationDao_Impl.getRequiredConverters());
        map.put(FaceDialogueDao.class, FaceDialogueDao_Impl.getRequiredConverters());
        map.put(AiChatDao.class, AiChatDao_Impl.getRequiredConverters());
        map.put(DeviceDao.class, DeviceDao_Impl.getRequiredConverters());
        map.put(VideoTranslationDao.class, VideoTranslationDao_Impl.getRequiredConverters());
        map.put(DialRecentDao.class, DialRecentDao_Impl.getRequiredConverters());
        map.put(AudioHistoryDao.class, AudioHistoryDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.AppDatabase
    public InterpretationDao interpretationDao() {
        InterpretationDao interpretationDao;
        if (this._interpretationDao != null) {
            return this._interpretationDao;
        }
        synchronized (this) {
            try {
                if (this._interpretationDao == null) {
                    this._interpretationDao = new InterpretationDao_Impl(this);
                }
                interpretationDao = this._interpretationDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interpretationDao;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.AppDatabase
    public VideoTranslationDao videoTranslationDao() {
        VideoTranslationDao videoTranslationDao;
        if (this._videoTranslationDao != null) {
            return this._videoTranslationDao;
        }
        synchronized (this) {
            try {
                if (this._videoTranslationDao == null) {
                    this._videoTranslationDao = new VideoTranslationDao_Impl(this);
                }
                videoTranslationDao = this._videoTranslationDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return videoTranslationDao;
    }
}
