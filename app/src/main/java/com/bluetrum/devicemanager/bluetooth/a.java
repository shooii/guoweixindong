package com.bluetrum.devicemanager.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import com.bluetrum.devicemanager.log.Logger;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a extends Thread {
    public final BluetoothServerSocket a;
    public final /* synthetic */ BluetoothSppService b;

    public a(BluetoothSppService bluetoothSppService, UUID uuid) {
        BluetoothServerSocket bluetoothServerSocketListenUsingInsecureRfcommWithServiceRecord;
        this.b = bluetoothSppService;
        try {
            bluetoothServerSocketListenUsingInsecureRfcommWithServiceRecord = BluetoothAdapter.getDefaultAdapter().listenUsingInsecureRfcommWithServiceRecord("BluetoothSppService", uuid);
        } catch (IOException e) {
            Logger.e("BluetoothSppService", "Socket's listen() method failed", e);
            bluetoothServerSocketListenUsingInsecureRfcommWithServiceRecord = null;
        }
        this.a = bluetoothServerSocketListenUsingInsecureRfcommWithServiceRecord;
        bluetoothSppService.e = 3;
        bluetoothSppService.a();
    }

    public final void a() {
        try {
            this.a.close();
        } catch (IOException e) {
            Logger.e("BluetoothSppService", "Could not close the connect socket", e);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        BluetoothSocket bluetoothSocketAccept;
        BluetoothSppService bluetoothSppService;
        do {
            try {
                bluetoothSocketAccept = this.a.accept();
            } catch (IOException e) {
                Logger.e("BluetoothSppService", "Socket's accept() method failed", e);
                BluetoothSppService bluetoothSppService2 = this.b;
                bluetoothSppService2.e = 0;
                bluetoothSppService2.a();
                return;
            }
        } while (bluetoothSocketAccept == null);
        synchronized (this.b) {
            bluetoothSppService = this.b;
            bluetoothSppService.b = null;
        }
        bluetoothSppService.connected(bluetoothSocketAccept, null);
        try {
            this.a.close();
        } catch (IOException e2) {
            Logger.e("BluetoothSppService", "Could not close the connect socket", e2);
        }
    }
}
