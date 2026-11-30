package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$b implements RecyclerView$p$c {
    public int a;
    public int b;
    public int[] c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView$p$c
    public void a(int i, int i2) {
        if (i < 0) {
            xm5.a("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            xm5.a("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.d;
        int i4 = i3 * 2;
        int[] iArr = this.c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 * 4];
            this.c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.c;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.d++;
    }

    public void b() {
        int[] iArr = this.c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.d = 0;
    }

    public void c(RecyclerView recyclerView, boolean z) {
        this.d = 0;
        int[] iArr = this.c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        RecyclerView$p recyclerView$p = recyclerView.n;
        if (recyclerView.m == null || recyclerView$p == null || !recyclerView$p.u0()) {
            return;
        }
        if (z) {
            if (!recyclerView.e.p()) {
                recyclerView$p.p(recyclerView.m.g(), this);
            }
        } else if (!recyclerView.q0()) {
            recyclerView$p.o(this.a, this.b, recyclerView.k0, this);
        }
        int i = this.d;
        if (i > recyclerView$p.m) {
            recyclerView$p.m = i;
            recyclerView$p.n = z;
            recyclerView.c.P();
        }
    }

    public boolean d(int i) {
        if (this.c != null) {
            int i2 = this.d * 2;
            for (int i3 = 0; i3 < i2; i3 += 2) {
                if (this.c[i3] == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
