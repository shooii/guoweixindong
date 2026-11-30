package com.bluetrum.devicemanager.bluetooth;

import android.bluetooth.BluetoothSocket;
import android.util.Log;
import com.bluetrum.devicemanager.log.Logger;
import com.bluetrum.utils.ParserUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c extends Thread {
    public final BluetoothSocket a;
    public final InputStream b;
    public final OutputStream c;
    public final /* synthetic */ BluetoothSppService d;

    public c(BluetoothSppService bluetoothSppService, BluetoothSocket bluetoothSocket) {
        InputStream inputStream;
        this.d = bluetoothSppService;
        Logger.d("BluetoothSppService", "create ConnectedThread");
        this.a = bluetoothSocket;
        OutputStream outputStream = null;
        try {
            inputStream = bluetoothSocket.getInputStream();
            try {
                outputStream = bluetoothSocket.getOutputStream();
            } catch (IOException e) {
                e = e;
                Logger.e("BluetoothSppService", "temp sockets not created", e);
            }
        } catch (IOException e2) {
            e = e2;
            inputStream = null;
        }
        this.b = inputStream;
        this.c = outputStream;
        bluetoothSppService.e = 2;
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
        Logger.i("BluetoothSppService", "BEGIN mConnectedThread");
        byte[] bArr = new byte[DataUtil.SIZE_1K];
        while (this.d.e == 2) {
            try {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, this.b.read(bArr));
                Log.v("SPP_READ", ParserUtils.bytesToHex(bArrCopyOf, false));
                this.d.a.obtainMessage(2, bArrCopyOf).sendToTarget();
            } catch (IOException e) {
                Logger.e("BluetoothSppService", "disconnected", e);
                BluetoothSppService bluetoothSppService = this.d;
                bluetoothSppService.e = 0;
                bluetoothSppService.a();
                return;
            }
        }
    }
}
