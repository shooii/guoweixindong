package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dt0$d extends Handler {
    public final /* synthetic */ dt0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt0$d(dt0 dt0Var, Looper looper) {
        super(looper);
        this.a = dt0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null) {
            return;
        }
        for (ct0 ct0Var : dt0.l(this.a)) {
            if (ct0Var.x(bArr)) {
                ct0Var.D(message.what);
                return;
            }
        }
    }
}
