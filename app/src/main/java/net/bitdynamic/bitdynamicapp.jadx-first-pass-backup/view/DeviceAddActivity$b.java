package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.us;
import defpackage.yy0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceAddActivity$b extends BroadcastReceiver {
    public final /* synthetic */ DeviceAddActivity a;

    public DeviceAddActivity$b(DeviceAddActivity deviceAddActivity) {
        this.a = deviceAddActivity;
    }

    public static /* synthetic */ void a(DeviceAddActivity$b deviceAddActivity.b, BluetoothDevice bluetoothDevice) {
        deviceAddActivity.b.b(bluetoothDevice);
    }

    public final /* synthetic */ void b(BluetoothDevice bluetoothDevice) {
        Map mapZ0 = DeviceAddActivity.Z0(this.a);
        DeviceAddActivity deviceAddActivity = this.a;
        if (mapZ0 != null) {
            DeviceAddActivity.c1(deviceAddActivity, bluetoothDevice.getName(), bluetoothDevice.getAddress());
        } else {
            DeviceAddActivity.b1(deviceAddActivity, bluetoothDevice.getName(), bluetoothDevice.getAddress());
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (!"android.bluetooth.device.action.FOUND".equals(action)) {
            "android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action);
            return;
        }
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        if (bluetoothDevice == null || bluetoothDevice.getName() == null || DeviceAddActivity.X0(this.a).contains(bluetoothDevice) || !us.i(bluetoothDevice)) {
            return;
        }
        new Thread(new yy0(this, bluetoothDevice)).start();
    }
}
