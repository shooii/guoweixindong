package androidx.recyclerview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class GridLayoutManager$b extends RecyclerView$q {
    public int e;
    public int f;

    public GridLayoutManager$b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = -1;
        this.f = 0;
    }

    public int e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public GridLayoutManager$b(int i, int i2) {
        super(i, i2);
        this.e = -1;
        this.f = 0;
    }

    public GridLayoutManager$b(ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams) {
        super(viewGroup$MarginLayoutParams);
        this.e = -1;
        this.f = 0;
    }

    public GridLayoutManager$b(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        super(viewGroup$LayoutParams);
        this.e = -1;
        this.f = 0;
    }
}
