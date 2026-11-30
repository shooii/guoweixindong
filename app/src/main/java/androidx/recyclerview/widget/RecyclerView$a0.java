package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class RecyclerView$a0 {
    public RecyclerView b;
    public RecyclerView$p c;
    public boolean d;
    public boolean e;
    public View f;
    public boolean h;
    public int a = -1;
    public final RecyclerView$a0$a g = new RecyclerView$a0$a(0, 0);

    public PointF a(int i) {
        Object objE = e();
        if (objE instanceof RecyclerView$a0$b) {
            return ((RecyclerView$a0$b) objE).a(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + RecyclerView$a0$b.class.getCanonicalName());
        return null;
    }

    public View b(int i) {
        return this.b.n.C(i);
    }

    public int c() {
        return this.b.n.J();
    }

    public int d(View view) {
        return this.b.h0(view);
    }

    public RecyclerView$p e() {
        return this.c;
    }

    public int f() {
        return this.a;
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        return this.e;
    }

    public void i(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        pointF.x /= fSqrt;
        pointF.y /= fSqrt;
    }

    public void j(int i, int i2) {
        PointF pointFA;
        RecyclerView recyclerView = this.b;
        if (this.a == -1 || recyclerView == null) {
            r();
        }
        if (this.d && this.f == null && this.c != null && (pointFA = a(this.a)) != null) {
            float f = pointFA.x;
            if (f != BitmapDescriptorFactory.HUE_RED || pointFA.y != BitmapDescriptorFactory.HUE_RED) {
                recyclerView.n1((int) Math.signum(f), (int) Math.signum(pointFA.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        if (view != null) {
            if (d(view) == this.a) {
                o(this.f, recyclerView.k0, this.g);
                this.g.c(recyclerView);
                r();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            l(i, i2, recyclerView.k0, this.g);
            boolean zA = this.g.a();
            this.g.c(recyclerView);
            if (zA && this.e) {
                this.d = true;
                recyclerView.h0.d();
            }
        }
    }

    public void k(View view) {
        if (d(view) == f()) {
            this.f = view;
        }
    }

    public abstract void l(int i, int i2, RecyclerView$b0 recyclerView$b0, RecyclerView$a0$a recyclerView$a0$a);

    public abstract void m();

    public abstract void n();

    public abstract void o(View view, RecyclerView$b0 recyclerView$b0, RecyclerView$a0$a recyclerView$a0$a);

    public void p(int i) {
        this.a = i;
    }

    public void q(RecyclerView recyclerView, RecyclerView$p recyclerView$p) {
        recyclerView.h0.f();
        if (this.h) {
            Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.b = recyclerView;
        this.c = recyclerView$p;
        int i = this.a;
        if (i == -1) {
            xm5.a("Invalid target position");
            return;
        }
        recyclerView.k0.a = i;
        this.e = true;
        this.d = true;
        this.f = b(f());
        m();
        this.b.h0.d();
        this.h = true;
    }

    public final void r() {
        if (this.e) {
            this.e = false;
            n();
            this.b.k0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            this.c.f1(this);
            this.c = null;
            this.b = null;
        }
    }
}
