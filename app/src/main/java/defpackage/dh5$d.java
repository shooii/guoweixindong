package defpackage;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.e$a;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dh5$d extends p2 implements e$a {
    public final Context c;
    public final e d;
    public p2$a e;
    public WeakReference f;
    public final /* synthetic */ dh5 g;

    public dh5$d(dh5 dh5Var, Context context, p2$a p2_a) {
        this.g = dh5Var;
        this.c = context;
        this.e = p2_a;
        e eVarS = new e(context).S(1);
        this.d = eVarS;
        eVarS.R(this);
    }

    @Override // androidx.appcompat.view.menu.e$a
    public boolean a(e eVar, MenuItem menuItem) {
        p2$a p2_a = this.e;
        if (p2_a != null) {
            return p2_a.a(this, menuItem);
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.e$a
    public void b(e eVar) {
        if (this.e == null) {
            return;
        }
        k();
        this.g.g.l();
    }

    @Override // defpackage.p2
    public void c() {
        dh5 dh5Var = this.g;
        if (dh5Var.l != this) {
            return;
        }
        if (dh5.v(dh5Var.t, dh5Var.u, false)) {
            this.e.b(this);
        } else {
            dh5 dh5Var2 = this.g;
            dh5Var2.m = this;
            dh5Var2.n = this.e;
        }
        this.e = null;
        this.g.u(false);
        this.g.g.g();
        dh5 dh5Var3 = this.g;
        dh5Var3.d.setHideOnContentScrollEnabled(dh5Var3.z);
        this.g.l = null;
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
        return this.d;
    }

    @Override // defpackage.p2
    public MenuInflater f() {
        return new ur4(this.c);
    }

    @Override // defpackage.p2
    public CharSequence g() {
        return this.g.g.getSubtitle();
    }

    @Override // defpackage.p2
    public CharSequence i() {
        return this.g.g.getTitle();
    }

    @Override // defpackage.p2
    public void k() {
        if (this.g.l != this) {
            return;
        }
        this.d.d0();
        try {
            this.e.d(this, this.d);
        } finally {
            this.d.c0();
        }
    }

    @Override // defpackage.p2
    public boolean l() {
        return this.g.g.j();
    }

    @Override // defpackage.p2
    public void m(View view) {
        this.g.g.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // defpackage.p2
    public void n(int i) {
        o(this.g.a.getResources().getString(i));
    }

    @Override // defpackage.p2
    public void o(CharSequence charSequence) {
        this.g.g.setSubtitle(charSequence);
    }

    @Override // defpackage.p2
    public void q(int i) {
        r(this.g.a.getResources().getString(i));
    }

    @Override // defpackage.p2
    public void r(CharSequence charSequence) {
        this.g.g.setTitle(charSequence);
    }

    @Override // defpackage.p2
    public void s(boolean z) {
        super.s(z);
        this.g.g.setTitleOptional(z);
    }

    public boolean t() {
        this.d.d0();
        try {
            return this.e.c(this, this.d);
        } finally {
            this.d.c0();
        }
    }
}
