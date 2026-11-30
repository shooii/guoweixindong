package defpackage;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c94 {
    public int a;
    public WindowManager b;
    public OrientationEventListener c;
    public b94 d;

    public static /* synthetic */ WindowManager a(c94 c94Var) {
        return c94Var.b;
    }

    public static /* synthetic */ b94 b(c94 c94Var) {
        return c94Var.d;
    }

    public static /* synthetic */ int c(c94 c94Var) {
        return c94Var.a;
    }

    public static /* synthetic */ int d(c94 c94Var, int i) {
        c94Var.a = i;
        return i;
    }

    public void e(Context context, b94 b94Var) {
        f();
        Context applicationContext = context.getApplicationContext();
        this.d = b94Var;
        this.b = (WindowManager) applicationContext.getSystemService("window");
        c94$a c94_a = new c94$a(this, applicationContext, 3);
        this.c = c94_a;
        c94_a.enable();
        this.a = this.b.getDefaultDisplay().getRotation();
    }

    public void f() {
        OrientationEventListener orientationEventListener = this.c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.c = null;
        this.b = null;
        this.d = null;
    }
}
