package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup$LayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class tb extends gh0 implements hb {
    public nb d;
    public final hi2$a e;

    public tb(Context context, int i) {
        super(context, h(context, i));
        this.e = new sb(this);
        nb nbVarG = g();
        nbVarG.N(h(context, i));
        nbVarG.y(null);
    }

    public static int h(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(k04.w, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.hb
    public p2 a(p2$a p2_a) {
        return null;
    }

    @Override // defpackage.gh0, android.app.Dialog
    public void addContentView(View view, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        g().e(view, viewGroup$LayoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        g().z();
    }

    @Override // android.app.Dialog, android.view.Window$Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return hi2.b(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public View findViewById(int i) {
        return g().l(i);
    }

    public nb g() {
        nb nbVar = this.d;
        if (nbVar != null) {
            return nbVar;
        }
        nb nbVarK = nb.k(this, this);
        this.d = nbVarK;
        return nbVarK;
    }

    public boolean i(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        g().v();
    }

    public boolean k(int i) {
        return g().H(i);
    }

    @Override // defpackage.gh0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        g().u();
        super.onCreate(bundle);
        g().y(bundle);
    }

    @Override // defpackage.gh0, android.app.Dialog
    public void onStop() {
        super.onStop();
        g().E();
    }

    @Override // defpackage.gh0, android.app.Dialog
    public void setContentView(int i) {
        g().I(i);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        g().O(getContext().getString(i));
    }

    @Override // defpackage.gh0, android.app.Dialog
    public void setContentView(View view) {
        g().J(view);
    }

    @Override // defpackage.gh0, android.app.Dialog
    public void setContentView(View view, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        g().K(view, viewGroup$LayoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        g().O(charSequence);
    }

    @Override // defpackage.hb
    public void d(p2 p2Var) {
    }

    @Override // defpackage.hb
    public void e(p2 p2Var) {
    }
}
