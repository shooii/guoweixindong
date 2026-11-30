package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$m$b {
    public int a;
    public int b;
    public int c;
    public int d;

    public RecyclerView$m$b a(RecyclerView$f0 recyclerView$f0) {
        return b(recyclerView$f0, 0);
    }

    public RecyclerView$m$b b(RecyclerView$f0 recyclerView$f0, int i) {
        View view = recyclerView$f0.a;
        this.a = view.getLeft();
        this.b = view.getTop();
        this.c = view.getRight();
        this.d = view.getBottom();
        return this;
    }
}
