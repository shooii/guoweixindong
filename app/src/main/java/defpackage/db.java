package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup$LayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class db extends bt1 implements hb, qw4$a {
    public nb B;
    public Resources C;

    public db() {
        k0();
    }

    @Override // defpackage.hb
    public p2 a(p2$a p2_a) {
        return null;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        l0();
        i0().e(view, viewGroup$LayoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(i0().i(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        l2 l2VarJ0 = j0();
        if (getWindow().hasFeature(0)) {
            if (l2VarJ0 == null || !l2VarJ0.f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // defpackage.dh0, android.app.Activity, android.view.Window$Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        l2 l2VarJ0 = j0();
        if (keyCode == 82 && l2VarJ0 != null && l2VarJ0.o(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public View findViewById(int i) {
        return i0().l(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return i0().r();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.C == null && r85.c()) {
            this.C = new r85(this, super.getResources());
        }
        Resources resources = this.C;
        return resources == null ? super.getResources() : resources;
    }

    @Override // defpackage.qw4$a
    public Intent h() {
        return x33.a(this);
    }

    public nb i0() {
        nb nbVar = this.B;
        if (nbVar != null) {
            return nbVar;
        }
        nb nbVarJ = nb.j(this, this);
        this.B = nbVarJ;
        return nbVarJ;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        i0().v();
    }

    public l2 j0() {
        return i0().t();
    }

    public final void k0() {
        j().c("androidx:appcompat", new db$a(this));
        N(new db$b(this));
    }

    public final void l0() {
        gc5.a(getWindow().getDecorView(), this);
        jc5.a(getWindow().getDecorView(), this);
        ic5.a(getWindow().getDecorView(), this);
        hc5.a(getWindow().getDecorView(), this);
    }

    public void m0(qw4 qw4Var) {
        qw4Var.c(this);
    }

    @Override // defpackage.xg0, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i0().x(configuration);
        if (this.C != null) {
            this.C.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window$Callback
    public void onContentChanged() {
        q0();
    }

    @Override // defpackage.bt1, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i0().z();
    }

    @Override // android.app.Activity, android.view.KeyEvent$Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (s0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // defpackage.bt1, defpackage.xg0, android.app.Activity, android.view.Window$Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        l2 l2VarJ0 = j0();
        if (menuItem.getItemId() != 16908332 || l2VarJ0 == null || (l2VarJ0.i() & 4) == 0) {
            return false;
        }
        return r0();
    }

    @Override // android.app.Activity, android.view.Window$Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // defpackage.xg0, android.app.Activity, android.view.Window$Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        i0().A(bundle);
    }

    @Override // defpackage.bt1, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        i0().B();
    }

    @Override // defpackage.bt1, android.app.Activity
    public void onStart() {
        super.onStart();
        i0().D();
    }

    @Override // defpackage.bt1, android.app.Activity
    public void onStop() {
        super.onStop();
        i0().E();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        i0().O(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        l2 l2VarJ0 = j0();
        if (getWindow().hasFeature(0)) {
            if (l2VarJ0 == null || !l2VarJ0.p()) {
                super.openOptionsMenu();
            }
        }
    }

    public boolean r0() {
        Intent intentH = h();
        if (intentH == null) {
            return false;
        }
        if (!u0(intentH)) {
            t0(intentH);
            return true;
        }
        qw4 qw4VarF = qw4.f(this);
        m0(qw4VarF);
        p0(qw4VarF);
        qw4VarF.g();
        try {
            s2.j(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public final boolean s0(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.xg0, android.app.Activity
    public void setContentView(int i) {
        l0();
        i0().I(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        i0().N(i);
    }

    public void t0(Intent intent) {
        x33.e(this, intent);
    }

    public boolean u0(Intent intent) {
        return x33.f(this, intent);
    }

    @Override // defpackage.xg0, android.app.Activity
    public void setContentView(View view) {
        l0();
        i0().J(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        l0();
        i0().K(view, viewGroup$LayoutParams);
    }

    public void q0() {
    }

    @Override // defpackage.hb
    public void d(p2 p2Var) {
    }

    @Override // defpackage.hb
    public void e(p2 p2Var) {
    }

    public void n0(xm2 xm2Var) {
    }

    public void o0(int i) {
    }

    public void p0(qw4 qw4Var) {
    }
}
