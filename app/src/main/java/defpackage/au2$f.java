package defpackage;

import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Message;
import androidx.media3.exoplayer.g;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class au2$f implements jt2$d, Handler$Callback {
    public final Handler a;
    public final /* synthetic */ au2 b;

    public au2$f(au2 au2Var, jt2 jt2Var) {
        this.b = au2Var;
        Handler handlerA = f85.A(this);
        this.a = handlerA;
        jt2Var.s(this, handlerA);
    }

    @Override // defpackage.jt2$d
    public void a(jt2 jt2Var, long j, long j2) {
        if (Build$VERSION.SDK_INT >= 30) {
            b(j);
        } else {
            this.a.sendMessageAtFrontOfQueue(Message.obtain(this.a, 0, (int) (j >> 32), (int) j));
        }
    }

    public final void b(long j) {
        au2 au2Var = this.b;
        if (this != au2Var.B1 || au2.s2(au2Var) == null) {
            return;
        }
        au2 au2Var2 = this.b;
        if (j == Long.MAX_VALUE) {
            au2.t2(au2Var2);
            return;
        }
        try {
            au2Var2.b3(j);
        } catch (g e) {
            au2.u2(this.b, e);
        }
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        b(f85.o1(message.arg1, message.arg2));
        return true;
    }
}
