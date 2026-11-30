package com.bluetrum.devicemanager.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.bluetrum.devicemanager.log.Logger;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b extends Thread {
    public final BluetoothSocket a;
    public final BluetoothDevice b;
    public final /* synthetic */ BluetoothSppService c;

    public b(BluetoothSppService bluetoothSppService, BluetoothDevice bluetoothDevice, UUID uuid) {
        BluetoothSocket bluetoothSocketCreateInsecureRfcommSocketToServiceRecord;
        this.c = bluetoothSppService;
        this.b = bluetoothDevice;
        try {
            bluetoothSocketCreateInsecureRfcommSocketToServiceRecord = bluetoothDevice.createInsecureRfcommSocketToServiceRecord(uuid);
        } catch (IOException e) {
            Logger.e("AABB", "create() failed", e);
            bluetoothSocketCreateInsecureRfcommSocketToServiceRecord = null;
        }
        this.a = bluetoothSocketCreateInsecureRfcommSocketToServiceRecord;
        bluetoothSppService.e = 1;
        bluetoothSppService.a();
    }

    public final void a() {
        try {
            this.a.close();
        } catch (IOException e) {
            Logger.e("BluetoothSppService", "close() of connect socket failed", e);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        BluetoothSppService bluetoothSppService;
        Logger.i("BluetoothSppService", "BEGIN mConnectThread, mac: " + this.b.getAddress());
        try {
            this.a.connect();
            synchronized (this.c) {
                bluetoothSppService = this.c;
                bluetoothSppService.c = null;
            }
            bluetoothSppService.connected(this.a, this.b);
        } catch (IOException e) {
            e.toString();
            try {
                this.a.close();
            } catch (IOException e2) {
                Logger.e("BluetoothSppService", "unable to close() socket during connection failure", e2);
            }
            BluetoothSppService bluetoothSppService2 = this.c;
            bluetoothSppService2.e = 0;
            bluetoothSppService2.a();
        }
    }
}
