package cn.jiguang.commons.G;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$d extends BroadcastReceiver {
    final /* synthetic */ e a;

    public e$d(e eVar) {
        this.a = eVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (!"android.bluetooth.device.action.FOUND".equals(action)) {
            if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                cn.jiguang.commons.w.a.a("BluetoothScanner", "classic scan finished");
                e.a(this.a, 2);
                return;
            }
            return;
        }
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
        if (bluetoothDevice != null) {
            cn.jiguang.commons.w.a.a("BluetoothScanner", String.format("classic device found: %s, added=%b", bluetoothDevice.getAddress(), Boolean.valueOf(e.d(this.a).offer(new i(bluetoothDevice, shortExtra, null)))));
        }
    }
}
