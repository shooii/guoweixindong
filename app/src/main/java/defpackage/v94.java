package defpackage;

import android.bluetooth.BluetoothDevice;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class v94 implements u94 {
    public final BluetoothDevice a;
    public final ni0 b;
    public final cq c;
    public final fa0 d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public v94(BluetoothDevice bluetoothDevice, ni0 ni0Var, cq cqVar, fa0 fa0Var) {
        this.a = bluetoothDevice;
        this.b = ni0Var;
        this.c = cqVar;
        this.d = fa0Var;
    }

    public final String a(boolean z) {
        return (!z || this.d.a()) ? this.a.getName() : "[NO BLUETOOTH_CONNECT PERMISSION]";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v94) {
            return this.a.equals(((v94) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "RxBleDeviceImpl{" + zn2.a(this.a.getAddress()) + ", name=" + a(true) + '}';
    }
}
