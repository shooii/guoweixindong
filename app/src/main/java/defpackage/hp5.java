package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hp5 {
    public fo5 a;
    public Context b;
    public Messenger c = null;

    public hp5(Context context) {
        this.a = null;
        this.b = null;
        this.b = context.getApplicationContext();
        this.a = new fo5(this.b);
    }

    public final IBinder a(Intent intent) {
        this.a.w(intent);
        this.a.d(intent);
        Messenger messenger = new Messenger(this.a.s());
        this.c = messenger;
        return messenger.getBinder();
    }

    public final void b() {
        try {
            fo5.F();
            this.a.q = gq5.B();
            this.a.r = gq5.g();
            this.a.c();
        } catch (Throwable th) {
            xp5.h(th, "ApsServiceCore", "onCreate");
        }
    }

    public final int c() {
        fo5 fo5Var = this.a;
        return (fo5Var == null || fo5Var.z.isSelfStartServiceEnable()) ? 3 : 2;
    }

    public final void d() {
        try {
            fo5 fo5Var = this.a;
            if (fo5Var != null) {
                fo5Var.s().sendEmptyMessage(11);
            }
        } catch (Throwable th) {
            xp5.h(th, "ApsServiceCore", "onDestroy");
        }
    }
}
