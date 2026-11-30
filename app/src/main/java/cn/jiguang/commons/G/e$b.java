package cn.jiguang.commons.G;

import android.bluetooth.BluetoothAdapter$LeScanCallback;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$b implements BluetoothAdapter$LeScanCallback {
    final /* synthetic */ e a;

    public e$b(e eVar) {
        this.a = eVar;
    }

    @Override // android.bluetooth.BluetoothAdapter$LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        if (!e.a(this.a).get() || e.c(this.a).get() == 7 || bluetoothDevice == null) {
            return;
        }
        cn.jiguang.commons.w.a.a("BluetoothScanner", String.format("legacy device found: %s, added=%b", bluetoothDevice.getAddress(), Boolean.valueOf(e.d(this.a).offer(new i(bluetoothDevice, i, bArr)))));
    }
}
