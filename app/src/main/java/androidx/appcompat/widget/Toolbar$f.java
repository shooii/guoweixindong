package androidx.appcompat.widget;

import android.content.Context;
import android.view.KeyEvent$Callback;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.l;
import defpackage.bd0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Toolbar$f implements i {
    public e a;
    public g b;
    public final /* synthetic */ Toolbar c;

    public Toolbar$f(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean c(e eVar, g gVar) {
        this.c.h();
        ViewParent parent = this.c.h.getParent();
        Toolbar toolbar = this.c;
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.h);
            }
            Toolbar toolbar2 = this.c;
            toolbar2.addView(toolbar2.h);
        }
        this.c.i = gVar.getActionView();
        this.b = gVar;
        ViewParent parent2 = this.c.i.getParent();
        Toolbar toolbar3 = this.c;
        if (parent2 != toolbar3) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar3.i);
            }
            Toolbar$g toolbar$gN = this.c.n();
            Toolbar toolbar4 = this.c;
            toolbar$gN.a = (toolbar4.n & 112) | 8388611;
            toolbar$gN.b = 2;
            toolbar4.i.setLayoutParams(toolbar$gN);
            Toolbar toolbar5 = this.c;
            toolbar5.addView(toolbar5.i);
        }
        this.c.K();
        this.c.requestLayout();
        gVar.r(true);
        KeyEvent$Callback keyEvent$Callback = this.c.i;
        if (keyEvent$Callback instanceof bd0) {
            ((bd0) keyEvent$Callback).onActionViewExpanded();
        }
        this.c.S();
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean e(l lVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void f(boolean z) {
        if (this.b != null) {
            e eVar = this.a;
            if (eVar != null) {
                int size = eVar.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            h(this.a, this.b);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean h(e eVar, g gVar) {
        KeyEvent$Callback keyEvent$Callback = this.c.i;
        if (keyEvent$Callback instanceof bd0) {
            ((bd0) keyEvent$Callback).onActionViewCollapsed();
        }
        Toolbar toolbar = this.c;
        toolbar.removeView(toolbar.i);
        Toolbar toolbar2 = this.c;
        toolbar2.removeView(toolbar2.h);
        Toolbar toolbar3 = this.c;
        toolbar3.i = null;
        toolbar3.a();
        this.b = null;
        this.c.requestLayout();
        gVar.r(false);
        this.c.S();
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void i(Context context, e eVar) {
        g gVar;
        e eVar2 = this.a;
        if (eVar2 != null && (gVar = this.b) != null) {
            eVar2.f(gVar);
        }
        this.a = eVar;
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z) {
    }
}
