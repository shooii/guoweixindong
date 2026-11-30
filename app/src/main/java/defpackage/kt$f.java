package defpackage;

import android.bluetooth.BluetoothDevice;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kt$f extends Thread {
    public final BluetoothDevice a;
    public final /* synthetic */ kt b;

    public kt$f(kt ktVar, BluetoothDevice bluetoothDevice) {
        this.b = ktVar;
        this.a = bluetoothDevice;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            kt.r(this.b, this.a);
        } catch (Exception e) {
            Log.e("AABB", "连接设备异常: " + e.getMessage());
        }
    }
}
