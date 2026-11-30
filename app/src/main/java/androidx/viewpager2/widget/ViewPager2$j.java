package androidx.viewpager2.widget;

import android.R$id;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$h;
import androidx.recyclerview.widget.RecyclerView$j;
import defpackage.f2;
import defpackage.f2$a;
import defpackage.f2$e;
import defpackage.i2;
import defpackage.mq5;
import defpackage.va5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ViewPager2$j extends ViewPager2$e {
    public final i2 b;
    public final i2 c;
    public RecyclerView$j d;
    public final /* synthetic */ ViewPager2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPager2$j(ViewPager2 viewPager2) {
        super(viewPager2, null);
        this.e = viewPager2;
        this.b = new ViewPager2$j$a(this);
        this.c = new ViewPager2$j$b(this);
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public boolean a() {
        return true;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public boolean c(int i, Bundle bundle) {
        return i == 8192 || i == 4096;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void e(RecyclerView$h recyclerView$h) {
        w();
        if (recyclerView$h != null) {
            recyclerView$h.w(this.d);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void f(RecyclerView$h recyclerView$h) {
        if (recyclerView$h != null) {
            recyclerView$h.y(this.d);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public String g() {
        if (a()) {
            return "androidx.viewpager.widget.ViewPager";
        }
        mq5.a();
        return null;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void h(a aVar, RecyclerView recyclerView) {
        va5.l0(recyclerView, 2);
        this.d = new ViewPager2$j$c(this);
        if (va5.v(this.e) == 0) {
            va5.l0(this.e, 1);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        t(accessibilityNodeInfo);
        u(accessibilityNodeInfo);
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public boolean l(int i, Bundle bundle) {
        if (!c(i, bundle)) {
            mq5.a();
            return false;
        }
        ViewPager2 viewPager2 = this.e;
        v(i == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1);
        return true;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void m() {
        w();
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void o(AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.setSource(this.e);
        accessibilityEvent.setClassName(g());
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void p() {
        w();
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void q() {
        w();
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void r() {
        w();
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void s() {
        w();
    }

    public final void t(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iG;
        int iG2;
        if (this.e.getAdapter() != null) {
            int orientation = this.e.getOrientation();
            ViewPager2 viewPager2 = this.e;
            if (orientation == 1) {
                iG = viewPager2.getAdapter().g();
                iG2 = 0;
            } else {
                iG2 = viewPager2.getAdapter().g();
                iG = 0;
            }
        } else {
            iG = 0;
            iG2 = 0;
        }
        f2.b0(accessibilityNodeInfo).S(f2$e.a(iG, iG2, false, 0));
    }

    public final void u(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iG;
        RecyclerView$h adapter = this.e.getAdapter();
        if (adapter == null || (iG = adapter.g()) == 0 || !this.e.e()) {
            return;
        }
        if (this.e.d > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (this.e.d < iG - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    public void v(int i) {
        if (this.e.e()) {
            this.e.k(i, true);
        }
    }

    public void w() {
        int iG;
        ViewPager2 viewPager2 = this.e;
        int i = R$id.accessibilityActionPageLeft;
        va5.X(viewPager2, R$id.accessibilityActionPageLeft);
        va5.X(viewPager2, R$id.accessibilityActionPageRight);
        va5.X(viewPager2, R$id.accessibilityActionPageUp);
        va5.X(viewPager2, R$id.accessibilityActionPageDown);
        if (this.e.getAdapter() == null || (iG = this.e.getAdapter().g()) == 0 || !this.e.e()) {
            return;
        }
        int orientation = this.e.getOrientation();
        ViewPager2 viewPager3 = this.e;
        if (orientation != 0) {
            if (viewPager3.d < iG - 1) {
                va5.Z(viewPager2, new f2$a(R$id.accessibilityActionPageDown, null), null, this.b);
            }
            if (this.e.d > 0) {
                va5.Z(viewPager2, new f2$a(R$id.accessibilityActionPageUp, null), null, this.c);
                return;
            }
            return;
        }
        boolean zD = viewPager3.d();
        int i2 = zD ? 16908360 : 16908361;
        if (zD) {
            i = 16908361;
        }
        if (this.e.d < iG - 1) {
            va5.Z(viewPager2, new f2$a(i2, null), null, this.b);
        }
        if (this.e.d > 0) {
            va5.Z(viewPager2, new f2$a(i, null), null, this.c);
        }
    }
}
