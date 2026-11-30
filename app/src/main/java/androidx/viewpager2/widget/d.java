package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$u;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.z9;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d extends RecyclerView$u {
    public ViewPager2$i a;
    public final ViewPager2 b;
    public final RecyclerView c;
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public d$a g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    public d(ViewPager2 viewPager2) {
        this.b = viewPager2;
        RecyclerView recyclerView = viewPager2.j;
        this.c = recyclerView;
        this.d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.g = new d$a();
        n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$u
    public void a(RecyclerView recyclerView, int i) {
        if (!(this.e == 1 && this.f == 1) && i == 1) {
            p(false);
            return;
        }
        if (k() && i == 2) {
            if (this.k) {
                e(2);
                this.j = true;
                return;
            }
            return;
        }
        if (k() && i == 0) {
            q();
            boolean z = this.k;
            d$a d_a = this.g;
            if (!z) {
                int i2 = d_a.a;
                if (i2 != -1) {
                    c(i2, BitmapDescriptorFactory.HUE_RED, 0);
                }
            } else if (d_a.c == 0) {
                int i3 = this.h;
                int i4 = d_a.a;
                if (i3 != i4) {
                    d(i4);
                }
            }
            e(0);
            n();
        }
        if (this.e == 2 && i == 0 && this.l) {
            q();
            d$a d_a2 = this.g;
            if (d_a2.c == 0) {
                int i5 = this.i;
                int i6 = d_a2.a;
                if (i5 != i6) {
                    if (i6 == -1) {
                        i6 = 0;
                    }
                    d(i6);
                }
                e(0);
                n();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView$u
    public void b(RecyclerView recyclerView, int i, int i2) {
        d$a d_a;
        int i3;
        this.k = true;
        q();
        if (this.j) {
            this.j = false;
            if (i2 > 0) {
                d_a = this.g;
                if (d_a.c != 0) {
                    i3 = d_a.a + 1;
                } else {
                    i3 = this.g.a;
                }
            } else {
                if (i2 == 0) {
                    if ((i < 0) == this.b.d()) {
                        d_a = this.g;
                        if (d_a.c != 0) {
                            i3 = d_a.a + 1;
                        }
                    }
                }
                i3 = this.g.a;
            }
            this.i = i3;
            if (this.h != i3) {
                d(i3);
            }
        } else if (this.e == 0) {
            int i4 = this.g.a;
            if (i4 == -1) {
                i4 = 0;
            }
            d(i4);
        }
        d$a d_a2 = this.g;
        int i5 = d_a2.a;
        if (i5 == -1) {
            i5 = 0;
        }
        c(i5, d_a2.b, d_a2.c);
        d$a d_a3 = this.g;
        int i6 = d_a3.a;
        int i7 = this.i;
        if ((i6 == i7 || i7 == -1) && d_a3.c == 0 && this.f != 1) {
            e(0);
            n();
        }
    }

    public final void c(int i, float f, int i2) {
        ViewPager2$i viewPager2$i = this.a;
        if (viewPager2$i != null) {
            viewPager2$i.b(i, f, i2);
        }
    }

    public final void d(int i) {
        ViewPager2$i viewPager2$i = this.a;
        if (viewPager2$i != null) {
            viewPager2$i.c(i);
        }
    }

    public final void e(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        ViewPager2$i viewPager2$i = this.a;
        if (viewPager2$i != null) {
            viewPager2$i.a(i);
        }
    }

    public final int f() {
        return this.d.Y1();
    }

    public double g() {
        q();
        d$a d_a = this.g;
        return ((double) d_a.a) + ((double) d_a.b);
    }

    public int h() {
        return this.f;
    }

    public boolean i() {
        return this.m;
    }

    public boolean j() {
        return this.f == 0;
    }

    public final boolean k() {
        int i = this.e;
        return i == 1 || i == 4;
    }

    public void l() {
        this.l = true;
    }

    public void m(int i, boolean z) {
        this.e = z ? 2 : 3;
        this.m = false;
        boolean z2 = this.i != i;
        this.i = i;
        e(2);
        if (z2) {
            d(i);
        }
    }

    public final void n() {
        this.e = 0;
        this.f = 0;
        this.g.a();
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.m = false;
        this.l = false;
    }

    public void o(ViewPager2$i viewPager2$i) {
        this.a = viewPager2$i;
    }

    public final void p(boolean z) {
        this.m = z;
        this.e = z ? 4 : 1;
        int i = this.i;
        if (i != -1) {
            this.h = i;
            this.i = -1;
        } else if (this.h == -1) {
            this.h = f();
        }
        e(1);
    }

    public final void q() {
        int top;
        d$a d_a = this.g;
        int iY1 = this.d.Y1();
        d_a.a = iY1;
        if (iY1 == -1) {
            d_a.a();
            return;
        }
        View viewC = this.d.C(iY1);
        if (viewC == null) {
            d_a.a();
            return;
        }
        int iA0 = this.d.a0(viewC);
        int iJ0 = this.d.j0(viewC);
        int iM0 = this.d.m0(viewC);
        int iH = this.d.H(viewC);
        ViewGroup$LayoutParams layoutParams = viewC.getLayoutParams();
        if (layoutParams instanceof ViewGroup$MarginLayoutParams) {
            ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) layoutParams;
            iA0 += viewGroup$MarginLayoutParams.leftMargin;
            iJ0 += viewGroup$MarginLayoutParams.rightMargin;
            iM0 += viewGroup$MarginLayoutParams.topMargin;
            iH += viewGroup$MarginLayoutParams.bottomMargin;
        }
        int height = viewC.getHeight() + iM0 + iH;
        int width = viewC.getWidth() + iA0 + iJ0;
        if (this.d.l2() == 0) {
            top = (viewC.getLeft() - iA0) - this.c.getPaddingLeft();
            if (this.b.d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewC.getTop() - iM0) - this.c.getPaddingTop();
        }
        int i = -top;
        d_a.c = i;
        if (i >= 0) {
            d_a.b = height == 0 ? BitmapDescriptorFactory.HUE_RED : i / height;
        } else if (new z9(this.d).d()) {
            uk5.a("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        } else {
            uk5.a(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(d_a.c)));
        }
    }
}
