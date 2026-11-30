package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup$MarginLayoutParams;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h extends RecyclerView$a0 {
    public PointF k;
    public final DisplayMetrics l;
    public float n;
    public final LinearInterpolator i = new LinearInterpolator();
    public final DecelerateInterpolator j = new DecelerateInterpolator();
    public boolean m = false;
    public int o = 0;
    public int p = 0;

    public h(Context context) {
        this.l = context.getResources().getDisplayMetrics();
    }

    public final float A() {
        if (!this.m) {
            this.n = v(this.l);
            this.m = true;
        }
        return this.n;
    }

    public int B() {
        PointF pointF = this.k;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.y;
        if (f == BitmapDescriptorFactory.HUE_RED) {
            return 0;
        }
        return f > BitmapDescriptorFactory.HUE_RED ? 1 : -1;
    }

    public void C(RecyclerView$a0$a recyclerView$a0$a) {
        PointF pointFA = a(f());
        if (pointFA == null || (pointFA.x == BitmapDescriptorFactory.HUE_RED && pointFA.y == BitmapDescriptorFactory.HUE_RED)) {
            recyclerView$a0$a.b(f());
            r();
            return;
        }
        i(pointFA);
        this.k = pointFA;
        this.o = (int) (pointFA.x * 10000.0f);
        this.p = (int) (pointFA.y * 10000.0f);
        recyclerView$a0$a.d((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (x(10000) * 1.2f), this.i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$a0
    public void l(int i, int i2, RecyclerView$b0 recyclerView$b0, RecyclerView$a0$a recyclerView$a0$a) {
        if (c() == 0) {
            r();
            return;
        }
        this.o = y(this.o, i);
        int iY = y(this.p, i2);
        this.p = iY;
        if (this.o == 0 && iY == 0) {
            C(recyclerView$a0$a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$a0
    public void n() {
        this.p = 0;
        this.o = 0;
        this.k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$a0
    public void o(View view, RecyclerView$b0 recyclerView$b0, RecyclerView$a0$a recyclerView$a0$a) {
        int iT = t(view, z());
        int iU = u(view, B());
        int iW = w((int) Math.sqrt((iT * iT) + (iU * iU)));
        if (iW > 0) {
            recyclerView$a0$a.d(-iT, -iU, iW, this.j);
        }
    }

    public int s(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            xm5.a("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int t(View view, int i) {
        RecyclerView$p recyclerView$pE = e();
        if (recyclerView$pE == null || !recyclerView$pE.k()) {
            return 0;
        }
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        return s(recyclerView$pE.Q(view) - ((ViewGroup$MarginLayoutParams) recyclerView$q).leftMargin, recyclerView$pE.T(view) + ((ViewGroup$MarginLayoutParams) recyclerView$q).rightMargin, recyclerView$pE.e0(), recyclerView$pE.o0() - recyclerView$pE.f0(), i);
    }

    public int u(View view, int i) {
        RecyclerView$p recyclerView$pE = e();
        if (recyclerView$pE == null || !recyclerView$pE.l()) {
            return 0;
        }
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        return s(recyclerView$pE.U(view) - ((ViewGroup$MarginLayoutParams) recyclerView$q).topMargin, recyclerView$pE.O(view) + ((ViewGroup$MarginLayoutParams) recyclerView$q).bottomMargin, recyclerView$pE.g0(), recyclerView$pE.W() - recyclerView$pE.d0(), i);
    }

    public float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int w(int i) {
        return (int) Math.ceil(((double) x(i)) / 0.3356d);
    }

    public int x(int i) {
        return (int) Math.ceil(Math.abs(i) * A());
    }

    public final int y(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    public int z() {
        PointF pointF = this.k;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.x;
        if (f == BitmapDescriptorFactory.HUE_RED) {
            return 0;
        }
        return f > BitmapDescriptorFactory.HUE_RED ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$a0
    public void m() {
    }
}
