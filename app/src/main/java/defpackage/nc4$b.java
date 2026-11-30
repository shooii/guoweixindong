package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class nc4$b implements vv1 {
    public z94 a(z94 z94Var) {
        BluetoothDevice bluetoothDeviceB = z94Var.b();
        int iC = z94Var.c();
        long jF = z94Var.f();
        z94Var.e();
        return new z94(bluetoothDeviceB, iC, jF, null, dc4.CALLBACK_TYPE_FIRST_MATCH, z94Var.g(), z94Var.a());
    }

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((z94) obj);
    }
}
