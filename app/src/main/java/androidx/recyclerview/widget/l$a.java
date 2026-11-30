package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.f2;
import defpackage.g2;
import defpackage.va5;
import defpackage.x1;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$a extends x1 {
    public final l d;
    public Map e = new WeakHashMap();

    public l$a(l lVar) {
        this.d = lVar;
    }

    @Override // defpackage.x1
    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        x1 x1Var = (x1) this.e.get(view);
        return x1Var != null ? x1Var.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
    }

    @Override // defpackage.x1
    public g2 b(View view) {
        x1 x1Var = (x1) this.e.get(view);
        return x1Var != null ? x1Var.b(view) : super.b(view);
    }

    @Override // defpackage.x1
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        x1 x1Var = (x1) this.e.get(view);
        if (x1Var != null) {
            x1Var.f(view, accessibilityEvent);
        } else {
            super.f(view, accessibilityEvent);
        }
    }

    @Override // defpackage.x1
    public void g(View view, f2 f2Var) {
        if (this.d.o() || this.d.d.getLayoutManager() == null) {
            super.g(view, f2Var);
            return;
        }
        this.d.d.getLayoutManager().O0(view, f2Var);
        x1 x1Var = (x1) this.e.get(view);
        if (x1Var != null) {
            x1Var.g(view, f2Var);
        } else {
            super.g(view, f2Var);
        }
    }

    @Override // defpackage.x1
    public void h(View view, AccessibilityEvent accessibilityEvent) {
        x1 x1Var = (x1) this.e.get(view);
        if (x1Var != null) {
            x1Var.h(view, accessibilityEvent);
        } else {
            super.h(view, accessibilityEvent);
        }
    }

    @Override // defpackage.x1
    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        x1 x1Var = (x1) this.e.get(viewGroup);
        return x1Var != null ? x1Var.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.x1
    public boolean j(View view, int i, Bundle bundle) {
        if (this.d.o() || this.d.d.getLayoutManager() == null) {
            return super.j(view, i, bundle);
        }
        x1 x1Var = (x1) this.e.get(view);
        if (x1Var != null) {
            if (x1Var.j(view, i, bundle)) {
                return true;
            }
        } else if (super.j(view, i, bundle)) {
            return true;
        }
        return this.d.d.getLayoutManager().i1(view, i, bundle);
    }

    @Override // defpackage.x1
    public void l(View view, int i) {
        x1 x1Var = (x1) this.e.get(view);
        if (x1Var != null) {
            x1Var.l(view, i);
        } else {
            super.l(view, i);
        }
    }

    @Override // defpackage.x1
    public void m(View view, AccessibilityEvent accessibilityEvent) {
        x1 x1Var = (x1) this.e.get(view);
        if (x1Var != null) {
            x1Var.m(view, accessibilityEvent);
        } else {
            super.m(view, accessibilityEvent);
        }
    }

    public x1 n(View view) {
        return (x1) this.e.remove(view);
    }

    public void o(View view) {
        x1 x1VarK = va5.k(view);
        if (x1VarK == null || x1VarK == this) {
            return;
        }
        this.e.put(view, x1VarK);
    }
}
