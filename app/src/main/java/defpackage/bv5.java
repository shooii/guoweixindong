package defpackage;

import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bv5 extends Handler {
    public final Looper a;

    public bv5(Looper looper) {
        super(looper);
        this.a = Looper.getMainLooper();
    }

    public bv5(Looper looper, Handler$Callback handler$Callback) {
        super(looper, handler$Callback);
        this.a = Looper.getMainLooper();
    }
}
