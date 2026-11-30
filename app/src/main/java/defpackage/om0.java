package defpackage;

import android.R$drawable;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup$MarginLayoutParams;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$q;
import androidx.recyclerview.widget.d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class om0 extends d {
    public Drawable e;

    public om0(Context context, int i) {
        super(context, i);
        this.e = mk0.d(context, R$drawable.divider_horizontal_dark);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$o
    public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView$b0 recyclerView$b0) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount - 1; i++) {
            View childAt = recyclerView.getChildAt(i);
            int bottom = childAt.getBottom() + ((ViewGroup$MarginLayoutParams) ((RecyclerView$q) childAt.getLayoutParams())).bottomMargin;
            this.e.setBounds(childAt.getLeft(), bottom, childAt.getRight(), this.e.getIntrinsicHeight() + bottom);
            this.e.draw(canvas);
        }
    }

    public void k(Drawable drawable) {
        this.e = drawable;
    }
}
