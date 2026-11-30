package com.bluetrum.devicemanager.db;

import android.database.Cursor;
import defpackage.gs4;
import defpackage.km0;
import defpackage.v84;
import defpackage.wm0;
import defpackage.y84;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class BlockRecordDao_Impl implements BlockRecordDao {
    public final v84 a;
    public final g b;
    public final h c;
    public final i d;
    public final j e;
    public final k f;
    public final l g;

    public BlockRecordDao_Impl(v84 v84Var) {
        this.a = v84Var;
        this.b = new g(v84Var);
        this.c = new h(v84Var);
        this.d = new i(v84Var);
        this.e = new j(v84Var);
        this.f = new k(v84Var);
        this.g = new l(v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void deleteAll() {
        this.a.assertNotSuspendingTransaction();
        gs4 gs4VarAcquire = this.f.acquire();
        this.a.beginTransaction();
        try {
            gs4VarAcquire.u();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.f.release(gs4VarAcquire);
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void deleteBlockRecord(String str) {
        this.a.assertNotSuspendingTransaction();
        gs4 gs4VarAcquire = this.e.acquire();
        if (str == null) {
            gs4VarAcquire.M(1);
        } else {
            gs4VarAcquire.D(1, str);
        }
        this.a.beginTransaction();
        try {
            gs4VarAcquire.u();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.e.release(gs4VarAcquire);
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public BlockRecord getBlockRecord(String str) {
        y84 y84VarE = y84.e("SELECT * FROM block_record WHERE address = ?", 1);
        if (str == null) {
            y84VarE.M(1);
        } else {
            y84VarE.D(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        BlockRecord blockRecord = null;
        String string = null;
        Cursor cursorB = wm0.b(this.a, y84VarE, false, null);
        try {
            int iD = km0.d(cursorB, "address");
            int iD2 = km0.d(cursorB, "block_time");
            if (cursorB.moveToFirst()) {
                if (!cursorB.isNull(iD)) {
                    string = cursorB.getString(iD);
                }
                blockRecord = new BlockRecord(string, cursorB.getLong(iD2));
            }
            return blockRecord;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void insertBlockRecord(BlockRecord blockRecord) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(blockRecord);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void updateBlockRecord(BlockRecord blockRecord) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(blockRecord);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public int updateBlockTime(String str, long j) {
        this.a.assertNotSuspendingTransaction();
        gs4 gs4VarAcquire = this.g.acquire();
        gs4VarAcquire.H(1, j);
        if (str == null) {
            gs4VarAcquire.M(2);
        } else {
            gs4VarAcquire.D(2, str);
        }
        this.a.beginTransaction();
        try {
            int iU = gs4VarAcquire.u();
            this.a.setTransactionSuccessful();
            return iU;
        } finally {
            this.a.endTransaction();
            this.g.release(gs4VarAcquire);
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void deleteBlockRecord(BlockRecord blockRecord) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(blockRecord);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
