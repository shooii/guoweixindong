package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class StaggeredGridLayoutManager$b {
    public int a;
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int[] f;
    public final /* synthetic */ StaggeredGridLayoutManager g;

    public StaggeredGridLayoutManager$b(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.g = staggeredGridLayoutManager;
        c();
    }

    public void a() {
        boolean z = this.c;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.g;
        this.b = z ? staggeredGridLayoutManager.u.i() : staggeredGridLayoutManager.u.m();
    }

    public void b(int i) {
        boolean z = this.c;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.g;
        if (z) {
            this.b = staggeredGridLayoutManager.u.i() - i;
        } else {
            this.b = staggeredGridLayoutManager.u.m() + i;
        }
    }

    public void c() {
        this.a = -1;
        this.b = Integer.MIN_VALUE;
        this.c = false;
        this.d = false;
        this.e = false;
        int[] iArr = this.f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }

    public void d(StaggeredGridLayoutManager$f[] staggeredGridLayoutManager$fArr) {
        int length = staggeredGridLayoutManager$fArr.length;
        int[] iArr = this.f;
        if (iArr == null || iArr.length < length) {
            this.f = new int[this.g.t.length];
        }
        for (int i = 0; i < length; i++) {
            this.f[i] = staggeredGridLayoutManager$fArr[i].p(Integer.MIN_VALUE);
        }
    }
}
