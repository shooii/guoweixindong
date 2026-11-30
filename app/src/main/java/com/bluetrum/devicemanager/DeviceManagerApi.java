package com.bluetrum.devicemanager;

import android.content.Context;
import androidx.lifecycle.l;
import com.bluetrum.devicemanager.db.BaseDevice;
import com.bluetrum.devicemanager.db.BaseDeviceDao;
import com.bluetrum.devicemanager.db.BlockRecord;
import com.bluetrum.devicemanager.db.BlockRecordDao;
import com.bluetrum.devicemanager.models.ABDevice;
import defpackage.r84;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DeviceManagerApi {
    public final BaseDeviceDao a;
    public final ABBlockDb b;
    public final BlockRecordDao c;

    public DeviceManagerApi(Context context) {
        if (ABDeviceDb.a == null) {
            synchronized (ABDeviceDb.class) {
                try {
                    if (ABDeviceDb.a == null) {
                        ABDeviceDb.a = (ABDeviceDb) r84.a(context.getApplicationContext(), ABDeviceDb.class, "ab_device_database.db").b().c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.a = ABDeviceDb.a.a();
        ABBlockDb aBBlockDbA = ABBlockDb.a(context);
        this.b = aBBlockDbA;
        this.c = aBBlockDbA.a();
    }

    public void deleteBlockRecord(String str) {
        this.b.a(str);
    }

    public BaseDevice getBaseDevice(String str) {
        return this.a.getBaseDevice(str);
    }

    public l getBaseDevices() {
        return this.a.getBaseDevices();
    }

    public long getBlockTime(String str) {
        BlockRecord blockRecord = this.b.a().getBlockRecord(str);
        if (blockRecord != null) {
            return blockRecord.getBlockTime();
        }
        return 0L;
    }

    public void insertBlockRecord(String str, long j) {
        this.b.a(str, j);
    }

    public void updateBlockRecord(String str, long j) {
        this.b.d(str, j);
    }

    public void deleteBtDevice(ABDevice aBDevice) {
    }

    public void insertBtDevice(ABDevice aBDevice) {
    }

    public void updatePodDevice(ABDevice aBDevice) {
    }
}
