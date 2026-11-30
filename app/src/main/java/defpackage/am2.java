package defpackage;

import android.os.Handler$Callback;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class am2 implements Handler$Callback {
    public final /* synthetic */ cm2 a;

    public /* synthetic */ am2(cm2 cm2Var) {
        this.a = cm2Var;
    }

    @Override // android.os.Handler$Callback
    public final boolean handleMessage(Message message) {
        return cm2.b(this.a, message);
    }
}
