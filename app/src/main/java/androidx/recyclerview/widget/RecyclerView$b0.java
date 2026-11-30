package androidx.recyclerview.widget;

import android.util.SparseArray;
import defpackage.rc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$b0 {
    public SparseArray b;
    public int m;
    public long n;
    public int o;
    public int p;
    public int q;
    public int a = -1;
    public int c = 0;
    public int d = 0;
    public int e = 1;
    public int f = 0;
    public boolean g = false;
    public boolean h = false;
    public boolean i = false;
    public boolean j = false;
    public boolean k = false;
    public boolean l = false;

    public void a(int i) {
        if ((this.e & i) != 0) {
            return;
        }
        rc.a("Layout state should be one of ", Integer.toBinaryString(i), " but it is ", Integer.toBinaryString(this.e));
    }

    public int b() {
        return this.h ? this.c - this.d : this.f;
    }

    public int c() {
        return this.a;
    }

    public boolean d() {
        return this.a != -1;
    }

    public boolean e() {
        return this.h;
    }

    public void f(RecyclerView$h recyclerView$h) {
        this.e = 1;
        this.f = recyclerView$h.g();
        this.h = false;
        this.i = false;
        this.j = false;
    }

    public boolean g() {
        return this.l;
    }

    public String toString() {
        return "State{mTargetPosition=" + this.a + ", mData=" + this.b + ", mItemCount=" + this.f + ", mIsMeasuring=" + this.j + ", mPreviousLayoutItemCount=" + this.c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.d + ", mStructureChanged=" + this.g + ", mInPreLayout=" + this.h + ", mRunSimpleAnimations=" + this.k + ", mRunPredictiveAnimations=" + this.l + '}';
    }
}
