package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup$LayoutParams;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.g;
import androidx.lifecycle.g$a;
import androidx.lifecycle.j;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh0 extends Dialog implements uk2, hl3, yb4 {
    public j a;
    public final vb4 b;
    public final fl3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh0(Context context, int i) {
        super(context, i);
        context.getClass();
        this.b = vb4.c.b(this);
        this.c = new fl3(new fh0(this));
    }

    public static void b(gh0 gh0Var) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        view.getClass();
        f();
        super.addContentView(view, viewGroup$LayoutParams);
    }

    public final j c() {
        j jVar = this.a;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this);
        this.a = jVar2;
        return jVar2;
    }

    public void f() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        gc5.a(decorView, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        hc5.a(decorView2, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        ic5.a(decorView3, this);
    }

    @Override // defpackage.uk2
    public g getLifecycle() {
        return c();
    }

    @Override // defpackage.yb4
    public tb4 j() {
        return this.b.b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.c.k();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build$VERSION.SDK_INT >= 33) {
            fl3 fl3Var = this.c;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            fl3Var.n(onBackInvokedDispatcher);
        }
        this.b.d(bundle);
        c().h(g$a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.b.e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        c().h(g$a.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        c().h(g$a.ON_DESTROY);
        this.a = null;
        super.onStop();
    }

    @Override // defpackage.hl3
    public final fl3 p() {
        return this.c;
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        f();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        f();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        view.getClass();
        f();
        super.setContentView(view, viewGroup$LayoutParams);
    }
}
