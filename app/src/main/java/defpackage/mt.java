package defpackage;

import android.bluetooth.BluetoothProfile;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class mt implements Runnable {
    public final /* synthetic */ kt$c a;
    public final /* synthetic */ BluetoothProfile b;

    public /* synthetic */ mt(kt$c kt_c, BluetoothProfile bluetoothProfile) {
        this.a = kt_c;
        this.b = bluetoothProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kt$c.a(this.a, this.b);
    }
}
