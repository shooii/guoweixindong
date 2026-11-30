package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ht1 extends dt1 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final int d;
    public final qt1 e;

    public ht1(Activity activity, Context context, Handler handler, int i) {
        this.e = new rt1();
        this.a = activity;
        this.b = (Context) hw3.h(context, "context == null");
        this.c = (Handler) hw3.h(handler, "handler == null");
        this.d = i;
    }

    public Activity h() {
        return this.a;
    }

    public Context k() {
        return this.b;
    }

    public Handler l() {
        return this.c;
    }

    public abstract void o(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object q();

    public abstract LayoutInflater r();

    public void v(ws1 ws1Var, Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            mk0.i(this.b, intent, bundle);
        } else {
            uk5.a("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public abstract void y();

    public ht1(bt1 bt1Var) {
        this(bt1Var, bt1Var, new Handler(), 0);
    }
}
