package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.util.Log;
import defpackage.g85;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceAddActivity$d extends ScanCallback {
    public final /* synthetic */ DeviceAddActivity a;

    public DeviceAddActivity$d(DeviceAddActivity deviceAddActivity) {
        this.a = deviceAddActivity;
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onBatchScanResults(List list) {
        super.onBatchScanResults(list);
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanFailed(int i) {
        super.onScanFailed(i);
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanResult(int i, ScanResult scanResult) {
        super.onScanResult(i, scanResult);
        try {
            ScanRecord scanRecord = scanResult.getScanRecord();
            if (scanRecord == null || scanRecord.getBytes() == null) {
                return;
            }
            scanResult.getDevice().getName();
            scanResult.getDevice().getAddress();
            if (g85.o(this.a) && !g85.n(this.a)) {
                g85.r(this.a);
            }
            DeviceAddActivity.e1(this.a, scanResult);
        } catch (Exception e) {
            Log.e("AABB", "Error: " + e.getMessage());
        }
    }
}
