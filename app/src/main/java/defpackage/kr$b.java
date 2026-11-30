package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kr$b extends BluetoothGattCallback {
    public final /* synthetic */ kr a;

    public kr$b(kr krVar) {
        this.a = krVar;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        try {
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (kr.e(this.a) == null || !bluetoothGattCharacteristic.getUuid().equals(kr.e(this.a).getUuid())) {
                tp3.a(value);
                kr.f(this.a).d(value);
            } else if (value.length == 80) {
                if (us.g == null) {
                    us.g = new ug2();
                }
                kr.k(this.a, value);
                us.g.g(value);
            }
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        if (i == 0) {
            tp3.a(bluetoothGattCharacteristic.getValue());
            return;
        }
        Log.e("AABB", "读取数据失败: " + i);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (i != 0 || i2 != 2) {
            if (kr.b(this.a) != null) {
                kr.b(this.a).disconnect();
                kr.b(this.a).close();
                kr.g(this.a, null);
                return;
            }
            return;
        }
        us.c = true;
        us.f = bluetoothGatt.getDevice();
        if (kr.c(this.a)) {
            return;
        }
        bluetoothGatt.readPhy();
        bluetoothGatt.discoverServices();
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        Objects.toString(bluetoothGattDescriptor.getCharacteristic().getUuid());
        if (i == 0) {
            try {
                if (!bluetoothGattDescriptor.getCharacteristic().getUuid().equals(kr.d(this.a).getUuid())) {
                    if (bluetoothGattDescriptor.getCharacteristic().getUuid().equals(kr.e(this.a).getUuid())) {
                        kr.j(this.a);
                        return;
                    }
                    return;
                }
                fy1.c = bluetoothGatt.getDevice().getAddress();
                fy1.s = true;
                BluetoothGattCharacteristic bluetoothGattCharacteristicE = kr.e(this.a);
                kr krVar = this.a;
                if (bluetoothGattCharacteristicE != null) {
                    kr.h(krVar, bluetoothGatt, kr.e(krVar));
                } else {
                    kr.j(krVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (i2 == 0) {
            us.f = bluetoothGatt.getDevice();
            us.p = i;
            bluetoothGatt.requestConnectionPriority(1);
            if (kr.d(this.a) != null) {
                kr krVar = this.a;
                kr.h(krVar, bluetoothGatt, kr.d(krVar));
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        if (i == 0) {
            kr.i(this.a, bluetoothGatt);
        } else {
            Log.e("AABB", "服务发现失败");
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bArr);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onPhyRead(BluetoothGatt bluetoothGatt, int i, int i2, int i3) {
    }
}
