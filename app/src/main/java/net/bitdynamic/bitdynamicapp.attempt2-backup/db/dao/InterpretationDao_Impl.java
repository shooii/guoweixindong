package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import android.database.Cursor;
import android.os.CancellationSignal;
import defpackage.r81;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class InterpretationDao_Impl implements InterpretationDao {
    private final v84 __db;
    private final r81 __deletionAdapterOfInterpretationModel;
    private final s81 __insertionAdapterOfInterpretationModel;
    private final r81 __updateAdapterOfInterpretationModel;

    public InterpretationDao_Impl(v84 v84Var) {
        this.__db = v84Var;
        this.__insertionAdapterOfInterpretationModel = new InterpretationDao_Impl$a(this, v84Var);
        this.__deletionAdapterOfInterpretationModel = new InterpretationDao_Impl$b(this, v84Var);
        this.__updateAdapterOfInterpretationModel = new InterpretationDao_Impl$c(this, v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao
    public void delete(InterpretationModel interpretationModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfInterpretationModel.handle(interpretationModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao
    public List<InterpretationModel> getAll() throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM interpretation WHERE origin_text IS NOT 'call_1' ORDER BY id DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "origin_text");
            int iD3 = km0.d(cursorB, "translate_text");
            int iD4 = km0.d(cursorB, "origin_summary");
            int iD5 = km0.d(cursorB, "translate_summary");
            int iD6 = km0.d(cursorB, "origin_language");
            int iD7 = km0.d(cursorB, "translate_language");
            int iD8 = km0.d(cursorB, "location");
            int iD9 = km0.d(cursorB, "record_time");
            int iD10 = km0.d(cursorB, "duration");
            int iD11 = km0.d(cursorB, "topic");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                InterpretationModel interpretationModel = new InterpretationModel();
                interpretationModel.setId(cursorB.getInt(iD));
                interpretationModel.setOriginText(cursorB.isNull(iD2) ? null : cursorB.getString(iD2));
                interpretationModel.setTranslateText(cursorB.isNull(iD3) ? null : cursorB.getString(iD3));
                interpretationModel.setOriginSummary(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                interpretationModel.setTranslateSummary(cursorB.isNull(iD5) ? null : cursorB.getString(iD5));
                interpretationModel.setOriginLanguage(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                interpretationModel.setTranslateLanguage(cursorB.isNull(iD7) ? null : cursorB.getString(iD7));
                interpretationModel.setLocation(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                int i = iD;
                y84Var = y84VarE;
                try {
                    interpretationModel.setRecordTime(cursorB.getLong(iD9));
                    interpretationModel.setDuration(cursorB.getInt(iD10));
                    interpretationModel.setTopic(cursorB.isNull(iD11) ? null : cursorB.getString(iD11));
                    arrayList.add(interpretationModel);
                    y84VarE = y84Var;
                    iD = i;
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao
    public List<InterpretationModel> getById(int i) throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM interpretation where id = ?", 1);
        y84VarE.H(1, i);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "origin_text");
            int iD3 = km0.d(cursorB, "translate_text");
            int iD4 = km0.d(cursorB, "origin_summary");
            int iD5 = km0.d(cursorB, "translate_summary");
            int iD6 = km0.d(cursorB, "origin_language");
            int iD7 = km0.d(cursorB, "translate_language");
            int iD8 = km0.d(cursorB, "location");
            int iD9 = km0.d(cursorB, "record_time");
            int iD10 = km0.d(cursorB, "duration");
            int iD11 = km0.d(cursorB, "topic");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                InterpretationModel interpretationModel = new InterpretationModel();
                interpretationModel.setId(cursorB.getInt(iD));
                interpretationModel.setOriginText(cursorB.isNull(iD2) ? null : cursorB.getString(iD2));
                interpretationModel.setTranslateText(cursorB.isNull(iD3) ? null : cursorB.getString(iD3));
                interpretationModel.setOriginSummary(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                interpretationModel.setTranslateSummary(cursorB.isNull(iD5) ? null : cursorB.getString(iD5));
                interpretationModel.setOriginLanguage(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                interpretationModel.setTranslateLanguage(cursorB.isNull(iD7) ? null : cursorB.getString(iD7));
                interpretationModel.setLocation(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                int i2 = iD;
                y84Var = y84VarE;
                try {
                    interpretationModel.setRecordTime(cursorB.getLong(iD9));
                    interpretationModel.setDuration(cursorB.getInt(iD10));
                    interpretationModel.setTopic(cursorB.isNull(iD11) ? null : cursorB.getString(iD11));
                    arrayList.add(interpretationModel);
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao
    public List<InterpretationModel> getByRecordTime(long j) throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM interpretation where record_time = ?", 1);
        y84VarE.H(1, j);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "origin_text");
            int iD3 = km0.d(cursorB, "translate_text");
            int iD4 = km0.d(cursorB, "origin_summary");
            int iD5 = km0.d(cursorB, "translate_summary");
            int iD6 = km0.d(cursorB, "origin_language");
            int iD7 = km0.d(cursorB, "translate_language");
            int iD8 = km0.d(cursorB, "location");
            int iD9 = km0.d(cursorB, "record_time");
            int iD10 = km0.d(cursorB, "duration");
            int iD11 = km0.d(cursorB, "topic");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                InterpretationModel interpretationModel = new InterpretationModel();
                interpretationModel.setId(cursorB.getInt(iD));
                interpretationModel.setOriginText(cursorB.isNull(iD2) ? null : cursorB.getString(iD2));
                interpretationModel.setTranslateText(cursorB.isNull(iD3) ? null : cursorB.getString(iD3));
                interpretationModel.setOriginSummary(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                interpretationModel.setTranslateSummary(cursorB.isNull(iD5) ? null : cursorB.getString(iD5));
                interpretationModel.setOriginLanguage(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                interpretationModel.setTranslateLanguage(cursorB.isNull(iD7) ? null : cursorB.getString(iD7));
                interpretationModel.setLocation(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                int i = iD;
                y84Var = y84VarE;
                try {
                    interpretationModel.setRecordTime(cursorB.getLong(iD9));
                    interpretationModel.setDuration(cursorB.getInt(iD10));
                    interpretationModel.setTopic(cursorB.isNull(iD11) ? null : cursorB.getString(iD11));
                    arrayList.add(interpretationModel);
                    iD = i;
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao
    public List<InterpretationModel> getCallList() throws Throwable {
        y84 y84Var;
        y84 y84VarE = y84.e("SELECT * FROM interpretation where origin_text = 'call_1' ORDER BY id DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "origin_text");
            int iD3 = km0.d(cursorB, "translate_text");
            int iD4 = km0.d(cursorB, "origin_summary");
            int iD5 = km0.d(cursorB, "translate_summary");
            int iD6 = km0.d(cursorB, "origin_language");
            int iD7 = km0.d(cursorB, "translate_language");
            int iD8 = km0.d(cursorB, "location");
            int iD9 = km0.d(cursorB, "record_time");
            int iD10 = km0.d(cursorB, "duration");
            int iD11 = km0.d(cursorB, "topic");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                InterpretationModel interpretationModel = new InterpretationModel();
                interpretationModel.setId(cursorB.getInt(iD));
                interpretationModel.setOriginText(cursorB.isNull(iD2) ? null : cursorB.getString(iD2));
                interpretationModel.setTranslateText(cursorB.isNull(iD3) ? null : cursorB.getString(iD3));
                interpretationModel.setOriginSummary(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                interpretationModel.setTranslateSummary(cursorB.isNull(iD5) ? null : cursorB.getString(iD5));
                interpretationModel.setOriginLanguage(cursorB.isNull(iD6) ? null : cursorB.getString(iD6));
                interpretationModel.setTranslateLanguage(cursorB.isNull(iD7) ? null : cursorB.getString(iD7));
                interpretationModel.setLocation(cursorB.isNull(iD8) ? null : cursorB.getString(iD8));
                int i = iD;
                y84Var = y84VarE;
                try {
                    interpretationModel.setRecordTime(cursorB.getLong(iD9));
                    interpretationModel.setDuration(cursorB.getInt(iD10));
                    interpretationModel.setTopic(cursorB.isNull(iD11) ? null : cursorB.getString(iD11));
                    arrayList.add(interpretationModel);
                    y84VarE = y84Var;
                    iD = i;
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao
    public void insert(InterpretationModel interpretationModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfInterpretationModel.insert(interpretationModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao
    public void update(InterpretationModel interpretationModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfInterpretationModel.handle(interpretationModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
