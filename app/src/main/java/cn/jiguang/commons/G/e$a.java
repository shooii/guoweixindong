package cn.jiguang.commons.G;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a extends ScanCallback {
    final /* synthetic */ e a;

    public e$a(e eVar) {
        this.a = eVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onBatchScanResults(List list) {
        if (!e.a(this.a).get() || e.c(this.a).get() == 7) {
            return;
        }
        if (list == null) {
            cn.jiguang.commons.w.a.f("BluetoothScanner", "batch scan received null results");
            return;
        }
        cn.jiguang.commons.w.a.a("BluetoothScanner", String.format("batch scan received %d results", Integer.valueOf(list.size())));
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            ScanResult scanResult = (ScanResult) it.next();
            if (scanResult != null && scanResult.getDevice() != null && e.d(this.a).offer(scanResult)) {
                i++;
            }
        }
        cn.jiguang.commons.w.a.a("BluetoothScanner", String.format("batch scan processed: total=%d, added=%d, current size=%d", Integer.valueOf(list.size()), Integer.valueOf(i), Integer.valueOf(e.d(this.a).size())));
        e.a(this.a, 1);
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanFailed(int i) {
        String str;
        if (i == 1) {
            str = "scan already started";
        } else if (i == 2) {
            str = "app registration failed";
        } else if (i == 3) {
            str = "internal error";
        } else if (i != 4) {
            str = "unknown error: " + i;
        } else {
            str = "feature unsupported";
        }
        cn.jiguang.commons.w.a.f("BluetoothScanner", "BLE scan failed: ".concat(str));
        e.a(this.a, 1);
        BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) e.e(this.a).get();
        if (bluetoothAdapter != null) {
            this.a.c(bluetoothAdapter);
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanResult(int i, ScanResult scanResult) {
        if (!e.a(this.a).get() || e.c(this.a).get() == 7 || scanResult == null || scanResult.getDevice() == null) {
            return;
        }
        BluetoothDevice device = scanResult.getDevice();
        String address = device.getAddress();
        String name = device.getName();
        int rssi = scanResult.getRssi();
        int txPower = scanResult.getTxPower();
        if (name == null) {
            name = "null";
        }
        cn.jiguang.commons.w.a.a("BluetoothScanner", String.format("BLE device found: addr=%s, name=%s, rssi=%d, txPower=%d", address, name, Integer.valueOf(rssi), Integer.valueOf(txPower)));
        cn.jiguang.commons.w.a.a("BluetoothScanner", String.format("BLE result added: %b, current size=%d", Boolean.valueOf(e.d(this.a).offer(scanResult)), Integer.valueOf(e.d(this.a).size())));
    }
}
