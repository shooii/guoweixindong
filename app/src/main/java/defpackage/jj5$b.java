package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jj5$b extends Handler {
    public final WeakReference a;

    public jj5$b(jj5 jj5Var) {
        this.a = new WeakReference(jj5Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        jj5 jj5Var = (jj5) this.a.get();
        if (jj5Var == null || message == null || (obj = message.obj) == null) {
            return;
        }
        jj5.c(jj5Var, (String) obj, message.what);
    }

    public jj5$b(Looper looper, jj5 jj5Var) {
        super(looper);
        this.a = new WeakReference(jj5Var);
    }
}
