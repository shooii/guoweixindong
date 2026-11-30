package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LinearLayoutManager$a {
    public j a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public LinearLayoutManager$a() {
        e();
    }

    public void a() {
        boolean z = this.d;
        j jVar = this.a;
        this.c = z ? jVar.i() : jVar.m();
    }

    public void b(View view, int i) {
        boolean z = this.d;
        j jVar = this.a;
        if (z) {
            this.c = jVar.d(view) + this.a.o();
        } else {
            this.c = jVar.g(view);
        }
        this.b = i;
    }

    public void c(View view, int i) {
        int iO = this.a.o();
        if (iO >= 0) {
            b(view, i);
            return;
        }
        this.b = i;
        boolean z = this.d;
        j jVar = this.a;
        if (z) {
            int i2 = (jVar.i() - iO) - this.a.d(view);
            this.c = this.a.i() - i2;
            if (i2 > 0) {
                int iE = this.c - this.a.e(view);
                int iM = this.a.m();
                int iMin = iE - (iM + Math.min(this.a.g(view) - iM, 0));
                if (iMin < 0) {
                    this.c += Math.min(i2, -iMin);
                    return;
                }
                return;
            }
            return;
        }
        int iG = jVar.g(view);
        int iM2 = iG - this.a.m();
        this.c = iG;
        if (iM2 > 0) {
            int i3 = (this.a.i() - Math.min(0, (this.a.i() - iO) - this.a.d(view))) - (iG + this.a.e(view));
            if (i3 < 0) {
                this.c -= Math.min(iM2, -i3);
            }
        }
    }

    public boolean d(View view, RecyclerView$b0 recyclerView$b0) {
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        return !recyclerView$q.c() && recyclerView$q.a() >= 0 && recyclerView$q.a() < recyclerView$b0.b();
    }

    public void e() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public String toString() {
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
