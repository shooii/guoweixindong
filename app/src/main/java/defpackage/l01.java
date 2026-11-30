package defpackage;

import android.bluetooth.BluetoothDevice;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class l01 {
    public static BluetoothDevice a(String str, o94 o94Var) {
        return o94Var.a(str);
    }

    public static ii0 b(cq cqVar) {
        return new l01$a(cqVar);
    }

    public static cq c() {
        return cq.r(t94.DISCONNECTED);
    }

    public static kz4 d(zc4 zc4Var) {
        return new kz4(10L, TimeUnit.SECONDS, zc4Var);
    }
}
