package defpackage;

import android.bluetooth.BluetoothDevice;
import net.bitdynamic.bitdynamicapp.view.DeviceAddActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class vy0 implements Runnable {
    public final /* synthetic */ DeviceAddActivity a;
    public final /* synthetic */ BluetoothDevice b;

    public /* synthetic */ vy0(DeviceAddActivity deviceAddActivity, BluetoothDevice bluetoothDevice) {
        this.a = deviceAddActivity;
        this.b = bluetoothDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceAddActivity.O0(this.a, this.b);
    }
}
