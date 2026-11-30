package defpackage;

import android.bluetooth.BluetoothAdapter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class p94 implements fh1 {
    public final iz3 a;

    public p94(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static p94 a(iz3 iz3Var) {
        return new p94(iz3Var);
    }

    public static o94 c(BluetoothAdapter bluetoothAdapter) {
        return new o94(bluetoothAdapter);
    }

    public o94 b() {
        return c((BluetoothAdapter) this.a.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
