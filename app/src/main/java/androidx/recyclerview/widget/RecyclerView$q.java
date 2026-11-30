package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$q extends ViewGroup$MarginLayoutParams {
    public RecyclerView$f0 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public RecyclerView$q(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public int a() {
        return this.a.n();
    }

    public boolean b() {
        return this.a.z();
    }

    public boolean c() {
        return this.a.w();
    }

    public boolean d() {
        return this.a.u();
    }

    public RecyclerView$q(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public RecyclerView$q(ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams) {
        super(viewGroup$MarginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public RecyclerView$q(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        super(viewGroup$LayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public RecyclerView$q(RecyclerView$q recyclerView$q) {
        super((ViewGroup$LayoutParams) recyclerView$q);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
