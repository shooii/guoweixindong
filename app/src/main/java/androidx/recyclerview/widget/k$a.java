package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k$a extends h {
    public final /* synthetic */ k q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k$a(k kVar, Context context) {
        super(context);
        this.q = kVar;
    }

    @Override // androidx.recyclerview.widget.h, androidx.recyclerview.widget.RecyclerView$a0
    public void o(View view, RecyclerView$b0 recyclerView$b0, RecyclerView$a0$a recyclerView$a0$a) {
        k kVar = this.q;
        int[] iArrC = kVar.c(kVar.a.getLayoutManager(), view);
        int i = iArrC[0];
        int i2 = iArrC[1];
        int iW = w(Math.max(Math.abs(i), Math.abs(i2)));
        if (iW > 0) {
            recyclerView$a0$a.d(i, i2, iW, this.j);
        }
    }

    @Override // androidx.recyclerview.widget.h
    public float v(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.h
    public int x(int i) {
        return Math.min(100, super.x(i));
    }
}
