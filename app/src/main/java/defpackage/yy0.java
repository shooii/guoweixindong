package defpackage;

import android.bluetooth.BluetoothDevice;
import net.bitdynamic.bitdynamicapp.view.DeviceAddActivity$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class yy0 implements Runnable {
    public final /* synthetic */ DeviceAddActivity$b a;
    public final /* synthetic */ BluetoothDevice b;

    public /* synthetic */ yy0(DeviceAddActivity$b deviceAddActivity$b, BluetoothDevice bluetoothDevice) {
        this.a = deviceAddActivity$b;
        this.b = bluetoothDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceAddActivity$b.a(this.a, this.b);
    }
}
