package defpackage;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hv4$b implements mz1$a {
    public Message a;
    public hv4 b;

    public hv4$b() {
    }

    @Override // defpackage.mz1$a
    public void a() {
        ((Message) fw3.n(this.a)).sendToTarget();
        b();
    }

    public final void b() {
        this.a = null;
        this.b = null;
        hv4.o(this);
    }

    public boolean c(Handler handler) {
        boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) fw3.n(this.a));
        b();
        return zSendMessageAtFrontOfQueue;
    }

    public hv4$b d(Message message, hv4 hv4Var) {
        this.a = message;
        this.b = hv4Var;
        return this;
    }

    public /* synthetic */ hv4$b(hv4$a hv4_a) {
        this();
    }
}
