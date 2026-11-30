package defpackage;

import android.os.Handler$Callback;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rx1$c implements Handler$Callback {
    public final /* synthetic */ rx1 a;

    public rx1$c(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.a.m((rx1$a) message.obj);
            return true;
        }
        if (i != 2) {
            return false;
        }
        this.a.d.l((rx1$a) message.obj);
        return false;
    }
}
