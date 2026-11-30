package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import android.database.Cursor;
import android.os.CancellationSignal;
import defpackage.r81;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.AiChatModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AiChatDao_Impl implements AiChatDao {
    private final v84 __db;
    private final r81 __deletionAdapterOfAiChatModel;
    private final s81 __insertionAdapterOfAiChatModel;
    private final r81 __updateAdapterOfAiChatModel;

    public AiChatDao_Impl(v84 v84Var) {
        this.__db = v84Var;
        this.__insertionAdapterOfAiChatModel = new AiChatDao_Impl$a(this, v84Var);
        this.__deletionAdapterOfAiChatModel = new AiChatDao_Impl$b(this, v84Var);
        this.__updateAdapterOfAiChatModel = new AiChatDao_Impl$c(this, v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiChatDao
    public void delete(AiChatModel aiChatModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfAiChatModel.handle(aiChatModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiChatDao
    public List<AiChatModel> get(String str, long j) {
        y84 y84VarE = y84.e("SELECT * FROM ai_chat WHERE user_message = ? AND record_time = ?  ORDER BY id DESC", 2);
        if (str == null) {
            y84VarE.M(1);
        } else {
            y84VarE.D(1, str);
        }
        y84VarE.H(2, j);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "user_message");
            int iD3 = km0.d(cursorB, "ai_message");
            int iD4 = km0.d(cursorB, "record_time");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                AiChatModel aiChatModel = new AiChatModel(cursorB.isNull(iD2) ? null : cursorB.getString(iD2), cursorB.isNull(iD3) ? null : cursorB.getString(iD3));
                aiChatModel.setId(cursorB.getInt(iD));
                aiChatModel.setRecordTime(cursorB.getLong(iD4));
                arrayList.add(aiChatModel);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiChatDao
    public List<AiChatModel> getAll() {
        y84 y84VarE = y84.e("SELECT * FROM ai_chat", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "user_message");
            int iD3 = km0.d(cursorB, "ai_message");
            int iD4 = km0.d(cursorB, "record_time");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                AiChatModel aiChatModel = new AiChatModel(cursorB.isNull(iD2) ? null : cursorB.getString(iD2), cursorB.isNull(iD3) ? null : cursorB.getString(iD3));
                aiChatModel.setId(cursorB.getInt(iD));
                aiChatModel.setRecordTime(cursorB.getLong(iD4));
                arrayList.add(aiChatModel);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiChatDao
    public List<AiChatModel> getLimit(int i, int i2) {
        y84 y84VarE = y84.e("SELECT * FROM ai_chat ORDER BY id DESC LIMIT ? OFFSET ?", 2);
        y84VarE.H(1, i);
        y84VarE.H(2, i2);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "user_message");
            int iD3 = km0.d(cursorB, "ai_message");
            int iD4 = km0.d(cursorB, "record_time");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                AiChatModel aiChatModel = new AiChatModel(cursorB.isNull(iD2) ? null : cursorB.getString(iD2), cursorB.isNull(iD3) ? null : cursorB.getString(iD3));
                aiChatModel.setId(cursorB.getInt(iD));
                aiChatModel.setRecordTime(cursorB.getLong(iD4));
                arrayList.add(aiChatModel);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiChatDao
    public List<AiChatModel> getList(long j) {
        y84 y84VarE = y84.e("SELECT * FROM ai_chat WHERE record_time >= ?", 1);
        y84VarE.H(1, j);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "user_message");
            int iD3 = km0.d(cursorB, "ai_message");
            int iD4 = km0.d(cursorB, "record_time");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                AiChatModel aiChatModel = new AiChatModel(cursorB.isNull(iD2) ? null : cursorB.getString(iD2), cursorB.isNull(iD3) ? null : cursorB.getString(iD3));
                aiChatModel.setId(cursorB.getInt(iD));
                aiChatModel.setRecordTime(cursorB.getLong(iD4));
                arrayList.add(aiChatModel);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiChatDao
    public void insert(AiChatModel aiChatModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAiChatModel.insert(aiChatModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AiChatDao
    public void update(AiChatModel aiChatModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfAiChatModel.handle(aiChatModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
