package cn.jiguang.commons.G;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import cn.jiguang.commons.bean.Peripheral;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f {
    public static void a(Peripheral peripheral, BluetoothDevice bluetoothDevice, BluetoothClass bluetoothClass) {
        int type;
        if (peripheral == null || bluetoothDevice == null || bluetoothClass == null) {
            cn.jiguang.commons.w.a.f("DeviceTypeProcessor", "setDeviceType: one of the parameters is null");
            return;
        }
        int majorDeviceClass = bluetoothClass.getMajorDeviceClass();
        int deviceClass = bluetoothClass.getDeviceClass();
        cn.jiguang.commons.w.a.a("DeviceTypeProcessor", String.format("setting device type: address=%s, major=%d, class=%d, current_type=%d", bluetoothDevice.getAddress(), Integer.valueOf(majorDeviceClass), Integer.valueOf(deviceClass), Integer.valueOf(peripheral.i())));
        if (majorDeviceClass == 256) {
            c(peripheral, deviceClass);
        } else if (majorDeviceClass == 512) {
            e(peripheral, deviceClass);
        } else if (majorDeviceClass == 1024) {
            a(peripheral, deviceClass);
        } else if (majorDeviceClass != 1280) {
            if (majorDeviceClass == 1536) {
                type = 40;
            } else if (majorDeviceClass == 1792) {
                type = 50;
            } else if (majorDeviceClass != 2048) {
                type = majorDeviceClass != 2304 ? bluetoothDevice.getType() : 70;
            } else {
                type = 60;
            }
            peripheral.e(type);
        } else {
            d(peripheral, deviceClass);
        }
        cn.jiguang.commons.w.a.a("DeviceTypeProcessor", String.format("device major class: %d, class: %d, type: %d", Integer.valueOf(majorDeviceClass), Integer.valueOf(deviceClass), Integer.valueOf(peripheral.i())));
    }

    private static void c(Peripheral peripheral, int i) {
        int i2;
        if ((i & 268) != 0) {
            i2 = 20;
        } else if ((i & 260) != 0) {
            i2 = 21;
        } else if ((i & 264) != 0) {
            i2 = 22;
        } else {
            i2 = (i & 272) != 0 ? 23 : 24;
        }
        peripheral.e(i2);
    }

    private static void d(Peripheral peripheral, int i) {
        int i2;
        if ((i & 1472) != 0) {
            i2 = 32;
        } else if ((i & 1344) != 0) {
            i2 = 30;
        } else if ((i & 1408) != 0) {
            i2 = 31;
        } else if ((i & 1028) != 0) {
            i2 = 33;
        } else {
            i2 = (i & 1032) != 0 ? 35 : 36;
        }
        peripheral.e(i2);
    }

    private static void e(Peripheral peripheral, int i) {
        int i2;
        if ((i & 524) != 0) {
            i2 = 10;
        } else {
            i2 = (i & 516) != 0 ? 11 : 12;
        }
        peripheral.e(i2);
    }

    private static void a(Peripheral peripheral, int i) {
        int i2;
        if ((i & 1048) != 0) {
            i2 = 1;
        } else if ((i & 1028) != 0) {
            i2 = 2;
        } else if ((i & 1032) != 0) {
            i2 = 3;
        } else if ((i & 1040) != 0) {
            i2 = 4;
        } else if ((i & 1052) != 0) {
            i2 = 5;
        } else if ((i & 1056) != 0) {
            i2 = 6;
        } else {
            i2 = (i & 1044) != 0 ? 7 : 8;
        }
        peripheral.e(i2);
    }
}
