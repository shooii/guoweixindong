package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView$OnItemClickListener;
import android.widget.AdapterView$OnItemSelectedListener;
import android.widget.LinearLayout;
import android.widget.LinearLayout$LayoutParams;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.PopupWindow$OnDismissListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wl2 implements jh4 {
    public Runnable A;
    public final Handler B;
    public final Rect C;
    public Rect D;
    public boolean E;
    public PopupWindow F;
    public Context a;
    public ListAdapter b;
    public j41 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public View p;
    public int q;
    public DataSetObserver r;
    public View s;
    public Drawable t;
    public AdapterView$OnItemClickListener u;
    public AdapterView$OnItemSelectedListener v;
    public final wl2$i w;
    public final wl2$h x;
    public final wl2$g y;
    public final wl2$e z;

    public wl2(Context context, AttributeSet attributeSet, int i, int i2) {
        this.d = -2;
        this.e = -2;
        this.h = 1002;
        this.l = 0;
        this.m = false;
        this.n = false;
        this.o = Integer.MAX_VALUE;
        this.q = 0;
        this.w = new wl2$i(this);
        this.x = new wl2$h(this);
        this.y = new wl2$g(this);
        this.z = new wl2$e(this);
        this.C = new Rect();
        this.a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a34.g1, i, i2);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a34.h1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a34.i1, 0);
        this.g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        dc dcVar = new dc(context, attributeSet, i, i2);
        this.F = dcVar;
        dcVar.setInputMethodMode(1);
    }

    public boolean A() {
        return this.F.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.E;
    }

    public final void C() {
        View view = this.p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.p);
            }
        }
    }

    public void D(View view) {
        this.s = view;
    }

    public void E(int i) {
        this.F.setAnimationStyle(i);
    }

    public void F(int i) {
        Drawable background = this.F.getBackground();
        if (background == null) {
            R(i);
            return;
        }
        background.getPadding(this.C);
        Rect rect = this.C;
        this.e = rect.left + rect.right + i;
    }

    public void G(int i) {
        this.l = i;
    }

    public void H(Rect rect) {
        this.D = rect != null ? new Rect(rect) : null;
    }

    public void I(int i) {
        this.F.setInputMethodMode(i);
    }

    public void J(boolean z) {
        this.E = z;
        this.F.setFocusable(z);
    }

    public void K(PopupWindow$OnDismissListener popupWindow$OnDismissListener) {
        this.F.setOnDismissListener(popupWindow$OnDismissListener);
    }

    public void L(AdapterView$OnItemClickListener adapterView$OnItemClickListener) {
        this.u = adapterView$OnItemClickListener;
    }

    public void M(AdapterView$OnItemSelectedListener adapterView$OnItemSelectedListener) {
        this.v = adapterView$OnItemSelectedListener;
    }

    public void N(boolean z) {
        this.k = true;
        this.j = z;
    }

    public final void O(boolean z) {
        wl2$d.b(this.F, z);
    }

    public void P(int i) {
        this.q = i;
    }

    public void Q(int i) {
        j41 j41Var = this.c;
        if (!a() || j41Var == null) {
            return;
        }
        j41Var.setListSelectionHidden(false);
        j41Var.setSelection(i);
        if (j41Var.getChoiceMode() != 0) {
            j41Var.setItemChecked(i, true);
        }
    }

    public void R(int i) {
        this.e = i;
    }

    @Override // defpackage.jh4
    public boolean a() {
        return this.F.isShowing();
    }

    public int b() {
        return this.f;
    }

    public void d(int i) {
        this.f = i;
    }

    @Override // defpackage.jh4
    public void dismiss() {
        this.F.dismiss();
        C();
        this.F.setContentView(null);
        this.c = null;
        this.B.removeCallbacks(this.w);
    }

    public Drawable f() {
        return this.F.getBackground();
    }

    public void h(int i) {
        this.g = i;
        this.i = true;
    }

    public int k() {
        if (this.i) {
            return this.g;
        }
        return 0;
    }

    public void l(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.r;
        if (dataSetObserver == null) {
            this.r = new wl2$f(this);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.r);
        }
        j41 j41Var = this.c;
        if (j41Var != null) {
            j41Var.setAdapter(this.b);
        }
    }

    @Override // defpackage.jh4
    public void m() {
        int iQ = q();
        boolean zA = A();
        wv3.b(this.F, this.h);
        if (this.F.isShowing()) {
            if (va5.N(t())) {
                int width = this.e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = t().getWidth();
                }
                int i = this.d;
                if (i == -1) {
                    if (!zA) {
                        iQ = -1;
                    }
                    PopupWindow popupWindow = this.F;
                    if (zA) {
                        popupWindow.setWidth(this.e == -1 ? -1 : 0);
                        this.F.setHeight(0);
                    } else {
                        popupWindow.setWidth(this.e == -1 ? -1 : 0);
                        this.F.setHeight(-1);
                    }
                } else if (i != -2) {
                    iQ = i;
                }
                this.F.setOutsideTouchable((this.n || this.m) ? false : true);
                this.F.update(t(), this.f, this.g, width < 0 ? -1 : width, iQ < 0 ? -1 : iQ);
                return;
            }
            return;
        }
        int width2 = this.e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = t().getWidth();
        }
        int i2 = this.d;
        if (i2 == -1) {
            iQ = -1;
        } else if (i2 != -2) {
            iQ = i2;
        }
        this.F.setWidth(width2);
        this.F.setHeight(iQ);
        O(true);
        this.F.setOutsideTouchable((this.n || this.m) ? false : true);
        this.F.setTouchInterceptor(this.x);
        if (this.k) {
            wv3.a(this.F, this.j);
        }
        wl2$d.a(this.F, this.D);
        wv3.c(this.F, t(), this.f, this.g, this.l);
        this.c.setSelection(-1);
        if (!this.E || this.c.isInTouchMode()) {
            r();
        }
        if (this.E) {
            return;
        }
        this.B.post(this.z);
    }

    @Override // defpackage.jh4
    public ListView o() {
        return this.c;
    }

    public void p(Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    public final int q() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        View view;
        int i2;
        if (this.c == null) {
            Context context = this.a;
            this.A = new wl2$a(this);
            j41 j41VarS = s(context, !this.E);
            this.c = j41VarS;
            Drawable drawable = this.t;
            if (drawable != null) {
                j41VarS.setSelector(drawable);
            }
            this.c.setAdapter(this.b);
            this.c.setOnItemClickListener(this.u);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new wl2$b(this));
            this.c.setOnScrollListener(this.y);
            AdapterView$OnItemSelectedListener adapterView$OnItemSelectedListener = this.v;
            if (adapterView$OnItemSelectedListener != null) {
                this.c.setOnItemSelectedListener(adapterView$OnItemSelectedListener);
            }
            j41 j41Var = this.c;
            View view2 = this.p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout$LayoutParams linearLayout$LayoutParams = new LinearLayout$LayoutParams(-1, 0, 1.0f);
                int i3 = this.q;
                if (i3 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(j41Var, linearLayout$LayoutParams);
                } else if (i3 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.q);
                } else {
                    linearLayout.addView(j41Var, linearLayout$LayoutParams);
                    linearLayout.addView(view2);
                }
                int i4 = this.e;
                if (i4 >= 0) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    i4 = 0;
                    i2 = 0;
                }
                view2.measure(View$MeasureSpec.makeMeasureSpec(i4, i2), 0);
                LinearLayout$LayoutParams linearLayout$LayoutParams2 = (LinearLayout$LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + linearLayout$LayoutParams2.topMargin + linearLayout$LayoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = j41Var;
            }
            this.F.setContentView(view);
        } else {
            View view3 = this.p;
            if (view3 != null) {
                LinearLayout$LayoutParams linearLayout$LayoutParams3 = (LinearLayout$LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + linearLayout$LayoutParams3.topMargin + linearLayout$LayoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.F.getBackground();
        Rect rect = this.C;
        if (background != null) {
            background.getPadding(rect);
            Rect rect2 = this.C;
            int i5 = rect2.top;
            i = rect2.bottom + i5;
            if (!this.i) {
                this.g = -i5;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iU = u(t(), this.g, this.F.getInputMethodMode() == 2);
        if (this.m || this.d == -1) {
            return iU + i;
        }
        int i6 = this.e;
        if (i6 == -2) {
            int i7 = this.a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.C;
            iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(i7 - (rect3.left + rect3.right), Integer.MIN_VALUE);
        } else if (i6 != -1) {
            iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(i6, 1073741824);
        } else {
            int i8 = this.a.getResources().getDisplayMetrics().widthPixels;
            Rect rect4 = this.C;
            iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(i8 - (rect4.left + rect4.right), 1073741824);
        }
        int iD = this.c.d(iMakeMeasureSpec, 0, -1, iU - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i + this.c.getPaddingTop() + this.c.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    public void r() {
        j41 j41Var = this.c;
        if (j41Var != null) {
            j41Var.setListSelectionHidden(true);
            j41Var.requestLayout();
        }
    }

    public j41 s(Context context, boolean z) {
        return new j41(context, z);
    }

    public View t() {
        return this.s;
    }

    public final int u(View view, int i, boolean z) {
        return wl2$c.a(this.F, view, i, z);
    }

    public Object v() {
        if (a()) {
            return this.c.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (a()) {
            return this.c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (a()) {
            return this.c.getSelectedItemPosition();
        }
        return -1;
    }

    public View y() {
        if (a()) {
            return this.c.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.e;
    }

    public wl2(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public wl2(Context context) {
        this(context, null, k04.B);
    }
}
