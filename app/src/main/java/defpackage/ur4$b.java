package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff$Mode;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.g;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ur4$b {
    public q2 A;
    public CharSequence B;
    public CharSequence C;
    public ColorStateList D = null;
    public PorterDuff$Mode E = null;
    public final /* synthetic */ ur4 F;
    public Menu a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public String z;

    public ur4$b(ur4 ur4Var, Menu menu) {
        this.F = ur4Var;
        this.a = menu;
        h();
    }

    public void a() {
        this.h = true;
        i(this.a.add(this.b, this.i, this.j, this.k));
    }

    public SubMenu b() {
        this.h = true;
        SubMenu subMenuAddSubMenu = this.a.addSubMenu(this.b, this.i, this.j, this.k);
        i(subMenuAddSubMenu.getItem());
        return subMenuAddSubMenu;
    }

    public final char c(String str) {
        if (str == null) {
            return (char) 0;
        }
        return str.charAt(0);
    }

    public boolean d() {
        return this.h;
    }

    public final Object e(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.F.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public void f(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = this.F.c.obtainStyledAttributes(attributeSet, a34.j1);
        this.b = typedArrayObtainStyledAttributes.getResourceId(a34.l1, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(a34.n1, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(a34.o1, 0);
        this.e = typedArrayObtainStyledAttributes.getInt(a34.p1, 0);
        this.f = typedArrayObtainStyledAttributes.getBoolean(a34.m1, true);
        this.g = typedArrayObtainStyledAttributes.getBoolean(a34.k1, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void g(AttributeSet attributeSet) {
        tz4 tz4VarT = tz4.t(this.F.c, attributeSet, a34.q1);
        this.i = tz4VarT.m(a34.t1, 0);
        this.j = (tz4VarT.j(a34.w1, this.c) & (-65536)) | (tz4VarT.j(a34.x1, this.d) & 65535);
        this.k = tz4VarT.o(a34.y1);
        this.l = tz4VarT.o(a34.z1);
        this.m = tz4VarT.m(a34.r1, 0);
        this.n = c(tz4VarT.n(a34.A1));
        this.o = tz4VarT.j(a34.H1, 4096);
        this.p = c(tz4VarT.n(a34.B1));
        this.q = tz4VarT.j(a34.L1, 4096);
        if (tz4VarT.r(a34.C1)) {
            this.r = tz4VarT.a(a34.C1, false) ? 1 : 0;
        } else {
            this.r = this.e;
        }
        this.s = tz4VarT.a(a34.u1, false);
        this.t = tz4VarT.a(a34.v1, this.f);
        this.u = tz4VarT.a(a34.s1, this.g);
        this.v = tz4VarT.j(a34.M1, -1);
        this.z = tz4VarT.n(a34.D1);
        this.w = tz4VarT.m(a34.E1, 0);
        this.x = tz4VarT.n(a34.G1);
        String strN = tz4VarT.n(a34.F1);
        this.y = strN;
        boolean z = strN != null;
        if (z && this.w == 0 && this.x == null) {
            this.A = (q2) e(strN, ur4.f, this.F.b);
        } else {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
            }
            this.A = null;
        }
        this.B = tz4VarT.o(a34.I1);
        this.C = tz4VarT.o(a34.N1);
        if (tz4VarT.r(a34.K1)) {
            this.E = u31.d(tz4VarT.j(a34.K1, -1), this.E);
        } else {
            this.E = null;
        }
        if (tz4VarT.r(a34.J1)) {
            this.D = tz4VarT.c(a34.J1);
        } else {
            this.D = null;
        }
        tz4VarT.v();
        this.h = false;
    }

    public void h() {
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = true;
        this.g = true;
    }

    public final void i(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.z != null) {
            if (this.F.c.isRestricted()) {
                uk5.a("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            menuItem.setOnMenuItemClickListener(new ur4$a(this.F.b(), this.z));
        }
        if (this.r >= 2) {
            if (menuItem instanceof g) {
                ((g) menuItem).t(true);
            } else if (menuItem instanceof yw2) {
                ((yw2) menuItem).h(true);
            }
        }
        String str = this.x;
        if (str != null) {
            menuItem.setActionView((View) e(str, ur4.e, this.F.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        q2 q2Var = this.A;
        if (q2Var != null) {
            ww2.a(menuItem, q2Var);
        }
        ww2.c(menuItem, this.B);
        ww2.g(menuItem, this.C);
        ww2.b(menuItem, this.n, this.o);
        ww2.f(menuItem, this.p, this.q);
        PorterDuff$Mode porterDuff$Mode = this.E;
        if (porterDuff$Mode != null) {
            ww2.e(menuItem, porterDuff$Mode);
        }
        ColorStateList colorStateList = this.D;
        if (colorStateList != null) {
            ww2.d(menuItem, colorStateList);
        }
    }
}
