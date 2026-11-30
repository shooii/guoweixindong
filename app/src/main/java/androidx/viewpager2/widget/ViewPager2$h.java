package androidx.viewpager2.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$w;
import defpackage.f2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ViewPager2$h extends LinearLayoutManager {
    public final /* synthetic */ ViewPager2 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPager2$h(ViewPager2 viewPager2, Context context) {
        super(context);
        this.I = viewPager2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void M1(RecyclerView$b0 recyclerView$b0, int[] iArr) {
        int offscreenPageLimit = this.I.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.M1(recyclerView$b0, iArr);
            return;
        }
        int pageSize = this.I.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void N0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, f2 f2Var) {
        super.N0(recyclerView$w, recyclerView$b0, f2Var);
        this.I.t.j(f2Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean h1(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, int i, Bundle bundle) {
        return this.I.t.b(i) ? this.I.t.k(i) : super.h1(recyclerView$w, recyclerView$b0, i, bundle);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }
}
