package defpackage;

import android.os.Handler$Callback;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h74$a implements Handler$Callback {
    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        ((u64) message.obj).n();
        return true;
    }
}
