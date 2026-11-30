package defpackage;

import android.bluetooth.BluetoothGatt;
import net.bitdynamic.bitdynamicapp.view.DeviceAddActivity$f;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class bz0 implements Runnable {
    public final /* synthetic */ DeviceAddActivity$f a;
    public final /* synthetic */ BluetoothGatt b;

    public /* synthetic */ bz0(DeviceAddActivity$f deviceAddActivity$f, BluetoothGatt bluetoothGatt) {
        this.a = deviceAddActivity$f;
        this.b = bluetoothGatt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceAddActivity$f.a(this.a, this.b);
    }
}
