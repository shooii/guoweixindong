package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class m {
    public static int a(RecyclerView$b0 recyclerView$b0, j jVar, View view, View view2, RecyclerView$p recyclerView$p, boolean z) {
        if (recyclerView$p.J() == 0 || recyclerView$b0.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(recyclerView$p.h0(view) - recyclerView$p.h0(view2)) + 1;
        }
        return Math.min(jVar.n(), jVar.d(view2) - jVar.g(view));
    }

    public static int b(RecyclerView$b0 recyclerView$b0, j jVar, View view, View view2, RecyclerView$p recyclerView$p, boolean z, boolean z2) {
        if (recyclerView$p.J() == 0 || recyclerView$b0.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (recyclerView$b0.b() - Math.max(recyclerView$p.h0(view), recyclerView$p.h0(view2))) - 1) : Math.max(0, Math.min(recyclerView$p.h0(view), recyclerView$p.h0(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(jVar.d(view2) - jVar.g(view)) / (Math.abs(recyclerView$p.h0(view) - recyclerView$p.h0(view2)) + 1))) + (jVar.m() - jVar.g(view)));
        }
        return iMax;
    }

    public static int c(RecyclerView$b0 recyclerView$b0, j jVar, View view, View view2, RecyclerView$p recyclerView$p, boolean z) {
        if (recyclerView$p.J() == 0 || recyclerView$b0.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return recyclerView$b0.b();
        }
        return (int) (((jVar.d(view2) - jVar.g(view)) / (Math.abs(recyclerView$p.h0(view) - recyclerView$p.h0(view2)) + 1)) * recyclerView$b0.b());
    }
}
