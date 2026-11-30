package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources$NotFoundException;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.cz1;
import defpackage.t24;
import defpackage.ti0$b;
import defpackage.ui0;
import defpackage.vi0;
import defpackage.vi0$b;
import defpackage.wg4;
import defpackage.wi0;
import defpackage.xi0;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static wg4 x;
    public SparseArray a;
    public ArrayList b;
    public wi0 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public int i;
    public d j;
    public ui0 k;
    public int l;
    public HashMap m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public SparseArray t;
    public ConstraintLayout$c u;
    public int v;
    public int w;

    public ConstraintLayout(Context context) {
        super(context);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new wi0();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.g = Integer.MAX_VALUE;
        this.h = true;
        this.i = 257;
        this.j = null;
        this.k = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = new SparseArray();
        this.u = new ConstraintLayout$c(this, this);
        this.v = 0;
        this.w = 0;
        p(null, 0, 0);
    }

    public static /* synthetic */ int a(ConstraintLayout constraintLayout) {
        return constraintLayout.i;
    }

    public static /* synthetic */ ArrayList b(ConstraintLayout constraintLayout) {
        return constraintLayout.b;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static wg4 getSharedValues() {
        wg4 wg4Var = x;
        if (wg4Var != null) {
            return wg4Var;
        }
        wg4 wg4Var2 = new wg4();
        x = wg4Var2;
        return wg4Var2;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    public void c(boolean z, View view, vi0 vi0Var, ConstraintLayout$b constraintLayout$b, SparseArray sparseArray) {
        vi0 vi0Var2;
        vi0 vi0Var3;
        vi0 vi0Var4;
        vi0 vi0Var5;
        ConstraintLayout$b constraintLayout$b2;
        vi0 vi0Var6;
        float f;
        int i;
        constraintLayout$b.a();
        constraintLayout$b.w0 = false;
        vi0Var.f1(view.getVisibility());
        if (constraintLayout$b.j0) {
            vi0Var.Q0(true);
            vi0Var.f1(8);
        }
        vi0Var.y0(view);
        if (view instanceof c) {
            ((c) view).h(vi0Var, this.c.K1());
        }
        if (constraintLayout$b.h0) {
            cz1 cz1Var = (cz1) vi0Var;
            int i2 = constraintLayout$b.s0;
            int i3 = constraintLayout$b.t0;
            float f2 = constraintLayout$b.u0;
            if (f2 != -1.0f) {
                cz1Var.v1(f2);
                return;
            } else if (i2 != -1) {
                cz1Var.t1(i2);
                return;
            } else {
                if (i3 != -1) {
                    cz1Var.u1(i3);
                    return;
                }
                return;
            }
        }
        int i4 = constraintLayout$b.l0;
        int i5 = constraintLayout$b.m0;
        int i6 = constraintLayout$b.n0;
        int i7 = constraintLayout$b.o0;
        int i8 = constraintLayout$b.p0;
        int i9 = constraintLayout$b.q0;
        float f3 = constraintLayout$b.r0;
        int i10 = constraintLayout$b.p;
        if (i10 != -1) {
            vi0 vi0Var7 = (vi0) sparseArray.get(i10);
            if (vi0Var7 != null) {
                vi0Var.j(vi0Var7, constraintLayout$b.r, constraintLayout$b.q);
            }
            vi0Var6 = vi0Var;
            constraintLayout$b2 = constraintLayout$b;
        } else {
            if (i4 != -1) {
                vi0 vi0Var8 = (vi0) sparseArray.get(i4);
                if (vi0Var8 != null) {
                    ti0$b ti0_b = ti0$b.LEFT;
                    vi0Var.c0(ti0_b, vi0Var8, ti0_b, ((ViewGroup$MarginLayoutParams) constraintLayout$b).leftMargin, i8);
                }
            } else if (i5 != -1 && (vi0Var2 = (vi0) sparseArray.get(i5)) != null) {
                vi0Var.c0(ti0$b.LEFT, vi0Var2, ti0$b.RIGHT, ((ViewGroup$MarginLayoutParams) constraintLayout$b).leftMargin, i8);
            }
            if (i6 != -1) {
                vi0 vi0Var9 = (vi0) sparseArray.get(i6);
                if (vi0Var9 != null) {
                    vi0Var.c0(ti0$b.RIGHT, vi0Var9, ti0$b.LEFT, ((ViewGroup$MarginLayoutParams) constraintLayout$b).rightMargin, i9);
                }
            } else if (i7 != -1 && (vi0Var3 = (vi0) sparseArray.get(i7)) != null) {
                ti0$b ti0_b2 = ti0$b.RIGHT;
                vi0Var.c0(ti0_b2, vi0Var3, ti0_b2, ((ViewGroup$MarginLayoutParams) constraintLayout$b).rightMargin, i9);
            }
            int i11 = constraintLayout$b.i;
            if (i11 != -1) {
                vi0 vi0Var10 = (vi0) sparseArray.get(i11);
                if (vi0Var10 != null) {
                    ti0$b ti0_b3 = ti0$b.TOP;
                    vi0Var.c0(ti0_b3, vi0Var10, ti0_b3, ((ViewGroup$MarginLayoutParams) constraintLayout$b).topMargin, constraintLayout$b.x);
                }
            } else {
                int i12 = constraintLayout$b.j;
                if (i12 != -1 && (vi0Var4 = (vi0) sparseArray.get(i12)) != null) {
                    vi0Var.c0(ti0$b.TOP, vi0Var4, ti0$b.BOTTOM, ((ViewGroup$MarginLayoutParams) constraintLayout$b).topMargin, constraintLayout$b.x);
                }
            }
            int i13 = constraintLayout$b.k;
            if (i13 != -1) {
                vi0 vi0Var11 = (vi0) sparseArray.get(i13);
                if (vi0Var11 != null) {
                    vi0Var.c0(ti0$b.BOTTOM, vi0Var11, ti0$b.TOP, ((ViewGroup$MarginLayoutParams) constraintLayout$b).bottomMargin, constraintLayout$b.z);
                }
            } else {
                int i14 = constraintLayout$b.l;
                if (i14 != -1 && (vi0Var5 = (vi0) sparseArray.get(i14)) != null) {
                    ti0$b ti0_b4 = ti0$b.BOTTOM;
                    vi0Var.c0(ti0_b4, vi0Var5, ti0_b4, ((ViewGroup$MarginLayoutParams) constraintLayout$b).bottomMargin, constraintLayout$b.z);
                }
            }
            int i15 = constraintLayout$b.m;
            if (i15 != -1) {
                constraintLayout$b2 = constraintLayout$b;
                y(vi0Var, constraintLayout$b2, sparseArray, i15, ti0$b.BASELINE);
            } else {
                constraintLayout$b2 = constraintLayout$b;
                int i16 = constraintLayout$b2.n;
                if (i16 != -1) {
                    y(vi0Var, constraintLayout$b2, sparseArray, i16, ti0$b.TOP);
                } else {
                    int i17 = constraintLayout$b2.o;
                    if (i17 != -1) {
                        y(vi0Var, constraintLayout$b2, sparseArray, i17, ti0$b.BOTTOM);
                        vi0Var6 = vi0Var;
                    }
                    if (f3 >= BitmapDescriptorFactory.HUE_RED) {
                        vi0Var6.J0(f3);
                    }
                    f = constraintLayout$b2.H;
                    if (f >= BitmapDescriptorFactory.HUE_RED) {
                        vi0Var6.Z0(f);
                    }
                }
            }
            vi0Var6 = vi0Var;
            if (f3 >= BitmapDescriptorFactory.HUE_RED) {
                vi0Var6.J0(f3);
            }
            f = constraintLayout$b2.H;
            if (f >= BitmapDescriptorFactory.HUE_RED) {
                vi0Var6.Z0(f);
            }
        }
        if (z && ((i = constraintLayout$b2.X) != -1 || constraintLayout$b2.Y != -1)) {
            vi0Var6.X0(i, constraintLayout$b2.Y);
        }
        if (constraintLayout$b2.e0) {
            vi0Var6.M0(vi0$b.FIXED);
            vi0Var6.g1(((ViewGroup$MarginLayoutParams) constraintLayout$b2).width);
            if (((ViewGroup$MarginLayoutParams) constraintLayout$b2).width == -2) {
                vi0Var6.M0(vi0$b.WRAP_CONTENT);
            }
        } else if (((ViewGroup$MarginLayoutParams) constraintLayout$b2).width == -1) {
            if (constraintLayout$b2.a0) {
                vi0Var6.M0(vi0$b.MATCH_CONSTRAINT);
            } else {
                vi0Var6.M0(vi0$b.MATCH_PARENT);
            }
            vi0Var6.m(ti0$b.LEFT).g = ((ViewGroup$MarginLayoutParams) constraintLayout$b2).leftMargin;
            vi0Var6.m(ti0$b.RIGHT).g = ((ViewGroup$MarginLayoutParams) constraintLayout$b2).rightMargin;
        } else {
            vi0Var6.M0(vi0$b.MATCH_CONSTRAINT);
            vi0Var6.g1(0);
        }
        if (constraintLayout$b2.f0) {
            vi0Var6.c1(vi0$b.FIXED);
            vi0Var6.I0(((ViewGroup$MarginLayoutParams) constraintLayout$b2).height);
            if (((ViewGroup$MarginLayoutParams) constraintLayout$b2).height == -2) {
                vi0Var6.c1(vi0$b.WRAP_CONTENT);
            }
        } else if (((ViewGroup$MarginLayoutParams) constraintLayout$b2).height == -1) {
            if (constraintLayout$b2.b0) {
                vi0Var6.c1(vi0$b.MATCH_CONSTRAINT);
            } else {
                vi0Var6.c1(vi0$b.MATCH_PARENT);
            }
            vi0Var6.m(ti0$b.TOP).g = ((ViewGroup$MarginLayoutParams) constraintLayout$b2).topMargin;
            vi0Var6.m(ti0$b.BOTTOM).g = ((ViewGroup$MarginLayoutParams) constraintLayout$b2).bottomMargin;
        } else {
            vi0Var6.c1(vi0$b.MATCH_CONSTRAINT);
            vi0Var6.I0(0);
        }
        vi0Var6.A0(constraintLayout$b2.I);
        vi0Var6.O0(constraintLayout$b2.L);
        vi0Var6.e1(constraintLayout$b2.M);
        vi0Var6.K0(constraintLayout$b2.N);
        vi0Var6.a1(constraintLayout$b2.O);
        vi0Var6.h1(constraintLayout$b2.d0);
        vi0Var6.N0(constraintLayout$b2.P, constraintLayout$b2.R, constraintLayout$b2.T, constraintLayout$b2.V);
        vi0Var6.d1(constraintLayout$b2.Q, constraintLayout$b2.S, constraintLayout$b2.U, constraintLayout$b2.W);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return viewGroup$LayoutParams instanceof ConstraintLayout$b;
    }

    public ConstraintLayout$b d() {
        return new ConstraintLayout$b(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((c) this.b.get(i)).k(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public ConstraintLayout$b e(AttributeSet attributeSet) {
        return new ConstraintLayout$b(getContext(), attributeSet);
    }

    public Object f(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap map = this.m;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.m.get(str);
    }

    @Override // android.view.View
    public void forceLayout() {
        r();
        super.forceLayout();
    }

    public final vi0 g(int i) {
        if (i == 0) {
            return this.c;
        }
        View viewFindViewById = (View) this.a.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.c;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((ConstraintLayout$b) viewFindViewById.getLayoutParams()).v0;
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateDefaultLayoutParams() {
        return d();
    }

    @Override // android.view.ViewGroup
    public ViewGroup$LayoutParams generateLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return new ConstraintLayout$b(viewGroup$LayoutParams);
    }

    public int getMaxHeight() {
        return this.g;
    }

    public int getMaxWidth() {
        return this.f;
    }

    public int getMinHeight() {
        return this.e;
    }

    public int getMinWidth() {
        return this.d;
    }

    public int getOptimizationLevel() {
        return this.c.F1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        wi0 wi0Var = this.c;
        if (wi0Var.o == null) {
            int id2 = getId();
            if (id2 != -1) {
                String resourceEntryName = getContext().getResources().getResourceEntryName(id2);
                wi0 wi0Var2 = this.c;
                wi0Var2.o = resourceEntryName;
                wi0Var = wi0Var2;
            } else {
                wi0Var = this.c;
                wi0Var.o = "parent";
            }
        }
        if (wi0Var.r() == null) {
            wi0 wi0Var3 = this.c;
            wi0Var3.z0(wi0Var3.o);
            Log.v("ConstraintLayout", " setDebugName " + this.c.r());
        }
        ArrayList arrayListN1 = this.c.n1();
        int size = arrayListN1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListN1.get(i);
            i++;
            vi0 vi0Var = (vi0) obj;
            View view = (View) vi0Var.q();
            if (view != null) {
                if (vi0Var.o == null && (id = view.getId()) != -1) {
                    vi0Var.o = getContext().getResources().getResourceEntryName(id);
                }
                if (vi0Var.r() == null) {
                    vi0Var.z0(vi0Var.o);
                    Log.v("ConstraintLayout", " setDebugName " + vi0Var.r());
                }
            }
        }
        this.c.M(sb);
        return sb.toString();
    }

    public View h(int i) {
        return (View) this.a.get(i);
    }

    public final vi0 l(View view) {
        if (view == this) {
            return this.c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof ConstraintLayout$b) {
            return ((ConstraintLayout$b) view.getLayoutParams()).v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof ConstraintLayout$b) {
            return ((ConstraintLayout$b) view.getLayoutParams()).v0;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) childAt.getLayoutParams();
            vi0 vi0Var = constraintLayout$b.v0;
            if ((childAt.getVisibility() != 8 || constraintLayout$b.h0 || constraintLayout$b.i0 || constraintLayout$b.k0 || zIsInEditMode) && !constraintLayout$b.j0) {
                int iV = vi0Var.V();
                int iW = vi0Var.W();
                childAt.layout(iV, iW, vi0Var.U() + iV, vi0Var.v() + iW);
            }
        }
        int size = this.b.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((c) this.b.get(i6)).i(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.v == i) {
            int i3 = this.w;
        }
        if (!this.h) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).isLayoutRequested()) {
                    this.h = true;
                    break;
                }
            }
        }
        this.v = i;
        this.w = i2;
        this.c.T1(q());
        if (this.h) {
            this.h = false;
            if (z()) {
                this.c.V1();
            }
        }
        u(this.c, this.i, i, i2);
        t(i, i2, this.c.U(), this.c.v(), this.c.L1(), this.c.J1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        vi0 vi0VarL = l(view);
        if ((view instanceof Guideline) && !(vi0VarL instanceof cz1)) {
            ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) view.getLayoutParams();
            cz1 cz1Var = new cz1();
            constraintLayout$b.v0 = cz1Var;
            constraintLayout$b.h0 = true;
            cz1Var.w1(constraintLayout$b.Z);
        }
        if (view instanceof c) {
            c cVar = (c) view;
            cVar.m();
            ((ConstraintLayout$b) view.getLayoutParams()).i0 = true;
            if (!this.b.contains(cVar)) {
                this.b.add(cVar);
            }
        }
        this.a.put(view.getId(), view);
        this.h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.a.remove(view.getId());
        this.c.p1(l(view));
        this.b.remove(view);
        this.h = true;
    }

    public final void p(AttributeSet attributeSet, int i, int i2) {
        this.c.y0(this);
        this.c.Q1(this.u);
        this.a.put(getId(), this);
        this.j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t24.U0, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == t24.Y0) {
                    this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.d);
                } else if (index == t24.Z0) {
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.e);
                } else if (index == t24.W0) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == t24.X0) {
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == t24.m2) {
                    this.i = typedArrayObtainStyledAttributes.getInt(index, this.i);
                } else if (index == t24.h1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            s(resourceId);
                        } catch (Resources$NotFoundException unused) {
                            this.k = null;
                        }
                    }
                } else if (index == t24.d1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.j = dVar;
                        dVar.h(getContext(), resourceId2);
                    } catch (Resources$NotFoundException unused2) {
                        this.j = null;
                    }
                    this.l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.c.R1(this.i);
    }

    public boolean q() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public final void r() {
        this.h = true;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        r();
        super.requestLayout();
    }

    public void s(int i) {
        this.k = new ui0(getContext(), this, i);
    }

    public void setConstraintSet(d dVar) {
        this.j = dVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.a.remove(getId());
        super.setId(i);
        this.a.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f) {
            return;
        }
        this.f = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.e) {
            return;
        }
        this.e = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.d) {
            return;
        }
        this.d = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(xi0 xi0Var) {
        ui0 ui0Var = this.k;
        if (ui0Var != null) {
            ui0Var.c(xi0Var);
        }
    }

    public void setOptimizationLevel(int i) {
        this.i = i;
        this.c.R1(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void t(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        ConstraintLayout$c constraintLayout$c = this.u;
        int i5 = constraintLayout$c.e;
        int iResolveSizeAndState = View.resolveSizeAndState(i3 + constraintLayout$c.d, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i4 + i5, i2, 0) & 16777215;
        int iMin = Math.min(this.f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.g, iResolveSizeAndState2);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.n = iMin;
        this.o = iMin2;
    }

    public void u(wi0 wi0Var, int i, int i2, int i3) {
        int i4;
        int mode = View$MeasureSpec.getMode(i2);
        int size = View$MeasureSpec.getSize(i2);
        int mode2 = View$MeasureSpec.getMode(i3);
        int size2 = View$MeasureSpec.getSize(i3);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i5 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.u.c(i2, i3, iMax, iMax2, paddingWidth, i5);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (q()) {
                i4 = iMax4;
            }
            int i6 = size - paddingWidth;
            int i7 = size2 - i5;
            x(wi0Var, mode, i6, mode2, i7);
            wi0Var.M1(i, mode, i6, mode2, i7, this.n, this.o, i4, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i4 = iMax3;
        int i8 = size - paddingWidth;
        int i9 = size2 - i5;
        x(wi0Var, mode, i8, mode2, i9);
        wi0Var.M1(i, mode, i8, mode2, i9, this.n, this.o, i4, iMax);
    }

    public final void v() {
        ConstraintLayout constraintLayout;
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            vi0 vi0VarL = l(getChildAt(i));
            if (vi0VarL != null) {
                vi0VarL.r0();
            }
        }
        if (zIsInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    w(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    g(childAt.getId()).z0(resourceName);
                } catch (Resources$NotFoundException unused) {
                }
            }
        }
        if (this.l != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                getChildAt(i3).getId();
            }
        }
        d dVar = this.j;
        if (dVar != null) {
            dVar.c(this, true);
        }
        this.c.q1();
        int size = this.b.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                ((c) this.b.get(i4)).l(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            getChildAt(i5);
        }
        this.t.clear();
        this.t.put(0, this.c);
        this.t.put(getId(), this.c);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = getChildAt(i6);
            this.t.put(childAt2.getId(), l(childAt2));
        }
        int i7 = 0;
        while (i7 < childCount) {
            View childAt3 = this.getChildAt(i7);
            vi0 vi0VarL2 = this.l(childAt3);
            if (vi0VarL2 == null) {
                constraintLayout = this;
            } else {
                ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) childAt3.getLayoutParams();
                this.c.b(vi0VarL2);
                constraintLayout = this;
                constraintLayout.c(zIsInEditMode, childAt3, vi0VarL2, constraintLayout$b, this.t);
            }
            i7++;
            this = constraintLayout;
        }
    }

    public void w(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.m == null) {
                this.m = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.m.put(strSubstring, (Integer) obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 vi0$b) = (r2v3 vi0$b), (r2v0 vi0$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    public void x(wi0 wi0Var, int i, int i2, int i3, int i4) {
        vi0$b vi0_b;
        ConstraintLayout$c constraintLayout$c = this.u;
        int i5 = constraintLayout$c.e;
        int i6 = constraintLayout$c.d;
        vi0$b vi0_b2 = vi0$b.FIXED;
        int childCount = getChildCount();
        if (i == Integer.MIN_VALUE) {
            vi0_b = vi0$b.WRAP_CONTENT;
            if (childCount == 0) {
                i2 = Math.max(0, this.d);
            }
        } else if (i == 0) {
            vi0_b = vi0$b.WRAP_CONTENT;
            i2 = childCount == 0 ? Math.max(0, this.d) : 0;
        } else if (i != 1073741824) {
            vi0_b = vi0_b2;
        } else {
            i2 = Math.min(this.f - i6, i2);
            vi0_b = vi0_b2;
        }
        if (i3 == Integer.MIN_VALUE) {
            vi0_b2 = vi0$b.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.e);
            }
        } else if (i3 == 0) {
            vi0_b2 = vi0$b.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.e);
            } else {
                i4 = 0;
            }
        } else if (i3 != 1073741824) {
            i4 = 0;
        } else {
            i4 = Math.min(this.g - i5, i4);
        }
        if (i2 != wi0Var.U() || i4 != wi0Var.v()) {
            wi0Var.I1();
        }
        wi0Var.i1(0);
        wi0Var.j1(0);
        wi0Var.T0(this.f - i6);
        wi0Var.S0(this.g - i5);
        wi0Var.W0(0);
        wi0Var.V0(0);
        wi0Var.M0(vi0_b);
        wi0Var.g1(i2);
        wi0Var.c1(vi0_b2);
        wi0Var.I0(i4);
        wi0Var.W0(this.d - i6);
        wi0Var.V0(this.e - i5);
    }

    public final void y(vi0 vi0Var, ConstraintLayout$b constraintLayout$b, SparseArray sparseArray, int i, ti0$b ti0_b) {
        View view = (View) this.a.get(i);
        vi0 vi0Var2 = (vi0) sparseArray.get(i);
        if (vi0Var2 == null || view == null || !(view.getLayoutParams() instanceof ConstraintLayout$b)) {
            return;
        }
        constraintLayout$b.g0 = true;
        ti0$b ti0_b2 = ti0$b.BASELINE;
        if (ti0_b == ti0_b2) {
            ConstraintLayout$b constraintLayout$b2 = (ConstraintLayout$b) view.getLayoutParams();
            constraintLayout$b2.g0 = true;
            constraintLayout$b2.v0.H0(true);
        }
        vi0Var.m(ti0_b2).a(vi0Var2.m(ti0_b), constraintLayout$b.D, constraintLayout$b.C, true);
        vi0Var.H0(true);
        vi0Var.m(ti0$b.TOP).p();
        vi0Var.m(ti0$b.BOTTOM).p();
    }

    public final boolean z() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
        }
        if (z) {
            v();
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return e(attributeSet);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new wi0();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.g = Integer.MAX_VALUE;
        this.h = true;
        this.i = 257;
        this.j = null;
        this.k = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = new SparseArray();
        this.u = new ConstraintLayout$c(this, this);
        this.v = 0;
        this.w = 0;
        p(attributeSet, 0, 0);
    }
}
