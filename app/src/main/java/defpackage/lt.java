package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class lt implements Runnable {
    public final /* synthetic */ kt$b a;
    public final /* synthetic */ BluetoothDevice b;

    public /* synthetic */ lt(kt$b kt_b, BluetoothDevice bluetoothDevice) {
        this.a = kt_b;
        this.b = bluetoothDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kt$b.a(this.a, this.b);
    }
}
