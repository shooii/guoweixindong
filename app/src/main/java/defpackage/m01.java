package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class m01 implements fh1 {
    public final iz3 a;
    public final iz3 b;

    public m01(iz3 iz3Var, iz3 iz3Var2) {
        this.a = iz3Var;
        this.b = iz3Var2;
    }

    public static m01 a(iz3 iz3Var, iz3 iz3Var2) {
        return new m01(iz3Var, iz3Var2);
    }

    public static BluetoothDevice c(String str, o94 o94Var) {
        return (BluetoothDevice) bw3.d(l01.a(str, o94Var));
    }

    public BluetoothDevice b() {
        return c((String) this.a.get(), (o94) this.b.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
