package defpackage;

import android.bluetooth.BluetoothDevice;
import net.bitdynamic.bitdynamicapp.view.DeviceAddActivity$e;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class az0 implements Runnable {
    public final /* synthetic */ DeviceAddActivity$e a;
    public final /* synthetic */ BluetoothDevice b;

    public /* synthetic */ az0(DeviceAddActivity$e deviceAddActivity$e, BluetoothDevice bluetoothDevice) {
        this.a = deviceAddActivity$e;
        this.b = bluetoothDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceAddActivity$e.a(this.a, this.b);
    }
}
