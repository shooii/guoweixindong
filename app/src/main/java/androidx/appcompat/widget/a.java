package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.j$a;
import androidx.appcompat.view.menu.l;
import defpackage.n2;
import defpackage.q2;
import defpackage.q2$a;
import defpackage.y14;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends androidx.appcompat.view.menu.a implements q2$a {
    public a$c A;
    public a$b B;
    public final a$f C;
    public int D;
    public a$d k;
    public Drawable l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public final SparseBooleanArray x;
    public a$e y;
    public a$a z;

    public a(Context context) {
        super(context, y14.c, y14.b);
        this.x = new SparseBooleanArray();
        this.C = new a$f(this);
    }

    public static /* synthetic */ e r(a aVar) {
        return aVar.c;
    }

    public static /* synthetic */ e s(a aVar) {
        return aVar.c;
    }

    public static /* synthetic */ j t(a aVar) {
        return aVar.i;
    }

    public static /* synthetic */ e u(a aVar) {
        return aVar.c;
    }

    public static /* synthetic */ e v(a aVar) {
        return aVar.c;
    }

    public static /* synthetic */ e w(a aVar) {
        return aVar.c;
    }

    public static /* synthetic */ j x(a aVar) {
        return aVar.i;
    }

    public Drawable A() {
        a$d a_d = this.k;
        if (a_d != null) {
            return a_d.getDrawable();
        }
        if (this.m) {
            return this.l;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        a$c a_c = this.A;
        if (a_c != null && (obj = this.i) != null) {
            ((View) obj).removeCallbacks(a_c);
            this.A = null;
            return true;
        }
        a$e a_e = this.y;
        if (a_e == null) {
            return false;
        }
        a_e.b();
        return true;
    }

    public boolean C() {
        a$a a_a = this.z;
        if (a_a == null) {
            return false;
        }
        a_a.b();
        return true;
    }

    public boolean D() {
        return this.A != null || E();
    }

    public boolean E() {
        a$e a_e = this.y;
        return a_e != null && a_e.d();
    }

    public void F(Configuration configuration) {
        if (!this.s) {
            this.r = n2.b(this.b).d();
        }
        e eVar = this.c;
        if (eVar != null) {
            eVar.K(true);
        }
    }

    public void G(boolean z) {
        this.v = z;
    }

    public void H(ActionMenuView actionMenuView) {
        this.i = actionMenuView;
        actionMenuView.a(this.c);
    }

    public void I(Drawable drawable) {
        a$d a_d = this.k;
        if (a_d != null) {
            a_d.setImageDrawable(drawable);
        } else {
            this.m = true;
            this.l = drawable;
        }
    }

    public void J(boolean z) {
        this.n = z;
        this.o = true;
    }

    public boolean K() {
        e eVar;
        if (!this.n || E() || (eVar = this.c) == null || this.i == null || this.A != null || eVar.z().isEmpty()) {
            return false;
        }
        a$c a_c = new a$c(this, new a$e(this, this.b, this.c, this.k, true));
        this.A = a_c;
        ((View) this.i).post(a_c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z) {
        y();
        super.b(eVar, z);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.i
    public boolean e(l lVar) {
        boolean z = false;
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        l lVar2 = lVar;
        while (lVar2.e0() != this.c) {
            lVar2 = (l) lVar2.e0();
        }
        View viewZ = z(lVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.D = lVar.getItem().getItemId();
        int size = lVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = lVar.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
        }
        a$a a_a = new a$a(this, this.b, lVar, viewZ);
        this.z = a_a;
        a_a.g(z);
        this.z.k();
        super.e(lVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.i
    public void f(boolean z) {
        super.f(z);
        ((View) this.i).requestLayout();
        e eVar = this.c;
        boolean z2 = false;
        if (eVar != null) {
            ArrayList arrayListS = eVar.s();
            int size = arrayListS.size();
            for (int i = 0; i < size; i++) {
                q2 q2VarB = ((g) arrayListS.get(i)).b();
                if (q2VarB != null) {
                    q2VarB.h(this);
                }
            }
        }
        e eVar2 = this.c;
        ArrayList arrayListZ = eVar2 != null ? eVar2.z() : null;
        if (this.n && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z2 = !((g) arrayListZ.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        a$d a_d = this.k;
        if (z2) {
            if (a_d == null) {
                a_d = new a$d(this, this.a);
                this.k = a_d;
            }
            ViewGroup viewGroup = (ViewGroup) a_d.getParent();
            if (viewGroup != this.i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.i;
                actionMenuView.addView(this.k, actionMenuView.B());
            }
        } else if (a_d != null) {
            Object parent = a_d.getParent();
            Object obj = this.i;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.k);
            }
        }
        ((ActionMenuView) this.i).setOverflowReserved(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.a] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.g] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.i
    public boolean g() {
        ArrayList arrayListE;
        int size;
        int i;
        int iH;
        ?? r0;
        a aVar = this;
        e eVar = aVar.c;
        View view = null;
        ?? r3 = 0;
        if (eVar != null) {
            arrayListE = eVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i2 = aVar.r;
        int i3 = aVar.q;
        int iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) aVar.i;
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) arrayListE.get(i6);
            if (gVar.o()) {
                i4++;
            } else if (gVar.n()) {
                i5++;
            } else {
                z = true;
            }
            if (aVar.v && gVar.isActionViewExpanded()) {
                i2 = 0;
            }
        }
        if (aVar.n && (z || i5 + i4 > i2)) {
            i2--;
        }
        int i7 = i2 - i4;
        SparseBooleanArray sparseBooleanArray = aVar.x;
        sparseBooleanArray.clear();
        if (aVar.t) {
            int i8 = aVar.w;
            iH = i3 / i8;
            i = i8 + ((i3 % i8) / iH);
        } else {
            i = 0;
            iH = 0;
        }
        int i9 = 0;
        int i10 = 0;
        ?? r1 = aVar;
        while (i9 < size) {
            ?? r15 = (g) arrayListE.get(i9);
            if (r15.o()) {
                View viewN = r1.n(r15, view, viewGroup);
                if (r1.t) {
                    iH -= ActionMenuView.H(viewN, i, iH, iMakeMeasureSpec, r3);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                int groupId = r15.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                r15.u(true);
                r0 = r3;
            } else if (r15.n()) {
                int groupId2 = r15.getGroupId();
                boolean z2 = sparseBooleanArray.get(groupId2);
                boolean z3 = (i7 > 0 || z2) && i3 > 0 && (!r1.t || iH > 0);
                boolean z4 = z3;
                if (z3) {
                    View viewN2 = r1.n(r15, null, viewGroup);
                    if (r1.t) {
                        int iH2 = ActionMenuView.H(viewN2, i, iH, iMakeMeasureSpec, 0);
                        iH -= iH2;
                        if (iH2 == 0) {
                            z4 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z5 = z4;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z3 = z5 & (!r1.t ? i3 + i10 <= 0 : i3 < 0);
                }
                if (z3 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z2) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i11 = 0; i11 < i9; i11++) {
                        g gVar2 = (g) arrayListE.get(i11);
                        if (gVar2.getGroupId() == groupId2) {
                            if (gVar2.l()) {
                                i7++;
                            }
                            gVar2.u(false);
                        }
                    }
                }
                if (z3) {
                    i7--;
                }
                r15.u(z3);
                r0 = 0;
            } else {
                r0 = r3;
                r15.u(r0);
            }
            i9++;
            r3 = r0;
            size = size;
            view = null;
            r1 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.i
    public void i(Context context, e eVar) {
        super.i(context, eVar);
        Resources resources = context.getResources();
        n2 n2VarB = n2.b(context);
        if (!this.o) {
            this.n = n2VarB.f();
        }
        if (!this.u) {
            this.p = n2VarB.c();
        }
        if (!this.s) {
            this.r = n2VarB.d();
        }
        int measuredWidth = this.p;
        if (this.n) {
            if (this.k == null) {
                a$d a_d = new a$d(this, this.a);
                this.k = a_d;
                if (this.m) {
                    a_d.setImageDrawable(this.l);
                    this.l = null;
                    this.m = false;
                }
                int iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(0, 0);
                this.k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.k.getMeasuredWidth();
        } else {
            this.k = null;
        }
        this.q = measuredWidth;
        this.w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a
    public void j(g gVar, j$a j_a) {
        j_a.c(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) j_a;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.i);
        a$b a_b = this.B;
        if (a_b == null) {
            a_b = new a$b(this);
            this.B = a_b;
        }
        actionMenuItemView.setPopupCallback(a_b);
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.k) {
            return false;
        }
        return super.l(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.n(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup$LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.A(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public j o(ViewGroup viewGroup) {
        j jVar = this.i;
        j jVarO = super.o(viewGroup);
        if (jVar != jVarO) {
            ((ActionMenuView) jVarO).setPresenter(this);
        }
        return jVarO;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i, g gVar) {
        return gVar.l();
    }

    public boolean y() {
        return C() | B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof j$a) && ((j$a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }
}
