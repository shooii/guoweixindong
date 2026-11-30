package defpackage;

import android.bluetooth.BluetoothDevice;
import net.bitdynamic.bitdynamicapp.view.MainActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class kq2 implements Runnable {
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ BluetoothDevice b;

    public /* synthetic */ kq2(MainActivity mainActivity, BluetoothDevice bluetoothDevice) {
        this.a = mainActivity;
        this.b = bluetoothDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MainActivity.X0(this.a, this.b);
    }
}
