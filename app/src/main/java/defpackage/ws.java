package defpackage;

import android.bluetooth.BluetoothManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ws implements fh1 {
    public final iz3 a;

    public ws(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static ws a(iz3 iz3Var) {
        return new ws(iz3Var);
    }

    public static vs c(BluetoothManager bluetoothManager) {
        return new vs(bluetoothManager);
    }

    public vs b() {
        return c((BluetoothManager) this.a.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
