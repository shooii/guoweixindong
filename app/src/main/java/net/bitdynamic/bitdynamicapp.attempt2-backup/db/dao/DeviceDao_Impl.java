package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import android.database.Cursor;
import android.os.CancellationSignal;
import defpackage.r81;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.Device;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DeviceDao_Impl implements DeviceDao {
    private final v84 __db;
    private final r81 __deletionAdapterOfDevice;
    private final s81 __insertionAdapterOfDevice;
    private final s81 __insertionAdapterOfDevice_1;
    private final vg4 __preparedStmtOfClear;
    private final r81 __updateAdapterOfDevice;

    public DeviceDao_Impl(v84 v84Var) {
        this.__db = v84Var;
        this.__insertionAdapterOfDevice = new DeviceDao_Impl$a(this, v84Var);
        this.__insertionAdapterOfDevice_1 = new DeviceDao_Impl$b(this, v84Var);
        this.__deletionAdapterOfDevice = new DeviceDao_Impl$c(this, v84Var);
        this.__updateAdapterOfDevice = new DeviceDao_Impl$d(this, v84Var);
        this.__preparedStmtOfClear = new DeviceDao_Impl$e(this, v84Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DeviceDao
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

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DeviceDao
    public void delete(Device device) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfDevice.handle(device);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DeviceDao
    public List<Device> getAll() {
        y84 y84VarE = y84.e("SELECT * FROM device", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = wm0.b(this.__db, y84VarE, false, (CancellationSignal) null);
        try {
            int iD = km0.d(cursorB, "id");
            int iD2 = km0.d(cursorB, "name");
            int iD3 = km0.d(cursorB, "ble_address");
            int iD4 = km0.d(cursorB, "address");
            int iD5 = km0.d(cursorB, "icon_url");
            int iD6 = km0.d(cursorB, "model_url");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                Device device = new Device();
                device.id = cursorB.getInt(iD);
                if (cursorB.isNull(iD2)) {
                    device.name = null;
                } else {
                    device.name = cursorB.getString(iD2);
                }
                if (cursorB.isNull(iD3)) {
                    device.bleAddress = null;
                } else {
                    device.bleAddress = cursorB.getString(iD3);
                }
                if (cursorB.isNull(iD4)) {
                    device.address = null;
                } else {
                    device.address = cursorB.getString(iD4);
                }
                if (cursorB.isNull(iD5)) {
                    device.iconUrl = null;
                } else {
                    device.iconUrl = cursorB.getString(iD5);
                }
                if (cursorB.isNull(iD6)) {
                    device.modelUrl = null;
                } else {
                    device.modelUrl = cursorB.getString(iD6);
                }
                arrayList.add(device);
            }
            return arrayList;
        } finally {
            cursorB.close();
            y84VarE.k();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DeviceDao
    public void insert(Device device) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDevice.insert(device);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DeviceDao
    public void update(Device device) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfDevice.handle(device);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.db.dao.DeviceDao
    public void insert(List<Device> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDevice_1.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
