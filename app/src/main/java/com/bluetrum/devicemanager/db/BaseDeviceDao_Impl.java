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
public final class BaseDeviceDao_Impl implements BaseDeviceDao {
    public final v84 a;
    public final a b;
    public final b c;
    public final c d;
    public final d e;
    public final e f;

    public BaseDeviceDao_Impl(v84 v84Var) {
        this.a = v84Var;
        this.b = new a(v84Var);
        this.c = new b(v84Var);
        this.d = new c(v84Var);
        this.e = new d(v84Var);
        this.f = new e(v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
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

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public void deleteBaseDevice(String str) {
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

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public BaseDevice getBaseDevice(String str) {
        y84 y84VarE = y84.e("SELECT * FROM base_device WHERE address = ?", 1);
        if (str == null) {
            y84VarE.M(1);
        } else {
            y84VarE.D(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        BaseDevice baseDevice = null;
        byte[] blob = null;
        Cursor cursorB = wm0.b(this.a, y84VarE, false, null);
        try {
            int iD = km0.d(cursorB, "address");
            int iD2 = km0.d(cursorB, "name");
            int iD3 = km0.d(cursorB, "random");
            if (cursorB.moveToFirst()) {
                String string = cursorB.isNull(iD) ? null : cursorB.getString(iD);
                String string2 = cursorB.isNull(iD2) ? null : cursorB.getString(iD2);
                if (!cursorB.isNull(iD3)) {
                    blob = cursorB.getBlob(iD3);
                }
                baseDevice = new BaseDevice(string, string2, blob);
            }
            return baseDevice;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public androidx.lifecycle.l getBaseDevices() {
        return this.a.getInvalidationTracker().e(new String[]{"base_device"}, false, new f(this, y84.e("SELECT * FROM base_device", 0)));
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public void insertBaseDevice(BaseDevice baseDevice) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(baseDevice);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public void updateBaseDevice(BaseDevice baseDevice) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(baseDevice);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public void deleteBaseDevice(BaseDevice baseDevice) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(baseDevice);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
