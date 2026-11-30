package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class w94 implements fh1 {
    public final iz3 a;
    public final iz3 b;
    public final iz3 c;
    public final iz3 d;

    public w94(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4) {
        this.a = iz3Var;
        this.b = iz3Var2;
        this.c = iz3Var3;
        this.d = iz3Var4;
    }

    public static w94 a(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4) {
        return new w94(iz3Var, iz3Var2, iz3Var3, iz3Var4);
    }

    public static v94 c(BluetoothDevice bluetoothDevice, ni0 ni0Var, cq cqVar, fa0 fa0Var) {
        return new v94(bluetoothDevice, ni0Var, cqVar, fa0Var);
    }

    public v94 b() {
        return c((BluetoothDevice) this.a.get(), (ni0) this.b.get(), (cq) this.c.get(), (fa0) this.d.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
