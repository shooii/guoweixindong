package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build$VERSION;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.TextUtils$TruncateAt;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.View$OnClickListener;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.e$a;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i$a;
import defpackage.a34;
import defpackage.bc;
import defpackage.bx2;
import defpackage.h94;
import defpackage.ic;
import defpackage.k04;
import defpackage.l2$a;
import defpackage.mc5;
import defpackage.mr2;
import defpackage.oc;
import defpackage.pp0;
import defpackage.t05;
import defpackage.ty1;
import defpackage.tz4;
import defpackage.u05;
import defpackage.ur4;
import defpackage.uw2;
import defpackage.va5;
import defpackage.vw2;
import defpackage.w05;
import defpackage.zb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Toolbar extends ViewGroup implements uw2 {
    public ColorStateList A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public final ArrayList E;
    public final int[] F;
    public final vw2 G;
    public ArrayList H;
    public final ActionMenuView$e I;
    public d J;
    public a K;
    public Toolbar$f L;
    public i$a M;
    public e$a N;
    public boolean O;
    public OnBackInvokedCallback P;
    public OnBackInvokedDispatcher Q;
    public boolean R;
    public final Runnable S;
    public ActionMenuView a;
    public TextView b;
    public TextView c;
    public ImageButton d;
    public ImageView e;
    public Drawable f;
    public CharSequence g;
    public ImageButton h;
    public View i;
    public Context j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public h94 t;
    public int u;
    public int v;
    public int w;
    public CharSequence x;
    public CharSequence y;
    public ColorStateList z;

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w = 8388627;
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new int[2];
        this.G = new vw2(new u05(this));
        this.H = new ArrayList();
        this.I = new Toolbar$a(this);
        this.S = new Toolbar$b(this);
        tz4 tz4VarU = tz4.u(getContext(), attributeSet, a34.I2, i, 0);
        va5.b0(this, context, a34.I2, attributeSet, tz4VarU.q(), i, 0);
        this.l = tz4VarU.m(a34.k3, 0);
        this.m = tz4VarU.m(a34.b3, 0);
        this.w = tz4VarU.k(a34.J2, this.w);
        this.n = tz4VarU.k(a34.K2, 48);
        int iD = tz4VarU.d(a34.e3, 0);
        iD = tz4VarU.r(a34.j3) ? tz4VarU.d(a34.j3, iD) : iD;
        this.s = iD;
        this.r = iD;
        this.q = iD;
        this.p = iD;
        int iD2 = tz4VarU.d(a34.h3, -1);
        if (iD2 >= 0) {
            this.p = iD2;
        }
        int iD3 = tz4VarU.d(a34.g3, -1);
        if (iD3 >= 0) {
            this.q = iD3;
        }
        int iD4 = tz4VarU.d(a34.i3, -1);
        if (iD4 >= 0) {
            this.r = iD4;
        }
        int iD5 = tz4VarU.d(a34.f3, -1);
        if (iD5 >= 0) {
            this.s = iD5;
        }
        this.o = tz4VarU.e(a34.V2, -1);
        int iD6 = tz4VarU.d(a34.R2, Integer.MIN_VALUE);
        int iD7 = tz4VarU.d(a34.N2, Integer.MIN_VALUE);
        int iE = tz4VarU.e(a34.P2, 0);
        int iE2 = tz4VarU.e(a34.Q2, 0);
        i();
        this.t.e(iE, iE2);
        if (iD6 != Integer.MIN_VALUE || iD7 != Integer.MIN_VALUE) {
            this.t.g(iD6, iD7);
        }
        this.u = tz4VarU.d(a34.S2, Integer.MIN_VALUE);
        this.v = tz4VarU.d(a34.O2, Integer.MIN_VALUE);
        this.f = tz4VarU.f(a34.M2);
        this.g = tz4VarU.o(a34.L2);
        CharSequence charSequenceO = tz4VarU.o(a34.d3);
        if (!TextUtils.isEmpty(charSequenceO)) {
            setTitle(charSequenceO);
        }
        CharSequence charSequenceO2 = tz4VarU.o(a34.a3);
        if (!TextUtils.isEmpty(charSequenceO2)) {
            setSubtitle(charSequenceO2);
        }
        this.j = getContext();
        setPopupTheme(tz4VarU.m(a34.Z2, 0));
        Drawable drawableF = tz4VarU.f(a34.Y2);
        if (drawableF != null) {
            setNavigationIcon(drawableF);
        }
        CharSequence charSequenceO3 = tz4VarU.o(a34.X2);
        if (!TextUtils.isEmpty(charSequenceO3)) {
            setNavigationContentDescription(charSequenceO3);
        }
        Drawable drawableF2 = tz4VarU.f(a34.T2);
        if (drawableF2 != null) {
            setLogo(drawableF2);
        }
        CharSequence charSequenceO4 = tz4VarU.o(a34.U2);
        if (!TextUtils.isEmpty(charSequenceO4)) {
            setLogoDescription(charSequenceO4);
        }
        if (tz4VarU.r(a34.l3)) {
            setTitleTextColor(tz4VarU.c(a34.l3));
        }
        if (tz4VarU.r(a34.c3)) {
            setSubtitleTextColor(tz4VarU.c(a34.c3));
        }
        if (tz4VarU.r(a34.W2)) {
            z(tz4VarU.m(a34.W2, 0));
        }
        tz4VarU.v();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new ur4(getContext());
    }

    public void A() {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        I();
    }

    public final boolean B(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    public boolean C() {
        ActionMenuView actionMenuView = this.a;
        return actionMenuView != null && actionMenuView.E();
    }

    public boolean D() {
        ActionMenuView actionMenuView = this.a;
        return actionMenuView != null && actionMenuView.F();
    }

    public final int E(View view, int i, int[] iArr, int i2) {
        Toolbar$g toolbar$g = (Toolbar$g) view.getLayoutParams();
        int i3 = ((ViewGroup$MarginLayoutParams) toolbar$g).leftMargin - iArr[0];
        int iMax = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int iR = r(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iR, iMax + measuredWidth, view.getMeasuredHeight() + iR);
        return iMax + measuredWidth + ((ViewGroup$MarginLayoutParams) toolbar$g).rightMargin;
    }

    public final int F(View view, int i, int[] iArr, int i2) {
        Toolbar$g toolbar$g = (Toolbar$g) view.getLayoutParams();
        int i3 = ((ViewGroup$MarginLayoutParams) toolbar$g).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iR = r(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iR, iMax, view.getMeasuredHeight() + iR);
        return iMax - (measuredWidth + ((ViewGroup$MarginLayoutParams) toolbar$g).leftMargin);
    }

    public final int G(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) view.getLayoutParams();
        int i5 = viewGroup$MarginLayoutParams.leftMargin - iArr[0];
        int i6 = viewGroup$MarginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + iMax + i2, viewGroup$MarginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + viewGroup$MarginLayoutParams.topMargin + viewGroup$MarginLayoutParams.bottomMargin + i4, viewGroup$MarginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void H(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + viewGroup$MarginLayoutParams.leftMargin + viewGroup$MarginLayoutParams.rightMargin + i2, viewGroup$MarginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + viewGroup$MarginLayoutParams.topMargin + viewGroup$MarginLayoutParams.bottomMargin + i4, viewGroup$MarginLayoutParams.height);
        int mode = View$MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View$MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View$MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final void I() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.G.b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.H = currentMenuItems2;
    }

    public final void J() {
        removeCallbacks(this.S);
        post(this.S);
    }

    public void K() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((Toolbar$g) childAt.getLayoutParams()).b != 2 && childAt != this.a) {
                removeViewAt(childCount);
                this.E.add(childAt);
            }
        }
    }

    public void L(int i, int i2) {
        i();
        this.t.g(i, i2);
    }

    public void M(e eVar, a aVar) {
        if (eVar == null && this.a == null) {
            return;
        }
        l();
        e eVarJ = this.a.J();
        if (eVarJ == eVar) {
            return;
        }
        if (eVarJ != null) {
            eVarJ.O(this.K);
            eVarJ.O(this.L);
        }
        if (this.L == null) {
            this.L = new Toolbar$f(this);
        }
        aVar.G(true);
        Context context = this.j;
        if (eVar != null) {
            eVar.c(aVar, context);
            eVar.c(this.L, this.j);
        } else {
            aVar.i(context, null);
            this.L.i(this.j, null);
            aVar.f(true);
            this.L.f(true);
        }
        this.a.setPopupTheme(this.k);
        this.a.setPresenter(aVar);
        this.K = aVar;
        S();
    }

    public void N(Context context, int i) {
        this.m = i;
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void O(Context context, int i) {
        this.l = i;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public final boolean P() {
        if (!this.O) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (Q(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean Q(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public boolean R() {
        ActionMenuView actionMenuView = this.a;
        return actionMenuView != null && actionMenuView.L();
    }

    public void S() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build$VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = Toolbar$e.a(this);
            boolean z = x() && onBackInvokedDispatcherA != null && va5.N(this) && this.R;
            if (!z || this.Q != null) {
                if (z || (onBackInvokedDispatcher = this.Q) == null) {
                    return;
                }
                Toolbar$e.d(onBackInvokedDispatcher, this.P);
                this.Q = null;
                return;
            }
            OnBackInvokedCallback onBackInvokedCallbackB = this.P;
            if (onBackInvokedCallbackB == null) {
                onBackInvokedCallbackB = Toolbar$e.b(new t05(this));
                this.P = onBackInvokedCallbackB;
            }
            Toolbar$e.c(onBackInvokedDispatcherA, onBackInvokedCallbackB);
            this.Q = onBackInvokedDispatcherA;
        }
    }

    public void a() {
        int size = this.E.size();
        while (true) {
            size--;
            ArrayList arrayList = this.E;
            if (size < 0) {
                arrayList.clear();
                return;
            }
            addView((View) arrayList.get(size));
        }
    }

    @Override // defpackage.uw2
    public void b(bx2 bx2Var) {
        this.G.a(bx2Var);
    }

    public final void c(List list, int i) {
        boolean z = va5.x(this) == 1;
        int childCount = getChildCount();
        int iA = ty1.a(i, va5.x(this));
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                Toolbar$g toolbar$g = (Toolbar$g) childAt.getLayoutParams();
                if (toolbar$g.b == 0 && Q(childAt) && q(toolbar$g.a) == iA) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            Toolbar$g toolbar$g2 = (Toolbar$g) childAt2.getLayoutParams();
            if (toolbar$g2.b == 0 && Q(childAt2) && q(toolbar$g2.a) == iA) {
                list.add(childAt2);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return super.checkLayoutParams(viewGroup$LayoutParams) && (viewGroup$LayoutParams instanceof Toolbar$g);
    }

    public final void d(View view, boolean z) {
        Toolbar$g toolbar$gP;
        ViewGroup$LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            toolbar$gP = n();
        } else {
            toolbar$gP = !checkLayoutParams(layoutParams) ? p(layoutParams) : (Toolbar$g) layoutParams;
        }
        toolbar$gP.b = 1;
        if (!z || this.i == null) {
            addView(view, toolbar$gP);
        } else {
            view.setLayoutParams(toolbar$gP);
            this.E.add(view);
        }
    }

    public boolean e() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.a) != null && actionMenuView.G();
    }

    public void f() {
        Toolbar$f toolbar$f = this.L;
        g gVar = toolbar$f == null ? null : toolbar$f.b;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void g() {
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView != null) {
            actionMenuView.x();
        }
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateDefaultLayoutParams() {
        return n();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return o(attributeSet);
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        h94 h94Var = this.t;
        if (h94Var != null) {
            return h94Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.v;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        h94 h94Var = this.t;
        if (h94Var != null) {
            return h94Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        h94 h94Var = this.t;
        if (h94Var != null) {
            return h94Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        h94 h94Var = this.t;
        if (h94Var != null) {
            return h94Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.u;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        e eVarJ;
        ActionMenuView actionMenuView = this.a;
        return (actionMenuView == null || (eVarJ = actionMenuView.J()) == null || !eVarJ.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return va5.x(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return va5.x(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        k();
        return this.a.getMenu();
    }

    public View getNavButtonView() {
        return this.d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public a getOuterActionMenuPresenter() {
        return this.K;
    }

    public Drawable getOverflowIcon() {
        k();
        return this.a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.j;
    }

    public int getPopupTheme() {
        return this.k;
    }

    public CharSequence getSubtitle() {
        return this.y;
    }

    public final TextView getSubtitleTextView() {
        return this.c;
    }

    public CharSequence getTitle() {
        return this.x;
    }

    public int getTitleMarginBottom() {
        return this.s;
    }

    public int getTitleMarginEnd() {
        return this.q;
    }

    public int getTitleMarginStart() {
        return this.p;
    }

    public int getTitleMarginTop() {
        return this.r;
    }

    public final TextView getTitleTextView() {
        return this.b;
    }

    public pp0 getWrapper() {
        d dVar = this.J;
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d(this, true);
        this.J = dVar2;
        return dVar2;
    }

    public void h() {
        if (this.h == null) {
            zb zbVar = new zb(getContext(), null, k04.J);
            this.h = zbVar;
            zbVar.setImageDrawable(this.f);
            this.h.setContentDescription(this.g);
            Toolbar$g toolbar$gN = n();
            toolbar$gN.a = (this.n & 112) | 8388611;
            toolbar$gN.b = 2;
            this.h.setLayoutParams(toolbar$gN);
            this.h.setOnClickListener(new Toolbar$d(this));
        }
    }

    public final void i() {
        if (this.t == null) {
            this.t = new h94();
        }
    }

    public final void j() {
        if (this.e == null) {
            this.e = new bc(getContext());
        }
    }

    public final void k() {
        l();
        if (this.a.J() == null) {
            e eVar = (e) this.a.getMenu();
            if (this.L == null) {
                this.L = new Toolbar$f(this);
            }
            this.a.setExpandedActionViewsExclusive(true);
            eVar.c(this.L, this.j);
            S();
        }
    }

    public final void l() {
        if (this.a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.a = actionMenuView;
            actionMenuView.setPopupTheme(this.k);
            this.a.setOnMenuItemClickListener(this.I);
            this.a.K(this.M, new Toolbar$c(this));
            Toolbar$g toolbar$gN = n();
            toolbar$gN.a = (this.n & 112) | 8388613;
            this.a.setLayoutParams(toolbar$gN);
            d(this.a, false);
        }
    }

    public final void m() {
        if (this.d == null) {
            this.d = new zb(getContext(), null, k04.J);
            Toolbar$g toolbar$gN = n();
            toolbar$gN.a = (this.n & 112) | 8388611;
            this.d.setLayoutParams(toolbar$gN);
        }
    }

    public Toolbar$g n() {
        return new Toolbar$g(-2, -2);
    }

    public Toolbar$g o(AttributeSet attributeSet) {
        return new Toolbar$g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        S();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.S);
        S();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0251  */
    /* JADX WARN: Code duplicated, block: B:104:0x0254  */
    /* JADX WARN: Code duplicated, block: B:105:0x0276  */
    /* JADX WARN: Code duplicated, block: B:107:0x0279  */
    /* JADX WARN: Code duplicated, block: B:111:0x028f A[LOOP:0: B:109:0x028b->B:111:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x02ab A[LOOP:1: B:113:0x02a7->B:115:0x02ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x02cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e0 A[LOOP:2: B:123:0x02dc->B:125:0x02e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x029c A[EDGE_INSN: B:128:0x029c->B:112:0x029c BREAK  A[LOOP:0: B:109:0x028b->B:111:0x028f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x02b8 A[EDGE_INSN: B:129:0x02b8->B:116:0x02b8 BREAK  A[LOOP:1: B:113:0x02a7->B:115:0x02ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x0113  */
    /* JADX WARN: Code duplicated, block: B:53:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x011f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0122  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0143 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0160  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x018e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0198  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:91:0x0208  */
    /* JADX WARN: Code duplicated, block: B:93:0x020b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0214 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0216  */
    /* JADX WARN: Code duplicated, block: B:98:0x021a  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iE;
        int iF;
        int iMax;
        int iMin;
        boolean zQ;
        boolean zQ2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        Toolbar$g toolbar$g;
        Toolbar$g toolbar$g2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iMax2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int size;
        int iE2;
        int i20;
        ArrayList arrayList;
        int size2;
        int i21;
        ArrayList arrayList2;
        int i22;
        int i23;
        int size3;
        ArrayList arrayList3;
        View view;
        View view2;
        View view3;
        View view4;
        boolean z3 = va5.x(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i24 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iY = va5.y(this);
        int iMin2 = iY >= 0 ? Math.min(iY, i4 - i2) : 0;
        if (Q(this.d)) {
            View view5 = this.d;
            if (z3) {
                iF = F(view5, i24, iArr, iMin2);
                iE = paddingLeft;
            } else {
                iE = E(view5, paddingLeft, iArr, iMin2);
            }
            if (Q(this.h)) {
                view4 = this.h;
                if (z3) {
                    iF = F(view4, iF, iArr, iMin2);
                } else {
                    iE = E(view4, iE, iArr, iMin2);
                }
            }
            if (Q(this.a)) {
                view3 = this.a;
                if (z3) {
                    iE = E(view3, iE, iArr, iMin2);
                } else {
                    iF = F(view3, iF, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iE);
            iArr[1] = Math.max(0, currentContentInsetRight - (i24 - iF));
            iMax = Math.max(iE, currentContentInsetLeft);
            iMin = Math.min(iF, i24 - currentContentInsetRight);
            if (Q(this.i)) {
                view2 = this.i;
                if (z3) {
                    iMin = F(view2, iMin, iArr, iMin2);
                } else {
                    iMax = E(view2, iMax, iArr, iMin2);
                }
            }
            if (Q(this.e)) {
                view = this.e;
                if (z3) {
                    iMin = F(view, iMin, iArr, iMin2);
                } else {
                    iMax = E(view, iMax, iArr, iMin2);
                }
            }
            zQ = Q(this.b);
            zQ2 = Q(this.c);
            if (zQ) {
                Toolbar$g toolbar$g3 = (Toolbar$g) this.b.getLayoutParams();
                measuredHeight = ((ViewGroup$MarginLayoutParams) toolbar$g3).bottomMargin + ((ViewGroup$MarginLayoutParams) toolbar$g3).topMargin + this.b.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zQ2) {
                Toolbar$g toolbar$g4 = (Toolbar$g) this.c.getLayoutParams();
                measuredHeight += ((ViewGroup$MarginLayoutParams) toolbar$g4).topMargin + this.c.getMeasuredHeight() + ((ViewGroup$MarginLayoutParams) toolbar$g4).bottomMargin;
            }
            if (!zQ || zQ2) {
                if (zQ) {
                    textView = this.b;
                } else {
                    textView = this.c;
                }
                if (zQ2) {
                    textView2 = this.c;
                } else {
                    textView2 = this.b;
                }
                toolbar$g = (Toolbar$g) textView.getLayoutParams();
                toolbar$g2 = (Toolbar$g) textView2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zQ && this.b.getMeasuredWidth() > 0) || (zQ2 && this.c.getMeasuredWidth() > 0);
                i6 = this.w & 112;
                i7 = iMax;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup$MarginLayoutParams) toolbar$g).topMargin + this.r;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i15 = ((ViewGroup$MarginLayoutParams) toolbar$g).topMargin;
                    i16 = this.r;
                    if (iMax2 < i15 + i16) {
                        iMax2 = i15 + i16;
                    } else {
                        i17 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                        i18 = ((ViewGroup$MarginLayoutParams) toolbar$g).bottomMargin;
                        i19 = this.s;
                        if (i17 < i18 + i19) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup$MarginLayoutParams) toolbar$g2).bottomMargin + i19) - i17));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup$MarginLayoutParams) toolbar$g2).bottomMargin) - this.s) - i5;
                }
                if (z3) {
                    if (z2) {
                        i12 = this.p;
                    } else {
                        i12 = 0;
                    }
                    int i25 = i12 - iArr[1];
                    iMin -= Math.max(0, i25);
                    iArr[1] = Math.max(0, -i25);
                    if (zQ) {
                        Toolbar$g toolbar$g5 = (Toolbar$g) this.b.getLayoutParams();
                        int measuredWidth = iMin - this.b.getMeasuredWidth();
                        int measuredHeight2 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i13 = measuredWidth - this.q;
                        paddingTop = measuredHeight2 + ((ViewGroup$MarginLayoutParams) toolbar$g5).bottomMargin;
                    } else {
                        i13 = iMin;
                    }
                    if (zQ2) {
                        int i26 = paddingTop + ((ViewGroup$MarginLayoutParams) ((Toolbar$g) this.c.getLayoutParams())).topMargin;
                        this.c.layout(iMin - this.c.getMeasuredWidth(), i26, iMin, this.c.getMeasuredHeight() + i26);
                        i14 = iMin - this.q;
                    } else {
                        i14 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i13, i14);
                    }
                    iMax = i7;
                    i9 = 0;
                } else {
                    if (z2) {
                        i8 = this.p;
                    } else {
                        i8 = 0;
                    }
                    i9 = 0;
                    int i27 = i8 - iArr[0];
                    iMax = i7 + Math.max(0, i27);
                    iArr[0] = Math.max(0, -i27);
                    if (zQ) {
                        Toolbar$g toolbar$g6 = (Toolbar$g) this.b.getLayoutParams();
                        int measuredWidth2 = this.b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i10 = measuredWidth2 + this.q;
                        paddingTop = measuredHeight3 + ((ViewGroup$MarginLayoutParams) toolbar$g6).bottomMargin;
                    } else {
                        i10 = iMax;
                    }
                    if (zQ2) {
                        int i28 = paddingTop + ((ViewGroup$MarginLayoutParams) ((Toolbar$g) this.c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.c.getMeasuredWidth() + iMax;
                        this.c.layout(iMax, i28, measuredWidth3, this.c.getMeasuredHeight() + i28);
                        i11 = measuredWidth3 + this.q;
                    } else {
                        i11 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i10, i11);
                    }
                }
            } else {
                i9 = 0;
            }
            c(this.D, 3);
            size = this.D.size();
            iE2 = iMax;
            i20 = i9;
            while (true) {
                arrayList = this.D;
                if (i20 < size) {
                    break;
                }
                iE2 = E((View) arrayList.get(i20), iE2, iArr, iMin2);
                i20++;
            }
            c(arrayList, 5);
            size2 = this.D.size();
            i21 = i9;
            while (true) {
                arrayList2 = this.D;
                if (i21 < size2) {
                    break;
                }
                iMin = F((View) arrayList2.get(i21), iMin, iArr, iMin2);
                i21++;
            }
            c(arrayList2, 1);
            int iV = v(this.D, iArr);
            i22 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iV / 2);
            i23 = iV + i22;
            if (i22 >= iE2) {
                if (i23 > iMin) {
                    iE2 = i22 - (i23 - iMin);
                } else {
                    iE2 = i22;
                }
            }
            size3 = this.D.size();
            while (true) {
                arrayList3 = this.D;
                if (i9 < size3) {
                    arrayList3.clear();
                    return;
                } else {
                    iE2 = E((View) arrayList3.get(i9), iE2, iArr, iMin2);
                    i9++;
                }
            }
        } else {
            iE = paddingLeft;
        }
        iF = i24;
        if (Q(this.h)) {
            view4 = this.h;
            if (z3) {
                iF = F(view4, iF, iArr, iMin2);
            } else {
                iE = E(view4, iE, iArr, iMin2);
            }
        }
        if (Q(this.a)) {
            view3 = this.a;
            if (z3) {
                iE = E(view3, iE, iArr, iMin2);
            } else {
                iF = F(view3, iF, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iE);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i24 - iF));
        iMax = Math.max(iE, currentContentInsetLeft2);
        iMin = Math.min(iF, i24 - currentContentInsetRight2);
        if (Q(this.i)) {
            view2 = this.i;
            if (z3) {
                iMin = F(view2, iMin, iArr, iMin2);
            } else {
                iMax = E(view2, iMax, iArr, iMin2);
            }
        }
        if (Q(this.e)) {
            view = this.e;
            if (z3) {
                iMin = F(view, iMin, iArr, iMin2);
            } else {
                iMax = E(view, iMax, iArr, iMin2);
            }
        }
        zQ = Q(this.b);
        zQ2 = Q(this.c);
        if (zQ) {
            Toolbar$g toolbar$g7 = (Toolbar$g) this.b.getLayoutParams();
            measuredHeight = ((ViewGroup$MarginLayoutParams) toolbar$g7).bottomMargin + ((ViewGroup$MarginLayoutParams) toolbar$g7).topMargin + this.b.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zQ2) {
            Toolbar$g toolbar$g8 = (Toolbar$g) this.c.getLayoutParams();
            measuredHeight += ((ViewGroup$MarginLayoutParams) toolbar$g8).topMargin + this.c.getMeasuredHeight() + ((ViewGroup$MarginLayoutParams) toolbar$g8).bottomMargin;
        }
        if (zQ) {
            if (zQ) {
                textView = this.b;
            } else {
                textView = this.c;
            }
            if (zQ2) {
                textView2 = this.c;
            } else {
                textView2 = this.b;
            }
            toolbar$g = (Toolbar$g) textView.getLayoutParams();
            toolbar$g2 = (Toolbar$g) textView2.getLayoutParams();
            i5 = measuredHeight;
            if (zQ) {
            }
            i6 = this.w & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup$MarginLayoutParams) toolbar$g).topMargin + this.r;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i15 = ((ViewGroup$MarginLayoutParams) toolbar$g).topMargin;
                i16 = this.r;
                if (iMax2 < i15 + i16) {
                    iMax2 = i15 + i16;
                } else {
                    i17 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i18 = ((ViewGroup$MarginLayoutParams) toolbar$g).bottomMargin;
                    i19 = this.s;
                    if (i17 < i18 + i19) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup$MarginLayoutParams) toolbar$g2).bottomMargin + i19) - i17));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup$MarginLayoutParams) toolbar$g2).bottomMargin) - this.s) - i5;
            }
            if (z3) {
                if (z2) {
                    i12 = this.p;
                } else {
                    i12 = 0;
                }
                int i29 = i12 - iArr[1];
                iMin -= Math.max(0, i29);
                iArr[1] = Math.max(0, -i29);
                if (zQ) {
                    Toolbar$g toolbar$g9 = (Toolbar$g) this.b.getLayoutParams();
                    int measuredWidth4 = iMin - this.b.getMeasuredWidth();
                    int measuredHeight4 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i13 = measuredWidth4 - this.q;
                    paddingTop = measuredHeight4 + ((ViewGroup$MarginLayoutParams) toolbar$g9).bottomMargin;
                } else {
                    i13 = iMin;
                }
                if (zQ2) {
                    int i210 = paddingTop + ((ViewGroup$MarginLayoutParams) ((Toolbar$g) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMin - this.c.getMeasuredWidth(), i210, iMin, this.c.getMeasuredHeight() + i210);
                    i14 = iMin - this.q;
                } else {
                    i14 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i13, i14);
                }
                iMax = i7;
                i9 = 0;
            } else {
                if (z2) {
                    i8 = this.p;
                } else {
                    i8 = 0;
                }
                i9 = 0;
                int i211 = i8 - iArr[0];
                iMax = i7 + Math.max(0, i211);
                iArr[0] = Math.max(0, -i211);
                if (zQ) {
                    Toolbar$g toolbar$g10 = (Toolbar$g) this.b.getLayoutParams();
                    int measuredWidth5 = this.b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i10 = measuredWidth5 + this.q;
                    paddingTop = measuredHeight5 + ((ViewGroup$MarginLayoutParams) toolbar$g10).bottomMargin;
                } else {
                    i10 = iMax;
                }
                if (zQ2) {
                    int i212 = paddingTop + ((ViewGroup$MarginLayoutParams) ((Toolbar$g) this.c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.c.getMeasuredWidth() + iMax;
                    this.c.layout(iMax, i212, measuredWidth6, this.c.getMeasuredHeight() + i212);
                    i11 = measuredWidth6 + this.q;
                } else {
                    i11 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i10, i11);
                }
            }
        } else {
            if (zQ) {
                textView = this.b;
            } else {
                textView = this.c;
            }
            if (zQ2) {
                textView2 = this.c;
            } else {
                textView2 = this.b;
            }
            toolbar$g = (Toolbar$g) textView.getLayoutParams();
            toolbar$g2 = (Toolbar$g) textView2.getLayoutParams();
            i5 = measuredHeight;
            if (zQ) {
            }
            i6 = this.w & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup$MarginLayoutParams) toolbar$g).topMargin + this.r;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i15 = ((ViewGroup$MarginLayoutParams) toolbar$g).topMargin;
                i16 = this.r;
                if (iMax2 < i15 + i16) {
                    iMax2 = i15 + i16;
                } else {
                    i17 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i18 = ((ViewGroup$MarginLayoutParams) toolbar$g).bottomMargin;
                    i19 = this.s;
                    if (i17 < i18 + i19) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup$MarginLayoutParams) toolbar$g2).bottomMargin + i19) - i17));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup$MarginLayoutParams) toolbar$g2).bottomMargin) - this.s) - i5;
            }
            if (z3) {
                if (z2) {
                    i12 = this.p;
                } else {
                    i12 = 0;
                }
                int i213 = i12 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zQ) {
                    Toolbar$g toolbar$g11 = (Toolbar$g) this.b.getLayoutParams();
                    int measuredWidth7 = iMin - this.b.getMeasuredWidth();
                    int measuredHeight6 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i13 = measuredWidth7 - this.q;
                    paddingTop = measuredHeight6 + ((ViewGroup$MarginLayoutParams) toolbar$g11).bottomMargin;
                } else {
                    i13 = iMin;
                }
                if (zQ2) {
                    int i214 = paddingTop + ((ViewGroup$MarginLayoutParams) ((Toolbar$g) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMin - this.c.getMeasuredWidth(), i214, iMin, this.c.getMeasuredHeight() + i214);
                    i14 = iMin - this.q;
                } else {
                    i14 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i13, i14);
                }
                iMax = i7;
                i9 = 0;
            } else {
                if (z2) {
                    i8 = this.p;
                } else {
                    i8 = 0;
                }
                i9 = 0;
                int i215 = i8 - iArr[0];
                iMax = i7 + Math.max(0, i215);
                iArr[0] = Math.max(0, -i215);
                if (zQ) {
                    Toolbar$g toolbar$g12 = (Toolbar$g) this.b.getLayoutParams();
                    int measuredWidth8 = this.b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i10 = measuredWidth8 + this.q;
                    paddingTop = measuredHeight7 + ((ViewGroup$MarginLayoutParams) toolbar$g12).bottomMargin;
                } else {
                    i10 = iMax;
                }
                if (zQ2) {
                    int i216 = paddingTop + ((ViewGroup$MarginLayoutParams) ((Toolbar$g) this.c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.c.getMeasuredWidth() + iMax;
                    this.c.layout(iMax, i216, measuredWidth9, this.c.getMeasuredHeight() + i216);
                    i11 = measuredWidth9 + this.q;
                } else {
                    i11 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i10, i11);
                }
            }
        }
        c(this.D, 3);
        size = this.D.size();
        iE2 = iMax;
        i20 = i9;
        while (true) {
            arrayList = this.D;
            if (i20 < size) {
                break;
                break;
            } else {
                iE2 = E((View) arrayList.get(i20), iE2, iArr, iMin2);
                i20++;
            }
        }
        c(arrayList, 5);
        size2 = this.D.size();
        i21 = i9;
        while (true) {
            arrayList2 = this.D;
            if (i21 < size2) {
                break;
                break;
            } else {
                iMin = F((View) arrayList2.get(i21), iMin, iArr, iMin2);
                i21++;
            }
        }
        c(arrayList2, 1);
        int iV2 = v(this.D, iArr);
        i22 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iV2 / 2);
        i23 = iV2 + i22;
        if (i22 >= iE2) {
            if (i23 > iMin) {
                iE2 = i22 - (i23 - iMin);
            } else {
                iE2 = i22;
            }
        }
        size3 = this.D.size();
        while (true) {
            arrayList3 = this.D;
            if (i9 < size3) {
                arrayList3.clear();
                return;
            } else {
                iE2 = E((View) arrayList3.get(i9), iE2, iArr, iMin2);
                i9++;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.F;
        boolean zB = mc5.b(this);
        int i3 = !zB ? 1 : 0;
        if (Q(this.d)) {
            H(this.d, i, 0, i2, 0, this.o);
            measuredWidth = this.d.getMeasuredWidth() + t(this.d);
            iMax = Math.max(0, this.d.getMeasuredHeight() + u(this.d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (Q(this.h)) {
            H(this.h, i, 0, i2, 0, this.o);
            measuredWidth = this.h.getMeasuredWidth() + t(this.h);
            iMax = Math.max(iMax, this.h.getMeasuredHeight() + u(this.h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (Q(this.a)) {
            H(this.a, i, iMax3, i2, 0, this.o);
            measuredWidth2 = this.a.getMeasuredWidth() + t(this.a);
            iMax = Math.max(iMax, this.a.getMeasuredHeight() + u(this.a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i3] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (Q(this.i)) {
            iArr = iArr2;
            iMax4 += G(this.i, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.i.getMeasuredHeight() + u(this.i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (Q(this.e)) {
            iMax4 += G(this.e, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.e.getMeasuredHeight() + u(this.e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((Toolbar$g) childAt.getLayoutParams()).b == 0 && Q(childAt)) {
                iMax4 += G(childAt, i, iMax4, i2, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + u(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i5 = iMax4;
        int i6 = this.r + this.s;
        int i7 = this.p + this.q;
        if (Q(this.b)) {
            G(this.b, i, i5 + i7, i2, i6, iArr);
            int measuredWidth3 = this.b.getMeasuredWidth() + t(this.b);
            int measuredHeight2 = this.b.getMeasuredHeight() + u(this.b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (Q(this.c)) {
            iMax2 = Math.max(iMax2, G(this.c, i, i5 + i7, i2, i6 + measuredHeight, iArr));
            measuredHeight += this.c.getMeasuredHeight() + u(this.c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i5 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2), P() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof Toolbar$i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Toolbar$i toolbar$i = (Toolbar$i) parcelable;
        super.onRestoreInstanceState(toolbar$i.a());
        ActionMenuView actionMenuView = this.a;
        e eVarJ = actionMenuView != null ? actionMenuView.J() : null;
        int i = toolbar$i.c;
        if (i != 0 && this.L != null && eVarJ != null && (menuItemFindItem = eVarJ.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (toolbar$i.d) {
            J();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        i();
        this.t.f(i == 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        g gVar;
        Toolbar$i toolbar$i = new Toolbar$i(super.onSaveInstanceState());
        Toolbar$f toolbar$f = this.L;
        if (toolbar$f != null && (gVar = toolbar$f.b) != null) {
            toolbar$i.c = gVar.getItemId();
        }
        toolbar$i.d = D();
        return toolbar$i;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.B = false;
        }
        return true;
    }

    public Toolbar$g p(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        if (viewGroup$LayoutParams instanceof Toolbar$g) {
            return new Toolbar$g((Toolbar$g) viewGroup$LayoutParams);
        }
        if (viewGroup$LayoutParams instanceof l2$a) {
            return new Toolbar$g((l2$a) viewGroup$LayoutParams);
        }
        return viewGroup$LayoutParams instanceof ViewGroup$MarginLayoutParams ? new Toolbar$g((ViewGroup$MarginLayoutParams) viewGroup$LayoutParams) : new Toolbar$g(viewGroup$LayoutParams);
    }

    public final int q(int i) {
        int iX = va5.x(this);
        int iA = ty1.a(i, iX) & 7;
        if (iA == 1 || iA == 3 || iA == 5) {
            return iA;
        }
        return iX == 1 ? 5 : 3;
    }

    public final int r(View view, int i) {
        Toolbar$g toolbar$g = (Toolbar$g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int iS = s(toolbar$g.a);
        if (iS == 48) {
            return getPaddingTop() - i2;
        }
        if (iS == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup$MarginLayoutParams) toolbar$g).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i3 = ((ViewGroup$MarginLayoutParams) toolbar$g).topMargin;
        if (iMax < i3) {
            iMax = i3;
        } else {
            int i4 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i5 = ((ViewGroup$MarginLayoutParams) toolbar$g).bottomMargin;
            if (i4 < i5) {
                iMax = Math.max(0, iMax - (i5 - i4));
            }
        }
        return paddingTop + iMax;
    }

    public final int s(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.w & 112;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.R != z) {
            this.R = z;
            S();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            h();
        }
        ImageButton imageButton = this.h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            h();
            this.h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.O = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.v) {
            this.v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.u) {
            this.u = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            j();
            if (!B(this.e)) {
                d(this.e, true);
            }
        } else {
            ImageView imageView = this.e;
            if (imageView != null && B(imageView)) {
                removeView(this.e);
                this.E.remove(this.e);
            }
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            j();
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m();
        }
        ImageButton imageButton = this.d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            w05.a(this.d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m();
            if (!B(this.d)) {
                d(this.d, true);
            }
        } else {
            ImageButton imageButton = this.d;
            if (imageButton != null && B(imageButton)) {
                removeView(this.d);
                this.E.remove(this.d);
            }
        }
        ImageButton imageButton2 = this.d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View$OnClickListener view$OnClickListener) {
        m();
        this.d.setOnClickListener(view$OnClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        k();
        this.a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.k != i) {
            this.k = i;
            if (i == 0) {
                this.j = getContext();
            } else {
                this.j = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.c;
        if (!zIsEmpty) {
            if (textView == null) {
                Context context = getContext();
                oc ocVar = new oc(context);
                this.c = ocVar;
                ocVar.setSingleLine();
                this.c.setEllipsize(TextUtils$TruncateAt.END);
                int i = this.m;
                if (i != 0) {
                    this.c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!B(this.c)) {
                d(this.c, true);
            }
        } else if (textView != null && B(textView)) {
            removeView(this.c);
            this.E.remove(this.c);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.b;
        if (!zIsEmpty) {
            if (textView == null) {
                Context context = getContext();
                oc ocVar = new oc(context);
                this.b = ocVar;
                ocVar.setSingleLine();
                this.b.setEllipsize(TextUtils$TruncateAt.END);
                int i = this.l;
                if (i != 0) {
                    this.b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.z;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
            }
            if (!B(this.b)) {
                d(this.b, true);
            }
        } else if (textView != null && B(textView)) {
            removeView(this.b);
            this.E.remove(this.b);
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.x = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.s = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.q = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.p = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.r = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.z = colorStateList;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public final int t(View view) {
        ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) view.getLayoutParams();
        return mr2.b(viewGroup$MarginLayoutParams) + mr2.a(viewGroup$MarginLayoutParams);
    }

    public final int u(View view) {
        ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) view.getLayoutParams();
        return viewGroup$MarginLayoutParams.topMargin + viewGroup$MarginLayoutParams.bottomMargin;
    }

    public final int v(List list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = 0;
        int measuredWidth = 0;
        while (i3 < size) {
            View view = (View) list.get(i3);
            Toolbar$g toolbar$g = (Toolbar$g) view.getLayoutParams();
            int i4 = ((ViewGroup$MarginLayoutParams) toolbar$g).leftMargin - i;
            int i5 = ((ViewGroup$MarginLayoutParams) toolbar$g).rightMargin - i2;
            int iMax = Math.max(0, i4);
            int iMax2 = Math.max(0, i5);
            int iMax3 = Math.max(0, -i4);
            int iMax4 = Math.max(0, -i5);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i3++;
            i2 = iMax4;
            i = iMax3;
        }
        return measuredWidth;
    }

    @Override // defpackage.uw2
    public void w(bx2 bx2Var) {
        this.G.f(bx2Var);
    }

    public boolean x() {
        Toolbar$f toolbar$f = this.L;
        return (toolbar$f == null || toolbar$f.b == null) ? false : true;
    }

    public boolean y() {
        ActionMenuView actionMenuView = this.a;
        return actionMenuView != null && actionMenuView.D();
    }

    public void z(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return p(viewGroup$LayoutParams);
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(ic.b(getContext(), i));
    }

    public void setOnMenuItemClickListener(Toolbar$h toolbar$h) {
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setLogo(int i) {
        setLogo(ic.b(getContext(), i));
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(ic.b(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k04.K);
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}
