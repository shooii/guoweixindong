package defpackage;

import android.os.Handler$Callback;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class np0$a implements Handler$Callback {
    public final /* synthetic */ np0 a;

    public np0$a(np0 np0Var) {
        this.a = np0Var;
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == g14.e) {
            np0.a(this.a, (ck4) message.obj);
            return true;
        }
        if (i != g14.i) {
            return true;
        }
        np0.b(this.a);
        return true;
    }
}
