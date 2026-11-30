package defpackage;

import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xg0$j extends qi2 implements ev1 {
    final /* synthetic */ xg0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg0$j(xg0 xg0Var) {
        super(0);
        this.this$0 = xg0Var;
    }

    public static void a(xg0 xg0Var, fl3 fl3Var) {
        xg0.I(xg0Var, fl3Var);
    }

    public static void c(xg0 xg0Var) {
        try {
            xg0.L(xg0Var);
        } catch (IllegalStateException e) {
            if (!nc2.a(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!nc2.a(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    public final fl3 invoke() {
        fl3 fl3Var = new fl3(new bh0(this.this$0));
        xg0 xg0Var = this.this$0;
        if (Build$VERSION.SDK_INT >= 33) {
            if (!nc2.a(Looper.myLooper(), Looper.getMainLooper())) {
                new Handler(Looper.getMainLooper()).post(new ch0(xg0Var, fl3Var));
                return fl3Var;
            }
            xg0.I(xg0Var, fl3Var);
        }
        return fl3Var;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m40invoke() {
        return invoke();
    }
}
