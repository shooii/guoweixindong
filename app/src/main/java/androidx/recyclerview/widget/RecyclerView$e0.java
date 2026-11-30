package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import defpackage.va5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$e0 implements Runnable {
    public int a;
    public int b;
    public OverScroller c;
    public Interpolator d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ RecyclerView g;

    public RecyclerView$e0(RecyclerView recyclerView) {
        this.g = recyclerView;
        Interpolator interpolator = RecyclerView.M0;
        this.d = interpolator;
        this.e = false;
        this.f = false;
        this.c = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public final int a(int i, int i2) {
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        boolean z = iAbs > iAbs2;
        RecyclerView recyclerView = this.g;
        int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
        if (!z) {
            iAbs = iAbs2;
        }
        return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
    }

    public void b(int i, int i2) {
        this.g.setScrollState(2);
        this.b = 0;
        this.a = 0;
        Interpolator interpolator = this.d;
        Interpolator interpolator2 = RecyclerView.M0;
        if (interpolator != interpolator2) {
            this.d = interpolator2;
            this.c = new OverScroller(this.g.getContext(), interpolator2);
        }
        this.c.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        d();
    }

    public final void c() {
        this.g.removeCallbacks(this);
        va5.V(this.g, this);
    }

    public void d() {
        if (this.e) {
            this.f = true;
        } else {
            c();
        }
    }

    public void e(int i, int i2, int i3, Interpolator interpolator) {
        if (i3 == Integer.MIN_VALUE) {
            i3 = a(i, i2);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.M0;
        }
        if (this.d != interpolator) {
            this.d = interpolator;
            this.c = new OverScroller(this.g.getContext(), interpolator);
        }
        this.b = 0;
        this.a = 0;
        this.g.setScrollState(2);
        this.c.startScroll(0, 0, i, i2, i4);
        d();
    }

    public void f() {
        this.g.removeCallbacks(this);
        this.c.abortAnimation();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        int i2;
        int i3;
        RecyclerView recyclerView = this.g;
        if (recyclerView.n == null) {
            f();
            return;
        }
        this.f = false;
        this.e = true;
        recyclerView.x();
        OverScroller overScroller = this.c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i4 = currX - this.a;
            int i5 = currY - this.b;
            this.a = currX;
            this.b = currY;
            int iU = this.g.u(i4);
            int iW = this.g.w(i5);
            RecyclerView recyclerView2 = this.g;
            int[] iArr = recyclerView2.w0;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView2.I(iU, iW, iArr, null, 1)) {
                int[] iArr2 = this.g.w0;
                iU -= iArr2[0];
                iW -= iArr2[1];
            }
            if (this.g.getOverScrollMode() != 2) {
                this.g.t(iU, iW);
            }
            RecyclerView recyclerView3 = this.g;
            if (recyclerView3.m != null) {
                int[] iArr3 = recyclerView3.w0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView3.n1(iU, iW, iArr3);
                RecyclerView recyclerView4 = this.g;
                int[] iArr4 = recyclerView4.w0;
                int i6 = iArr4[0];
                int i7 = iArr4[1];
                iU -= i6;
                iW -= i7;
                RecyclerView$a0 recyclerView$a0 = recyclerView4.n.g;
                if (recyclerView$a0 != null && !recyclerView$a0.g() && recyclerView$a0.h()) {
                    int iB = this.g.k0.b();
                    if (iB == 0) {
                        recyclerView$a0.r();
                    } else if (recyclerView$a0.f() >= iB) {
                        recyclerView$a0.p(iB - 1);
                        recyclerView$a0.j(i6, i7);
                    } else {
                        recyclerView$a0.j(i6, i7);
                    }
                }
                i2 = i7;
                i = i6;
            } else {
                i = 0;
                i2 = 0;
            }
            int i8 = iU;
            int i9 = iW;
            if (!this.g.p.isEmpty()) {
                this.g.invalidate();
            }
            RecyclerView recyclerView5 = this.g;
            int[] iArr5 = recyclerView5.w0;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView5.J(i, i2, i8, i9, null, 1, iArr5);
            RecyclerView recyclerView6 = this.g;
            int[] iArr6 = recyclerView6.w0;
            int i10 = i8 - iArr6[0];
            int i11 = i9 - iArr6[1];
            if (i != 0 || i2 != 0) {
                recyclerView6.L(i, i2);
            }
            if (!RecyclerView.d(this.g)) {
                this.g.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i10 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i11 != 0));
            RecyclerView$a0 recyclerView$a1 = this.g.n.g;
            if ((recyclerView$a1 == null || !recyclerView$a1.g()) && z) {
                if (this.g.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i10 < 0) {
                        i3 = -currVelocity;
                    } else {
                        i3 = i10 > 0 ? currVelocity : 0;
                    }
                    if (i11 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i11 <= 0) {
                        currVelocity = 0;
                    }
                    this.g.a(i3, currVelocity);
                }
                if (RecyclerView.I0) {
                    this.g.j0.b();
                }
            } else {
                d();
                RecyclerView recyclerView7 = this.g;
                f fVar = recyclerView7.i0;
                if (fVar != null) {
                    fVar.f(recyclerView7, i, i2);
                }
            }
        }
        RecyclerView$a0 recyclerView$a2 = this.g.n.g;
        if (recyclerView$a2 != null && recyclerView$a2.g()) {
            recyclerView$a2.j(0, 0);
        }
        this.e = false;
        if (this.f) {
            c();
        } else {
            this.g.setScrollState(0);
            this.g.C1(1);
        }
    }
}
