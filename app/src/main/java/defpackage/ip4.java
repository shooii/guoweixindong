package defpackage;

import android.os.Handler$Callback;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ip4 implements Handler$Callback {
    public final /* synthetic */ jp4 a;

    public /* synthetic */ ip4(jp4 jp4Var) {
        this.a = jp4Var;
    }

    @Override // android.os.Handler$Callback
    public final boolean handleMessage(Message message) {
        return jp4.a(this.a, message);
    }
}
