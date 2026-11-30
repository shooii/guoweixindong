package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.IntentSender$SendIntentException;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import androidx.lifecycle.g$a;
import androidx.lifecycle.g$b;
import androidx.lifecycle.j;
import androidx.lifecycle.p;
import androidx.lifecycle.t;
import androidx.lifecycle.w$a;
import androidx.lifecycle.w$c;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class xg0 extends dh0 implements uk2, ob5, e, yb4, hl3, g3, sl3, nm3, am3, em3, uw2, dv1 {
    public static final xg0$c v = new xg0$c(null);
    public final lk0 c = new lk0();
    public final vw2 d = new vw2(new rg0(this));
    public final vb4 e;
    public nb5 f;
    public final xg0$e g;
    public final lj2 h;
    public int i;
    public final AtomicInteger j;
    public final f3 k;
    public final CopyOnWriteArrayList l;
    public final CopyOnWriteArrayList m;
    public final CopyOnWriteArrayList n;
    public final CopyOnWriteArrayList o;
    public final CopyOnWriteArrayList p;
    public final CopyOnWriteArrayList q;
    public boolean r;
    public boolean s;
    public final lj2 t;
    public final lj2 u;

    public xg0() {
        vb4 vb4VarB = vb4.c.b(this);
        this.e = vb4VarB;
        this.g = P();
        this.h = rj2.a(new xg0$i(this));
        this.j = new AtomicInteger();
        this.k = new xg0$g(this);
        this.l = new CopyOnWriteArrayList();
        this.m = new CopyOnWriteArrayList();
        this.n = new CopyOnWriteArrayList();
        this.o = new CopyOnWriteArrayList();
        this.p = new CopyOnWriteArrayList();
        this.q = new CopyOnWriteArrayList();
        if (getLifecycle() == null) {
            uk5.a("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        getLifecycle().a(new sg0(this));
        getLifecycle().a(new tg0(this));
        getLifecycle().a(new xg0$a(this));
        vb4VarB.c();
        t.c(this);
        j().c("android:support:activity-result", new ug0(this));
        N(new vg0(this));
        this.t = rj2.a(new xg0$h(this));
        this.u = rj2.a(new xg0$j(this));
    }

    public static void C(fl3 fl3Var, xg0 xg0Var, uk2 uk2Var, g$a g_a) {
        uk2Var.getClass();
        g_a.getClass();
        if (g_a == g$a.ON_CREATE) {
            fl3Var.n(xg0$b.a.a(xg0Var));
        }
    }

    public static void D(xg0 xg0Var, Context context) {
        context.getClass();
        Bundle bundleA = xg0Var.j().a("android:support:activity-result");
        if (bundleA != null) {
            xg0Var.k.j(bundleA);
        }
    }

    public static void E(xg0 xg0Var) {
        xg0Var.T();
    }

    public static void F(xg0 xg0Var, uk2 uk2Var, g$a g_a) {
        Window window;
        View viewPeekDecorView;
        uk2Var.getClass();
        g_a.getClass();
        if (g_a != g$a.ON_STOP || (window = xg0Var.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    public static void G(xg0 xg0Var, uk2 uk2Var, g$a g_a) {
        uk2Var.getClass();
        g_a.getClass();
        if (g_a == g$a.ON_DESTROY) {
            xg0Var.c.b();
            if (!xg0Var.isChangingConfigurations()) {
                xg0Var.i().a();
            }
            xg0Var.g.a();
        }
    }

    public static Bundle H(xg0 xg0Var) {
        Bundle bundle = new Bundle();
        xg0Var.k.k(bundle);
        return bundle;
    }

    public static final /* synthetic */ void I(xg0 xg0Var, fl3 fl3Var) {
        xg0Var.M(fl3Var);
    }

    public static final /* synthetic */ void J(xg0 xg0Var) {
        xg0Var.Q();
    }

    public static final /* synthetic */ xg0$e K(xg0 xg0Var) {
        return xg0Var.g;
    }

    public static final /* synthetic */ void L(xg0 xg0Var) {
        super.onBackPressed();
    }

    public final void M(fl3 fl3Var) {
        getLifecycle().a(new wg0(fl3Var, this));
    }

    public final void N(ul3 ul3Var) {
        ul3Var.getClass();
        this.c.a(ul3Var);
    }

    public final void O(yj0 yj0Var) {
        yj0Var.getClass();
        this.n.add(yj0Var);
    }

    public final xg0$e P() {
        return new xg0$f(this);
    }

    public final void Q() {
        if (this.f == null) {
            xg0$d xg0_d = (xg0$d) getLastNonConfigurationInstance();
            if (xg0_d != null) {
                this.f = xg0_d.a();
            }
            if (this.f == null) {
                this.f = new nb5();
            }
        }
    }

    public cv1 R() {
        return (cv1) this.h.getValue();
    }

    public void S() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        gc5.a(decorView, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        jc5.a(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        ic5.a(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        hc5.a(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        fc5.a(decorView5, this);
    }

    public void T() {
        invalidateOptionsMenu();
    }

    public Object U() {
        return null;
    }

    public final d3 V(x2 x2Var, w2 w2Var) {
        x2Var.getClass();
        w2Var.getClass();
        return W(x2Var, this.k, w2Var);
    }

    public final d3 W(x2 x2Var, f3 f3Var, w2 w2Var) {
        x2Var.getClass();
        f3Var.getClass();
        w2Var.getClass();
        return f3Var.m("activity_rq#" + this.j.getAndIncrement(), this, x2Var, w2Var);
    }

    @Override // defpackage.uw2
    public void b(bx2 bx2Var) {
        bx2Var.getClass();
        this.d.a(bx2Var);
    }

    @Override // defpackage.em3
    public final void f(yj0 yj0Var) {
        yj0Var.getClass();
        this.p.add(yj0Var);
    }

    @Override // defpackage.g3
    public final f3 g() {
        return this.k;
    }

    @Override // defpackage.dh0, defpackage.uk2
    public g getLifecycle() {
        return super.getLifecycle();
    }

    @Override // defpackage.ob5
    public nb5 i() {
        if (getApplication() == null) {
            uk5.a("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        Q();
        nb5 nb5Var = this.f;
        nb5Var.getClass();
        return nb5Var;
    }

    @Override // defpackage.yb4
    public final tb4 j() {
        return this.e.b();
    }

    @Override // defpackage.sl3
    public final void m(yj0 yj0Var) {
        yj0Var.getClass();
        this.l.add(yj0Var);
    }

    @Override // defpackage.am3
    public final void n(yj0 yj0Var) {
        yj0Var.getClass();
        this.o.remove(yj0Var);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.k.e(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        p().k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((yj0) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.dh0, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.d(bundle);
        this.c.c(this);
        super.onCreate(bundle);
        p.b.b(this);
        int i = this.i;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity, android.view.Window$Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        this.d.b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window$Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.d.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.r = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.r = false;
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((yj0) it.next()).accept(new a33(z, configuration));
            }
        } catch (Throwable th) {
            this.r = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            ((yj0) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window$Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        this.d.c(menu);
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.s = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.s = false;
            Iterator it = this.p.iterator();
            while (it.hasNext()) {
                ((yj0) it.next()).accept(new jt3(z, configuration));
            }
        } catch (Throwable th) {
            this.s = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window$Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        this.d.e(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.k.e(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        xg0$d xg0_d;
        Object objU = U();
        nb5 nb5VarA = this.f;
        if (nb5VarA == null && (xg0_d = (xg0$d) getLastNonConfigurationInstance()) != null) {
            nb5VarA = xg0_d.a();
        }
        if (nb5VarA == null && objU == null) {
            return null;
        }
        xg0$d xg0_d2 = new xg0$d();
        xg0_d2.b(objU);
        xg0_d2.c(nb5VarA);
        return xg0_d2;
    }

    @Override // defpackage.dh0, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        if (getLifecycle() instanceof j) {
            g lifecycle = getLifecycle();
            lifecycle.getClass();
            ((j) lifecycle).m(g$b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.e.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((yj0) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // defpackage.hl3
    public final fl3 p() {
        return (fl3) this.u.getValue();
    }

    @Override // androidx.lifecycle.e
    public w$c q() {
        return (w$c) this.t.getValue();
    }

    @Override // androidx.lifecycle.e
    public kl0 r() {
        e33 e33Var = new e33(null, 1, null);
        if (getApplication() != null) {
            kl0$c kl0_c = w$a.h;
            Application application = getApplication();
            application.getClass();
            e33Var.c(kl0_c, application);
        }
        e33Var.c(t.a, this);
        e33Var.c(t.b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            e33Var.c(t.c, extras);
        }
        return e33Var;
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (v15.c()) {
                v15.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            R().b();
        } finally {
            v15.b();
        }
    }

    @Override // defpackage.am3
    public final void s(yj0 yj0Var) {
        yj0Var.getClass();
        this.o.add(yj0Var);
    }

    @Override // android.app.Activity
    public abstract void setContentView(int i);

    @Override // android.app.Activity
    public void setContentView(View view) {
        S();
        xg0$e xg0_e = this.g;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        xg0_e.i(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender$SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // defpackage.nm3
    public final void t(yj0 yj0Var) {
        yj0Var.getClass();
        this.m.add(yj0Var);
    }

    @Override // defpackage.nm3
    public final void u(yj0 yj0Var) {
        yj0Var.getClass();
        this.m.remove(yj0Var);
    }

    @Override // defpackage.uw2
    public void w(bx2 bx2Var) {
        bx2Var.getClass();
        this.d.f(bx2Var);
    }

    @Override // defpackage.sl3
    public final void x(yj0 yj0Var) {
        yj0Var.getClass();
        this.l.remove(yj0Var);
    }

    @Override // defpackage.em3
    public final void z(yj0 yj0Var) {
        yj0Var.getClass();
        this.p.remove(yj0Var);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender$SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.r) {
            return;
        }
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((yj0) it.next()).accept(new a33(z));
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.s) {
            return;
        }
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ((yj0) it.next()).accept(new jt3(z));
        }
    }
}
