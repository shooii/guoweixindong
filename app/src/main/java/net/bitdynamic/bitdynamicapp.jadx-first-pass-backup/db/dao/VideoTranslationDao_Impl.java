package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import android.database.Cursor;
import android.os.CancellationSignal;
import defpackage.r81;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.VideoTranslationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class VideoTranslationDao_Impl implements VideoTranslationDao {
    private final v84 __db;
    private final r81 __deletionAdapterOfVideoTranslationModel;
    private final s81 __insertionAdapterOfVideoTranslationModel;
    private final r81 __updateAdapterOfVideoTranslationModel;

    public VideoTranslationDao_Impl(v84 v84Var) {
        this.__db = v84Var;
        this.__insertionAdapterOfVideoTranslationModel = new VideoTranslationDao_Impl$a(this, v84Var);
        this.__deletionAdapterOfVideoTranslationModel = new VideoTranslationDao_Impl$b(this, v84Var);
        this.__updateAdapterOfVideoTranslationModel = new VideoTranslationDao_Impl$c(this, v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.VideoTranslationDao
    public void delete(VideoTranslationModel videoTranslationModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfVideoTranslationModel.handle(videoTranslationModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.VideoTranslationDao
    public List<VideoTranslationModel> getList(int i) throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM video_translation where data_type = ?", 1);
        y84VarE.H(1, i);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "title");
            int iD3 = km0.d(cursorB, "name");
            int iD4 = km0.d(cursorB, "origin_text");
            int iD5 = km0.d(cursorB, "translate_text");
            int iD6 = km0.d(cursorB, "origin_language");
            int iD7 = km0.d(cursorB, "translate_language");
            int iD8 = km0.d(cursorB, "location");
            int iD9 = km0.d(cursorB, "record_time");
            int iD10 = km0.d(cursorB, "duration");
            int iD11 = km0.d(cursorB, "data_type");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                VideoTranslationModel videoTranslationModel = new VideoTranslationModel();
                videoTranslationModel.setId(cursorB.getInt(iD));
                videoTranslationModel.setTitle(cursorB.isNull(iD2) ? null : cursorB.getString(iD2));
                videoTranslationModel.setName(cursorB.isNull(iD3) ? null : cursorB.getString(iD3));
                videoTranslationModel.setOriginText(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                videoTranslationModel.setTranslateText(cursorB.isNull(iD5) ? null : cursorB.getString(iD5));
                videoTranslationModel.setOriginLanguage(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                videoTranslationModel.setTranslateLanguage(cursorB.isNull(iD7) ? null : cursorB.getString(iD7));
                videoTranslationModel.setLocation(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                int i2 = iD;
                y84Var = y84VarE;
                try {
                    videoTranslationModel.setRecordTime(cursorB.getLong(iD9));
                    videoTranslationModel.setDuration(cursorB.getInt(iD10));
                    videoTranslationModel.setDataType(cursorB.getInt(iD11));
                    arrayList.add(videoTranslationModel);
                    iD = i2;
                    y84VarE = y84Var;
                } catch (Throwable th) {
                    th = th;
                    cursorB.close();
                    y84Var.k();
                    throw th;
                }
            }
            cursorB.close();
            y84VarE.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            y84Var = y84VarE;
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.VideoTranslationDao
    public void insert(VideoTranslationModel videoTranslationModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfVideoTranslationModel.insert(videoTranslationModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.VideoTranslationDao
    public void update(VideoTranslationModel videoTranslationModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfVideoTranslationModel.handle(videoTranslationModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
