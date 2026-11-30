package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import android.database.Cursor;
import android.os.CancellationSignal;
import defpackage.r81;
import io.netty.handler.codec.rtsp.RtspHeaders.Values;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class FaceDialogueDao_Impl implements FaceDialogueDao {
    private final v84 __db;
    private final r81 __deletionAdapterOfFaceDialogueModel;
    private final s81 __insertionAdapterOfFaceDialogueModel;
    private final r81 __updateAdapterOfFaceDialogueModel;

    public FaceDialogueDao_Impl(v84 v84Var) {
        this.__db = v84Var;
        this.__insertionAdapterOfFaceDialogueModel = new FaceDialogueDao_Impl$a(this, v84Var);
        this.__deletionAdapterOfFaceDialogueModel = new FaceDialogueDao_Impl$b(this, v84Var);
        this.__updateAdapterOfFaceDialogueModel = new FaceDialogueDao_Impl$c(this, v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao
    public void delete(FaceDialogueModel faceDialogueModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfFaceDialogueModel.handle(faceDialogueModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao
    public List<FaceDialogueModel> getAll() {
        y84 y84VarE = y84.e("SELECT * FROM face_dialogue where mode = 1 or mode = 2 ORDER BY record_time ASC, id ASC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, RtspHeaders.Values.MODE);
            int iD3 = km0.d(cursorB, "side");
            int iD4 = km0.d(cursorB, "origin_text");
            int iD5 = km0.d(cursorB, "translate_text");
            int iD6 = km0.d(cursorB, "record_time");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                FaceDialogueModel faceDialogueModel = new FaceDialogueModel();
                faceDialogueModel.setId(cursorB.getInt(iD));
                faceDialogueModel.setMode(cursorB.getInt(iD2));
                faceDialogueModel.setSide(cursorB.getInt(iD3));
                faceDialogueModel.setOriginText(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                faceDialogueModel.setTranslateText(cursorB.isNull(iD5) ? null : cursorB.getString(iD5));
                faceDialogueModel.setRecordTime(cursorB.getLong(iD6));
                arrayList.add(faceDialogueModel);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao
    public List<FaceDialogueModel> getByMode(int i) {
        y84 y84VarE = y84.e("SELECT * FROM face_dialogue where mode = ? ORDER BY record_time ASC, id ASC", 1);
        y84VarE.H(1, i);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, RtspHeaders.Values.MODE);
            int iD3 = km0.d(cursorB, "side");
            int iD4 = km0.d(cursorB, "origin_text");
            int iD5 = km0.d(cursorB, "translate_text");
            int iD6 = km0.d(cursorB, "record_time");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                FaceDialogueModel faceDialogueModel = new FaceDialogueModel();
                faceDialogueModel.setId(cursorB.getInt(iD));
                faceDialogueModel.setMode(cursorB.getInt(iD2));
                faceDialogueModel.setSide(cursorB.getInt(iD3));
                faceDialogueModel.setOriginText(cursorB.isNull(iD4) ? null : cursorB.getString(iD4));
                faceDialogueModel.setTranslateText(cursorB.isNull(iD5) ? null : cursorB.getString(iD5));
                faceDialogueModel.setRecordTime(cursorB.getLong(iD6));
                arrayList.add(faceDialogueModel);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao
    public void insert(FaceDialogueModel faceDialogueModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfFaceDialogueModel.insert(faceDialogueModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao
    public void update(FaceDialogueModel faceDialogueModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfFaceDialogueModel.handle(faceDialogueModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
