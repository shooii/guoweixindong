package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import android.database.Cursor;
import android.os.CancellationSignal;
import defpackage.r81;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.AudioHistoryModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AudioHistoryDao_Impl implements AudioHistoryDao {
    private final v84 __db;
    private final r81 __deletionAdapterOfAudioHistoryModel;
    private final s81 __insertionAdapterOfAudioHistoryModel;

    public AudioHistoryDao_Impl(v84 v84Var) {
        this.__db = v84Var;
        this.__insertionAdapterOfAudioHistoryModel = new AudioHistoryDao_Impl$a(this, v84Var);
        this.__deletionAdapterOfAudioHistoryModel = new AudioHistoryDao_Impl$b(this, v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AudioHistoryDao
    public void delete(AudioHistoryModel audioHistoryModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfAudioHistoryModel.handle(audioHistoryModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AudioHistoryDao
    public List<AudioHistoryModel> getAll() {
        y84 y84VarE = y84.e("SELECT * FROM audio_history ORDER BY record_time DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "file_name");
            int iD3 = km0.d(cursorB, "record_time");
            int iD4 = km0.d(cursorB, "duration");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                AudioHistoryModel audioHistoryModel = new AudioHistoryModel();
                audioHistoryModel.setId(cursorB.getInt(iD));
                audioHistoryModel.setFileName(cursorB.isNull(iD2) ? null : cursorB.getString(iD2));
                audioHistoryModel.setRecordTime(cursorB.getLong(iD3));
                audioHistoryModel.setDuration(cursorB.getInt(iD4));
                arrayList.add(audioHistoryModel);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.AudioHistoryDao
    public void insert(AudioHistoryModel audioHistoryModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAudioHistoryModel.insert(audioHistoryModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
