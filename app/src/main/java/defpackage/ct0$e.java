package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ct0$e extends Handler {
    public final /* synthetic */ ct0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct0$e(ct0 ct0Var, Looper looper) {
        super(looper);
        this.a = ct0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            ct0.m(this.a, obj, obj2);
        } else {
            if (i != 2) {
                return;
            }
            ct0.n(this.a, obj, obj2);
        }
    }
}
