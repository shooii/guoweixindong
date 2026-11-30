package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class aj5$b extends Handler {
    public final /* synthetic */ aj5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj5$b(aj5 aj5Var, Looper looper) {
        super(looper);
        this.a = aj5Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            switch (message.what) {
                case 0:
                    this.a.F(message.getData());
                    break;
                case 1:
                    this.a.M(message.getData());
                    break;
                case 2:
                    this.a.S(message.getData());
                    break;
                case 3:
                    this.a.P(message.getData());
                    break;
                case 4:
                    this.a.U(message.getData());
                    break;
                case 5:
                    this.a.R();
                    break;
                case 6:
                    aj5 aj5Var = this.a;
                    aj5Var.m(aj5Var.t);
                    break;
                case 7:
                    this.a.O();
                    break;
                case 8:
                    this.a.c0(message.getData());
                    break;
                case 9:
                    this.a.k(message.getData());
                    break;
                case 10:
                    this.a.K();
                    break;
                case 11:
                    this.a.Y(message.getData());
                    break;
                case 12:
                    this.a.W(message.getData());
                    break;
                case 13:
                    this.a.V();
                    break;
                default:
                    break;
            }
        } catch (Throwable unused) {
        }
    }
}
