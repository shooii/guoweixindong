package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class iv5 extends Handler {
    public final Looper a;

    public iv5(Looper looper) {
        super(looper);
        this.a = Looper.getMainLooper();
    }
}
