package defpackage;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a16 extends fn6 {
    public final /* synthetic */ xn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a16(xn xnVar, Looper looper) {
        super(looper);
        this.b = xnVar;
    }

    public static final void a(Message message) {
        j46 j46Var = (j46) message.obj;
        j46Var.b();
        j46Var.e();
    }

    public static final boolean b(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.b.C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !this.b.p()) || message.what == 5)) && !this.b.isConnecting()) {
            a(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            xn.U(this.b, new hi0(message.arg2));
            if (xn.c0(this.b)) {
                xn xnVar = this.b;
                if (!xn.a0(xnVar)) {
                    xn.W(xnVar, 3, null);
                    return;
                }
            }
            xn xnVar2 = this.b;
            hi0 hi0VarO = xn.O(xnVar2) != null ? xn.O(xnVar2) : new hi0(8);
            this.b.p.a(hi0VarO);
            this.b.H(hi0VarO);
            return;
        }
        if (i2 == 5) {
            xn xnVar3 = this.b;
            hi0 hi0VarO2 = xn.O(xnVar3) != null ? xn.O(xnVar3) : new hi0(8);
            this.b.p.a(hi0VarO2);
            this.b.H(hi0VarO2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            hi0 hi0Var = new hi0(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.b.p.a(hi0Var);
            this.b.H(hi0Var);
            return;
        }
        if (i2 == 6) {
            xn.W(this.b, 5, null);
            xn xnVar4 = this.b;
            if (xn.P(xnVar4) != null) {
                xn.P(xnVar4).onConnectionSuspended(message.arg2);
            }
            this.b.I(message.arg2);
            xn.b0(this.b, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.b.isConnected()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((j46) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
