package defpackage;

import android.content.Context;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.c;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i$a;
import androidx.appcompat.view.menu.j;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ob$s {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public ViewGroup g;
    public View h;
    public View i;
    public e j;
    public c k;
    public Context l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q = false;
    public boolean r;
    public Bundle s;

    public ob$s(int i) {
        this.a = i;
    }

    public j a(i$a i_a) {
        if (this.j == null) {
            return null;
        }
        if (this.k == null) {
            c cVar = new c(this.l, y14.j);
            this.k = cVar;
            cVar.d(i_a);
            this.j.b(this.k);
        }
        return this.k.j(this.g);
    }

    public boolean b() {
        if (this.h == null) {
            return false;
        }
        return this.i != null || this.k.a().getCount() > 0;
    }

    public void c(e eVar) {
        c cVar;
        e eVar2 = this.j;
        if (eVar == eVar2) {
            return;
        }
        if (eVar2 != null) {
            eVar2.O(this.k);
        }
        this.j = eVar;
        if (eVar == null || (cVar = this.k) == null) {
            return;
        }
        eVar.b(cVar);
    }

    public void d(Context context) {
        TypedValue typedValue = new TypedValue();
        Resources$Theme resources$ThemeNewTheme = context.getResources().newTheme();
        resources$ThemeNewTheme.setTo(context.getTheme());
        resources$ThemeNewTheme.resolveAttribute(k04.a, typedValue, true);
        int i = typedValue.resourceId;
        if (i != 0) {
            resources$ThemeNewTheme.applyStyle(i, true);
        }
        resources$ThemeNewTheme.resolveAttribute(k04.C, typedValue, true);
        int i2 = typedValue.resourceId;
        if (i2 != 0) {
            resources$ThemeNewTheme.applyStyle(i2, true);
        } else {
            resources$ThemeNewTheme.applyStyle(n24.a, true);
        }
        ok0 ok0Var = new ok0(context, 0);
        ok0Var.getTheme().setTo(resources$ThemeNewTheme);
        this.l = ok0Var;
        TypedArray typedArrayObtainStyledAttributes = ok0Var.obtainStyledAttributes(a34.v0);
        this.b = typedArrayObtainStyledAttributes.getResourceId(a34.y0, 0);
        this.f = typedArrayObtainStyledAttributes.getResourceId(a34.x0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
