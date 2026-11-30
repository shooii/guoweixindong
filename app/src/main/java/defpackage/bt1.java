package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.g$a;
import androidx.lifecycle.g$b;
import androidx.lifecycle.j;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bt1 extends xg0 implements s2$b {
    public boolean y;
    public boolean z;
    public final ft1 w = ft1.b(new bt1$a(this));
    public final j x = new j(this);
    public boolean A = true;

    public bt1() {
        d0();
    }

    public static /* synthetic */ void X(bt1 bt1Var, Context context) {
        bt1Var.w.a(null);
    }

    public static /* synthetic */ void Y(bt1 bt1Var, Configuration configuration) {
        bt1Var.w.m();
    }

    public static /* synthetic */ Bundle Z(bt1 bt1Var) {
        bt1Var.e0();
        bt1Var.x.h(g$a.ON_STOP);
        return new Bundle();
    }

    public static /* synthetic */ void a0(bt1 bt1Var, Intent intent) {
        bt1Var.w.m();
    }

    public static boolean f0(qt1 qt1Var, g$b g_b) {
        boolean zF0 = false;
        for (ws1 ws1Var : qt1Var.s0()) {
            if (ws1Var != null) {
                if (ws1Var.E() != null) {
                    zF0 |= f0(ws1Var.u(), g_b);
                }
                ju1 ju1Var = ws1Var.U;
                if (ju1Var != null && ju1Var.getLifecycle().b().isAtLeast(g$b.STARTED)) {
                    ws1Var.U.f(g_b);
                    zF0 = true;
                }
                if (ws1Var.T.b().isAtLeast(g$b.STARTED)) {
                    ws1Var.T.m(g_b);
                    zF0 = true;
                }
            }
        }
        return zF0;
    }

    public final View b0(View view, String str, Context context, AttributeSet attributeSet) {
        return this.w.n(view, str, context, attributeSet);
    }

    public qt1 c0() {
        return this.w.l();
    }

    public final void d0() {
        j().c("android:support:lifecycle", new xs1(this));
        m(new ys1(this));
        O(new zs1(this));
        N(new at1(this));
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (A(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.y);
            printWriter.print(" mResumed=");
            printWriter.print(this.z);
            printWriter.print(" mStopped=");
            printWriter.print(this.A);
            if (getApplication() != null) {
                tm2.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.w.l().U(str, fileDescriptor, printWriter, strArr);
        }
    }

    public void e0() {
        while (f0(c0(), g$b.CREATED)) {
        }
    }

    public void h0() {
        this.x.h(g$a.ON_RESUME);
        this.w.h();
    }

    @Override // defpackage.xg0, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.w.m();
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.xg0, defpackage.dh0, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.x.h(g$a.ON_CREATE);
        this.w.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater$Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewB0 = b0(null, str, context, attributeSet);
        return viewB0 == null ? super.onCreateView(str, context, attributeSet) : viewB0;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.w.f();
        this.x.h(g$a.ON_DESTROY);
    }

    @Override // defpackage.xg0, android.app.Activity, android.view.Window$Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.w.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.z = false;
        this.w.g();
        this.x.h(g$a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        h0();
    }

    @Override // defpackage.xg0, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.w.m();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.w.m();
        super.onResume();
        this.z = true;
        this.w.k();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.w.m();
        super.onStart();
        this.A = false;
        if (!this.y) {
            this.y = true;
            this.w.c();
        }
        this.w.k();
        this.x.h(g$a.ON_START);
        this.w.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.w.m();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.A = true;
        e0();
        this.w.j();
        this.x.h(g$a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater$Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewB0 = b0(view, str, context, attributeSet);
        return viewB0 == null ? super.onCreateView(view, str, context, attributeSet) : viewB0;
    }

    public void g0(ws1 ws1Var) {
    }

    @Override // defpackage.s2$b
    public final void o(int i) {
    }
}
