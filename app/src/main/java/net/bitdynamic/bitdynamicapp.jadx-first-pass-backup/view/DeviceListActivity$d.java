package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothProfile.ServiceListener;
import android.util.Log;
import defpackage.g01;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.Device;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceListActivity$d implements BluetoothProfile.ServiceListener {
    public final /* synthetic */ DeviceListActivity a;

    public DeviceListActivity$d(DeviceListActivity deviceListActivity) {
        this.a = deviceListActivity;
    }

    public static /* synthetic */ void a(DeviceListActivity$d deviceListActivity.d) {
        deviceListActivity.d.b();
    }

    public final /* synthetic */ void b() {
        DeviceListActivity.U0(this.a).d(DeviceListActivity.W0(this.a));
        DeviceListActivity.U0(this.a).notifyDataSetChanged();
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        try {
            if (i == 1) {
                DeviceListActivity.Y0(this.a, (BluetoothHeadset) bluetoothProfile);
                return;
            }
            if (i == 2) {
                List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
                DeviceListActivity.T0(this.a).clear();
                for (BluetoothDevice bluetoothDevice : connectedDevices) {
                    bluetoothDevice.getName();
                    bluetoothDevice.getAddress();
                    DeviceListActivity.T0(this.a).add(bluetoothDevice.getAddress());
                }
                if (DeviceListActivity.W0(this.a).isEmpty() || DeviceListActivity.T0(this.a).isEmpty()) {
                    return;
                }
                for (Device device : DeviceListActivity.W0(this.a)) {
                    device.state = DeviceListActivity.T0(this.a).contains(device.address) ? 1 : 2;
                }
                this.a.runOnUiThread(new g01(this));
            }
        } catch (Exception e) {
            Log.w("AABB", "DeviceListActivity获取正在连接的蓝牙设备失败: " + e.getMessage());
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public void onServiceDisconnected(int i) {
    }
}
