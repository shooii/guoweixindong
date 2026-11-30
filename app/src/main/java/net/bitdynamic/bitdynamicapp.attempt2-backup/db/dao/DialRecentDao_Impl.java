package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import android.database.Cursor;
import android.os.CancellationSignal;
import defpackage.r81;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.DialRecentModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DialRecentDao_Impl implements DialRecentDao {
    private final v84 __db;
    private final r81 __deletionAdapterOfDialRecentModel;
    private final s81 __insertionAdapterOfDialRecentModel;
    private final vg4 __preparedStmtOfClear;
    private final r81 __updateAdapterOfDialRecentModel;

    public DialRecentDao_Impl(v84 v84Var) {
        this.__db = v84Var;
        this.__insertionAdapterOfDialRecentModel = new DialRecentDao_Impl$a(this, v84Var);
        this.__deletionAdapterOfDialRecentModel = new DialRecentDao_Impl$b(this, v84Var);
        this.__updateAdapterOfDialRecentModel = new DialRecentDao_Impl$c(this, v84Var);
        this.__preparedStmtOfClear = new DialRecentDao_Impl$d(this, v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao
    public void clear() {
        this.__db.assertNotSuspendingTransaction();
        gs4 gs4VarAcquire = this.__preparedStmtOfClear.acquire();
        this.__db.beginTransaction();
        try {
            gs4VarAcquire.u();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfClear.release(gs4VarAcquire);
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao
    public void delete(DialRecentModel dialRecentModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfDialRecentModel.handle(dialRecentModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao
    public List<DialRecentModel> get(String str) {
        y84 y84VarE = y84.e("SELECT * FROM dial_recent WHERE phone = ?", 1);
        if (str == null) {
            y84VarE.M(1);
        } else {
            y84VarE.D(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "phone");
            int iD3 = km0.d(cursorB, "record_time");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                DialRecentModel dialRecentModel = new DialRecentModel();
                dialRecentModel.id = cursorB.getInt(iD);
                if (cursorB.isNull(iD2)) {
                    dialRecentModel.phone = null;
                } else {
                    dialRecentModel.phone = cursorB.getString(iD2);
                }
                dialRecentModel.setRecordTime(cursorB.getLong(iD3));
                arrayList.add(dialRecentModel);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao
    public List<DialRecentModel> getAll() {
        y84 y84VarE = y84.e("SELECT * FROM dial_recent ORDER BY record_time DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "phone");
            int iD3 = km0.d(cursorB, "record_time");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                DialRecentModel dialRecentModel = new DialRecentModel();
                dialRecentModel.id = cursorB.getInt(iD);
                if (cursorB.isNull(iD2)) {
                    dialRecentModel.phone = null;
                } else {
                    dialRecentModel.phone = cursorB.getString(iD2);
                }
                dialRecentModel.setRecordTime(cursorB.getLong(iD3));
                arrayList.add(dialRecentModel);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao
    public void insert(DialRecentModel dialRecentModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDialRecentModel.insert(dialRecentModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao
    public void update(DialRecentModel dialRecentModel) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfDialRecentModel.handle(dialRecentModel);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
