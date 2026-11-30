package cn.jiguang.commons.G;

import android.bluetooth.BluetoothAdapter;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$c implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ BluetoothAdapter b;
    final /* synthetic */ e c;

    public e$c(e eVar, long j, BluetoothAdapter bluetoothAdapter) {
        this.c = eVar;
        this.a = j;
        this.b = bluetoothAdapter;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (e.a(this.c).get()) {
            cn.jiguang.commons.w.a.f("BluetoothScanner", "scan timeout after " + this.a + "ms");
            this.c.c(this.b);
        }
    }
}
