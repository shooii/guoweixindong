package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import android.database.Cursor;
import android.os.CancellationSignal;
import defpackage.r81;
import io.netty.handler.codec.rtsp.RtspHeaders.Values;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AiMeetingDao_Impl implements AiMeetingDao {
    private final v84 __db;
    private final r81 __deletionAdapterOfAiMeetingModel;
    private final s81 __insertionAdapterOfAiMeetingModel;
    private final s81 __insertionAdapterOfAiMeetingModel_1;
    private final r81 __updateAdapterOfAiMeetingModel;

    public AiMeetingDao_Impl(v84 v84Var) {
        this.__db = v84Var;
        this.__insertionAdapterOfAiMeetingModel = new AiMeetingDao_Impl$a(this, v84Var);
        this.__insertionAdapterOfAiMeetingModel_1 = new AiMeetingDao_Impl$b(this, v84Var);
        this.__deletionAdapterOfAiMeetingModel = new AiMeetingDao_Impl$c(this, v84Var);
        this.__updateAdapterOfAiMeetingModel = new AiMeetingDao_Impl$d(this, v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public void delete(AiMeetingModel aiMeetingModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfAiMeetingModel.handle(aiMeetingModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public List<AiMeetingModel> getAll() throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM ai_meeting ORDER BY id DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        String str = null;
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "title");
            int iD3 = km0.d(cursorB, "content");
            int iD4 = km0.d(cursorB, "language");
            int iD5 = km0.d(cursorB, RtspHeaders.Values.TIME);
            int iD6 = km0.d(cursorB, "file_name");
            int iD7 = km0.d(cursorB, "duration");
            int iD8 = km0.d(cursorB, "summary");
            int iD9 = km0.d(cursorB, "location");
            int iD10 = km0.d(cursorB, "img_url_list");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                int i = iD2;
                y84Var = y84VarE;
                try {
                    AiMeetingModel aiMeetingModel = new AiMeetingModel(cursorB.isNull(iD2) ? str : cursorB.getString(iD2), cursorB.isNull(iD3) ? str : cursorB.getString(iD3), cursorB.getLong(iD5));
                    aiMeetingModel.setId(cursorB.getInt(iD));
                    aiMeetingModel.setLanguage(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                    aiMeetingModel.setFileName(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                    aiMeetingModel.setDuration(cursorB.getInt(iD7));
                    aiMeetingModel.setSummary(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                    aiMeetingModel.setLocation(cursorB.isNull(iD9) ? null : cursorB.getString(iD9));
                    aiMeetingModel.setImgUrlList(cursorB.isNull(iD10) ? null : cursorB.getString(iD10));
                    arrayList.add(aiMeetingModel);
                    iD2 = i;
                    y84VarE = y84Var;
                    str = null;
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public List<AiMeetingModel> getByContent(String str) throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM ai_meeting where content = ?", 1);
        if (str == null) {
            y84VarE.M(1);
        } else {
            y84VarE.D(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        String str2 = null;
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "title");
            int iD3 = km0.d(cursorB, "content");
            int iD4 = km0.d(cursorB, "language");
            int iD5 = km0.d(cursorB, RtspHeaders.Values.TIME);
            int iD6 = km0.d(cursorB, "file_name");
            int iD7 = km0.d(cursorB, "duration");
            int iD8 = km0.d(cursorB, "summary");
            int iD9 = km0.d(cursorB, "location");
            int iD10 = km0.d(cursorB, "img_url_list");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                int i = iD2;
                y84Var = y84VarE;
                try {
                    AiMeetingModel aiMeetingModel = new AiMeetingModel(cursorB.isNull(iD2) ? str2 : cursorB.getString(iD2), cursorB.isNull(iD3) ? str2 : cursorB.getString(iD3), cursorB.getLong(iD5));
                    aiMeetingModel.setId(cursorB.getInt(iD));
                    aiMeetingModel.setLanguage(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                    aiMeetingModel.setFileName(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                    aiMeetingModel.setDuration(cursorB.getInt(iD7));
                    aiMeetingModel.setSummary(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                    aiMeetingModel.setLocation(cursorB.isNull(iD9) ? null : cursorB.getString(iD9));
                    aiMeetingModel.setImgUrlList(cursorB.isNull(iD10) ? null : cursorB.getString(iD10));
                    arrayList.add(aiMeetingModel);
                    iD2 = i;
                    y84VarE = y84Var;
                    str2 = null;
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public List<AiMeetingModel> getByTime(long j) throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM ai_meeting where time = ?", 1);
        y84VarE.H(1, j);
        this.__db.assertNotSuspendingTransaction();
        String str = null;
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "title");
            int iD3 = km0.d(cursorB, "content");
            int iD4 = km0.d(cursorB, "language");
            int iD5 = km0.d(cursorB, RtspHeaders.Values.TIME);
            int iD6 = km0.d(cursorB, "file_name");
            int iD7 = km0.d(cursorB, "duration");
            int iD8 = km0.d(cursorB, "summary");
            int iD9 = km0.d(cursorB, "location");
            int iD10 = km0.d(cursorB, "img_url_list");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                int i = iD2;
                y84Var = y84VarE;
                try {
                    AiMeetingModel aiMeetingModel = new AiMeetingModel(cursorB.isNull(iD2) ? str : cursorB.getString(iD2), cursorB.isNull(iD3) ? str : cursorB.getString(iD3), cursorB.getLong(iD5));
                    aiMeetingModel.setId(cursorB.getInt(iD));
                    aiMeetingModel.setLanguage(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                    aiMeetingModel.setFileName(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                    aiMeetingModel.setDuration(cursorB.getInt(iD7));
                    aiMeetingModel.setSummary(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                    aiMeetingModel.setLocation(cursorB.isNull(iD9) ? null : cursorB.getString(iD9));
                    aiMeetingModel.setImgUrlList(cursorB.isNull(iD10) ? null : cursorB.getString(iD10));
                    arrayList.add(aiMeetingModel);
                    iD2 = i;
                    y84VarE = y84Var;
                    str = null;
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public List<AiMeetingModel> getByTitle(String str) throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM ai_meeting where title = ?", 1);
        if (str == null) {
            y84VarE.M(1);
        } else {
            y84VarE.D(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        String str2 = null;
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "title");
            int iD3 = km0.d(cursorB, "content");
            int iD4 = km0.d(cursorB, "language");
            int iD5 = km0.d(cursorB, RtspHeaders.Values.TIME);
            int iD6 = km0.d(cursorB, "file_name");
            int iD7 = km0.d(cursorB, "duration");
            int iD8 = km0.d(cursorB, "summary");
            int iD9 = km0.d(cursorB, "location");
            int iD10 = km0.d(cursorB, "img_url_list");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                int i = iD2;
                y84Var = y84VarE;
                try {
                    AiMeetingModel aiMeetingModel = new AiMeetingModel(cursorB.isNull(iD2) ? str2 : cursorB.getString(iD2), cursorB.isNull(iD3) ? str2 : cursorB.getString(iD3), cursorB.getLong(iD5));
                    aiMeetingModel.setId(cursorB.getInt(iD));
                    aiMeetingModel.setLanguage(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                    aiMeetingModel.setFileName(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                    aiMeetingModel.setDuration(cursorB.getInt(iD7));
                    aiMeetingModel.setSummary(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                    aiMeetingModel.setLocation(cursorB.isNull(iD9) ? null : cursorB.getString(iD9));
                    aiMeetingModel.setImgUrlList(cursorB.isNull(iD10) ? null : cursorB.getString(iD10));
                    arrayList.add(aiMeetingModel);
                    iD2 = i;
                    y84VarE = y84Var;
                    str2 = null;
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public List<AiMeetingModel> getLimit(int i, int i2) throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM ai_meeting ORDER BY id DESC LIMIT ? OFFSET ?", 2);
        y84VarE.H(1, i);
        y84VarE.H(2, i2);
        this.__db.assertNotSuspendingTransaction();
        String str = null;
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "title");
            int iD3 = km0.d(cursorB, "content");
            int iD4 = km0.d(cursorB, "language");
            int iD5 = km0.d(cursorB, RtspHeaders.Values.TIME);
            int iD6 = km0.d(cursorB, "file_name");
            int iD7 = km0.d(cursorB, "duration");
            int iD8 = km0.d(cursorB, "summary");
            int iD9 = km0.d(cursorB, "location");
            int iD10 = km0.d(cursorB, "img_url_list");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                int i3 = iD2;
                y84Var = y84VarE;
                try {
                    AiMeetingModel aiMeetingModel = new AiMeetingModel(cursorB.isNull(iD2) ? str : cursorB.getString(iD2), cursorB.isNull(iD3) ? str : cursorB.getString(iD3), cursorB.getLong(iD5));
                    aiMeetingModel.setId(cursorB.getInt(iD));
                    aiMeetingModel.setLanguage(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                    aiMeetingModel.setFileName(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                    aiMeetingModel.setDuration(cursorB.getInt(iD7));
                    aiMeetingModel.setSummary(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                    aiMeetingModel.setLocation(cursorB.isNull(iD9) ? null : cursorB.getString(iD9));
                    aiMeetingModel.setImgUrlList(cursorB.isNull(iD10) ? null : cursorB.getString(iD10));
                    arrayList.add(aiMeetingModel);
                    iD2 = i3;
                    y84VarE = y84Var;
                    str = null;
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public Long getTotalNum() {
        y84 y84VarE = y84.e("SELECT COUNT(*) FROM ai_meeting", 0);
        this.__db.assertNotSuspendingTransaction();
        Long lValueOf = null;
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            if (cursorB.moveToFirst() && !cursorB.isNull(0)) {
                lValueOf = Long.valueOf(cursorB.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public void insert(AiMeetingModel aiMeetingModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAiMeetingModel.insert(aiMeetingModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public void update(AiMeetingModel aiMeetingModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfAiMeetingModel.handle(aiMeetingModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao
    public void insert(List<AiMeetingModel> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAiMeetingModel_1.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
