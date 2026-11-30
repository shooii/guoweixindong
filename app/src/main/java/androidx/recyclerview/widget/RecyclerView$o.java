package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class RecyclerView$o {
    public void d(Rect rect, int i, RecyclerView recyclerView) {
        rect.set(0, 0, 0, 0);
    }

    public void e(Rect rect, View view, RecyclerView recyclerView, RecyclerView$b0 recyclerView$b0) {
        d(rect, ((RecyclerView$q) view.getLayoutParams()).a(), recyclerView);
    }

    public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView$b0 recyclerView$b0) {
        f(canvas, recyclerView);
    }

    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView$b0 recyclerView$b0) {
        h(canvas, recyclerView);
    }

    public void f(Canvas canvas, RecyclerView recyclerView) {
    }

    public void h(Canvas canvas, RecyclerView recyclerView) {
    }
}
