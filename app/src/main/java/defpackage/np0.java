package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Handler$Callback;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class np0 {
    public static final String k = "np0";
    public a50 a;
    public HandlerThread b;
    public Handler c;
    public dp0 d;
    public Handler e;
    public Rect f;
    public boolean g = false;
    public final Object h = new Object();
    public final Handler$Callback i = new np0$a(this);
    public final xw3 j = new np0$b(this);

    public np0(a50 a50Var, dp0 dp0Var, Handler handler) {
        d85.a();
        this.a = a50Var;
        this.d = dp0Var;
        this.e = handler;
    }

    public static /* synthetic */ void a(np0 np0Var, ck4 ck4Var) {
        np0Var.g(ck4Var);
    }

    public static /* synthetic */ void b(np0 np0Var) {
        np0Var.h();
    }

    public static /* synthetic */ Object c(np0 np0Var) {
        return np0Var.h;
    }

    public static /* synthetic */ boolean d(np0 np0Var) {
        return np0Var.g;
    }

    public static /* synthetic */ Handler e(np0 np0Var) {
        return np0Var.c;
    }

    public wp2 f(ck4 ck4Var) {
        if (this.f == null) {
            return null;
        }
        return ck4Var.a();
    }

    public final void g(ck4 ck4Var) {
        System.currentTimeMillis();
        ck4Var.d(this.f);
        wp2 wp2VarF = f(ck4Var);
        w74 w74VarC = wp2VarF != null ? this.d.c(wp2VarF) : null;
        if (w74VarC != null) {
            System.currentTimeMillis();
            if (this.e != null) {
                Message messageObtain = Message.obtain(this.e, g14.g, new cn(w74VarC, ck4Var));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.e;
            if (handler != null) {
                Message.obtain(handler, g14.f).sendToTarget();
            }
        }
        if (this.e != null) {
            Message.obtain(this.e, g14.h, cn.f(this.d.d(), ck4Var)).sendToTarget();
        }
        h();
    }

    public final void h() {
        this.a.s(this.j);
    }

    public void i(Rect rect) {
        this.f = rect;
    }

    public void j(dp0 dp0Var) {
        this.d = dp0Var;
    }

    public void k() {
        d85.a();
        HandlerThread handlerThread = new HandlerThread(k);
        this.b = handlerThread;
        handlerThread.start();
        this.c = new Handler(this.b.getLooper(), this.i);
        this.g = true;
        h();
    }

    public void l() {
        d85.a();
        synchronized (this.h) {
            this.g = false;
            this.c.removeCallbacksAndMessages(null);
            this.b.quit();
        }
    }
}
