package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothProfile.ServiceListener;
import android.util.Log;
import defpackage.az0;
import defpackage.us;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceAddActivity$e implements BluetoothProfile.ServiceListener {
    public final /* synthetic */ DeviceAddActivity a;

    public DeviceAddActivity$e(DeviceAddActivity deviceAddActivity) {
        this.a = deviceAddActivity;
    }

    public static /* synthetic */ void a(DeviceAddActivity$e deviceAddActivity.e, BluetoothDevice bluetoothDevice) {
        deviceAddActivity.e.b(bluetoothDevice);
    }

    public final /* synthetic */ void b(BluetoothDevice bluetoothDevice) {
        DeviceAddActivity.c1(this.a, bluetoothDevice.getName(), bluetoothDevice.getAddress());
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        if (i == 2) {
            try {
                List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
                DeviceAddActivity.V0(this.a).clear();
                for (BluetoothDevice bluetoothDevice : connectedDevices) {
                    bluetoothDevice.getName();
                    bluetoothDevice.getAddress();
                    DeviceAddActivity.V0(this.a).add(bluetoothDevice.getAddress());
                    if (bluetoothDevice.getName() != null && !DeviceAddActivity.X0(this.a).contains(bluetoothDevice) && us.i(bluetoothDevice)) {
                        new Thread(new az0(this, bluetoothDevice)).start();
                    }
                }
            } catch (Exception e) {
                Log.w("AABB", "DeviceAddActivity获取正在连接的蓝牙设备失败: " + e.getMessage());
            }
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public void onServiceDisconnected(int i) {
    }
}
