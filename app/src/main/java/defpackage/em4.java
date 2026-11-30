package defpackage;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.e$a;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class em4 extends p2 implements e$a {
    public Context c;
    public ActionBarContextView d;
    public p2$a e;
    public WeakReference f;
    public boolean g;
    public boolean h;
    public e i;

    public em4(Context context, ActionBarContextView actionBarContextView, p2$a p2_a, boolean z) {
        this.c = context;
        this.d = actionBarContextView;
        this.e = p2_a;
        e eVarS = new e(actionBarContextView.getContext()).S(1);
        this.i = eVarS;
        eVarS.R(this);
        this.h = z;
    }

    @Override // androidx.appcompat.view.menu.e$a
    public boolean a(e eVar, MenuItem menuItem) {
        return this.e.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e$a
    public void b(e eVar) {
        k();
        this.d.l();
    }

    @Override // defpackage.p2
    public void c() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.e.b(this);
    }

    @Override // defpackage.p2
    public View d() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.p2
    public Menu e() {
        return this.i;
    }

    @Override // defpackage.p2
    public MenuInflater f() {
        return new ur4(this.d.getContext());
    }

    @Override // defpackage.p2
    public CharSequence g() {
        return this.d.getSubtitle();
    }

    @Override // defpackage.p2
    public CharSequence i() {
        return this.d.getTitle();
    }

    @Override // defpackage.p2
    public void k() {
        this.e.d(this, this.i);
    }

    @Override // defpackage.p2
    public boolean l() {
        return this.d.j();
    }

    @Override // defpackage.p2
    public void m(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.p2
    public void n(int i) {
        o(this.c.getString(i));
    }

    @Override // defpackage.p2
    public void o(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // defpackage.p2
    public void q(int i) {
        r(this.c.getString(i));
    }

    @Override // defpackage.p2
    public void r(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // defpackage.p2
    public void s(boolean z) {
        super.s(z);
        this.d.setTitleOptional(z);
    }
}
