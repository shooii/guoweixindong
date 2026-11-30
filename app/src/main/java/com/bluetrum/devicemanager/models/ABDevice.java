package com.bluetrum.devicemanager.models;

import android.bluetooth.BluetoothDevice;
import com.bluetrum.devicemanager.DeviceCommManager$DeviceCommDelegate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ABDevice implements DeviceCommManager$DeviceCommDelegate {
    public int a;
    public final int b;

    public ABDevice(DeviceBeacon deviceBeacon) {
        this.b = deviceBeacon.getBeaconVersion();
    }

    public abstract void connect();

    public abstract void createBond();

    public boolean equals(Object obj) {
        if (obj instanceof ABDevice) {
            return getBleAddress().equals(((ABDevice) obj).getBleAddress());
        }
        return this == obj;
    }

    public String getAddress() {
        return getBleAddress();
    }

    public abstract String getBleAddress();

    public abstract BluetoothDevice getBleDevice();

    public abstract String getBleName();

    public BluetoothDevice getDevice() {
        return getBleDevice();
    }

    public int getFeatureVersion() {
        return this.b;
    }

    public String getName() {
        return getBleName();
    }

    public abstract int getProductId();

    public int getRssi() {
        return this.a;
    }

    public boolean matches(BluetoothDevice bluetoothDevice) {
        return getBleAddress().equals(bluetoothDevice.getAddress());
    }

    public abstract void release();

    public abstract boolean send(byte[] bArr);

    public abstract void setConnectionStateCallback(ABDevice$ConnectionStateCallback aBDevice$ConnectionStateCallback);

    public abstract void setDataDelegate(ABDevice$DataDelegate aBDevice$DataDelegate);

    public void setRssi(int i) {
        this.a = i;
    }

    public abstract void startAuth();

    public abstract void updateDeviceStatus(DeviceBeacon deviceBeacon);

    public boolean matches(String str) {
        return getBleAddress().equals(str);
    }
}
