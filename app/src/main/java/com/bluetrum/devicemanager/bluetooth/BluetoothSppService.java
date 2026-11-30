package com.bluetrum.devicemanager.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.os.Handler;
import android.util.Log;
import com.bluetrum.devicemanager.log.Logger;
import com.bluetrum.utils.ParserUtils;
import java.io.IOException;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class BluetoothSppService {
    public static final int MESSAGE_READ = 2;
    public static final int MESSAGE_STATE_CHANGE = 1;
    public static final int MESSAGE_WRITE = 3;
    public static final int STATE_CONNECTED = 2;
    public static final int STATE_CONNECTING = 1;
    public static final int STATE_LISTENING = 3;
    public static final int STATE_NONE = 0;
    public final Handler a;
    public a b;
    public b c;
    public c d;
    public int e = 0;
    public int f = 0;

    public BluetoothSppService(Handler handler) {
        this.a = handler;
    }

    public final synchronized void a() {
        int state = getState();
        this.e = state;
        if (state != this.f) {
            Logger.d("BluetoothSppService", "notifyState() " + this.f + " -> " + this.e);
            int i = this.e;
            this.f = i;
            this.a.obtainMessage(1, i, -1).sendToTarget();
        }
    }

    public synchronized void connect(BluetoothDevice bluetoothDevice, UUID uuid) {
        b bVar;
        a aVar;
        try {
            Logger.d("BluetoothSppService", "connect to: " + bluetoothDevice);
            Objects.toString(bluetoothDevice);
            if (this.e == 3 && (aVar = this.b) != null) {
                aVar.a();
                this.b = null;
            }
            if (this.e == 1 && (bVar = this.c) != null) {
                bVar.a();
                this.c = null;
            }
            c cVar = this.d;
            if (cVar != null) {
                cVar.a();
                this.d = null;
            }
            b bVar2 = new b(this, bluetoothDevice, uuid);
            this.c = bVar2;
            bVar2.start();
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void connected(BluetoothSocket bluetoothSocket, BluetoothDevice bluetoothDevice) {
        try {
            Logger.d("BluetoothSppService", "connected");
            a aVar = this.b;
            if (aVar != null) {
                aVar.a();
                this.b = null;
            }
            b bVar = this.c;
            if (bVar != null) {
                bVar.a();
                this.c = null;
            }
            c cVar = this.d;
            if (cVar != null) {
                cVar.a();
                this.d = null;
            }
            c cVar2 = new c(this, bluetoothSocket);
            this.d = cVar2;
            cVar2.start();
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int getState() {
        return this.e;
    }

    public synchronized void listen(UUID uuid) {
        b bVar;
        a aVar;
        try {
            Logger.d("BluetoothSppService", "listen");
            if (this.e == 3 && (aVar = this.b) != null) {
                aVar.a();
                this.b = null;
            }
            if (this.e == 1 && (bVar = this.c) != null) {
                bVar.a();
                this.c = null;
            }
            c cVar = this.d;
            if (cVar != null) {
                cVar.a();
                this.d = null;
            }
            a aVar2 = new a(this, uuid);
            this.b = aVar2;
            aVar2.start();
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void stop() {
        try {
            Logger.d("BluetoothSppService", "stop");
            a aVar = this.b;
            if (aVar != null) {
                aVar.a();
                this.b = null;
            }
            b bVar = this.c;
            if (bVar != null) {
                bVar.a();
                this.c = null;
            }
            c cVar = this.d;
            if (cVar != null) {
                cVar.a();
                this.d = null;
            }
            this.e = 0;
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void write(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.e != 2) {
                    return;
                }
                c cVar = this.d;
                cVar.getClass();
                try {
                    cVar.c.write(bArr);
                    Log.v("SPP_WRITE", ParserUtils.bytesToHex(bArr, false));
                    cVar.d.a.obtainMessage(3, -1, -1, bArr).sendToTarget();
                } catch (IOException e) {
                    Logger.e("BluetoothSppService", "Exception during write", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
