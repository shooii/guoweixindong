package defpackage;

import android.bluetooth.BluetoothProfile;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class u32 implements Runnable {
    public final /* synthetic */ t32$b a;
    public final /* synthetic */ BluetoothProfile b;

    public /* synthetic */ u32(t32$b t32_b, BluetoothProfile bluetoothProfile) {
        this.a = t32_b;
        this.b = bluetoothProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t32$b.a(this.a, this.b);
    }
}
