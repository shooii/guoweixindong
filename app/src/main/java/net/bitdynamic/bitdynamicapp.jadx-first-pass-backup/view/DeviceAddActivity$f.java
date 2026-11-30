package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import defpackage.bz0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceAddActivity$f extends BluetoothGattCallback {
    public final /* synthetic */ DeviceAddActivity a;

    public DeviceAddActivity$f(DeviceAddActivity deviceAddActivity) {
        this.a = deviceAddActivity;
    }

    public static /* synthetic */ void a(DeviceAddActivity$f deviceAddActivity.f, BluetoothGatt bluetoothGatt) {
        deviceAddActivity.f.b(bluetoothGatt);
    }

    public final /* synthetic */ void b(BluetoothGatt bluetoothGatt) {
        DeviceAddActivity.a1(this.a, bluetoothGatt.getDevice());
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        bluetoothGattCharacteristic.getValue();
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (i != 0) {
            Log.e("AABB", "Connection failed: " + i);
            new Handler(Looper.getMainLooper()).postDelayed(new bz0(this, bluetoothGatt), 1000L);
            return;
        }
        if (i2 == 2) {
            bluetoothGatt.discoverServices();
        } else if (i2 == 0) {
            bluetoothGatt.close();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        if (i == 0) {
            Iterator<BluetoothGattService> it = bluetoothGatt.getServices().iterator();
            while (it.hasNext()) {
                it.next().getUuid().toString();
            }
        }
    }
}
