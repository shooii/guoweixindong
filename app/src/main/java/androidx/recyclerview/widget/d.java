package androidx.recyclerview.widget;

import android.R$attr;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class d extends RecyclerView$o {
    public static final int[] d = {R$attr.listDivider};
    public Drawable a;
    public int b;
    public final Rect c = new Rect();

    public d(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.a = drawable;
        if (drawable == null) {
            Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        typedArrayObtainStyledAttributes.recycle();
        j(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$o
    public void e(Rect rect, View view, RecyclerView recyclerView, RecyclerView$b0 recyclerView$b0) {
        Drawable drawable = this.a;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.b == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    public void j(int i) {
        if (i == 0 || i == 1) {
            this.b = i;
        } else {
            xm5.a("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
    }
}
