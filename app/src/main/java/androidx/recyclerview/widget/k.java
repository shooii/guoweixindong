package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class k extends o {
    public j d;
    public j e;

    @Override // androidx.recyclerview.widget.o
    public int[] c(RecyclerView$p recyclerView$p, View view) {
        int[] iArr = new int[2];
        if (recyclerView$p.k()) {
            iArr[0] = k(view, m(recyclerView$p));
        } else {
            iArr[0] = 0;
        }
        if (recyclerView$p.l()) {
            iArr[1] = k(view, o(recyclerView$p));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.o
    public RecyclerView$a0 d(RecyclerView$p recyclerView$p) {
        if (recyclerView$p instanceof RecyclerView$a0$b) {
            return new k$a(this, this.a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.o
    public View f(RecyclerView$p recyclerView$p) {
        if (recyclerView$p.l()) {
            return l(recyclerView$p, o(recyclerView$p));
        }
        if (recyclerView$p.k()) {
            return l(recyclerView$p, m(recyclerView$p));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.o
    public int g(RecyclerView$p recyclerView$p, int i, int i2) {
        j jVarN;
        int iY = recyclerView$p.Y();
        if (iY == 0 || (jVarN = n(recyclerView$p)) == null) {
            return -1;
        }
        int iJ = recyclerView$p.J();
        View view = null;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i5 = 0; i5 < iJ; i5++) {
            View viewI = recyclerView$p.I(i5);
            if (viewI != null) {
                int iK = k(viewI, jVarN);
                if (iK <= 0 && iK > i4) {
                    view2 = viewI;
                    i4 = iK;
                }
                if (iK >= 0 && iK < i3) {
                    view = viewI;
                    i3 = iK;
                }
            }
        }
        boolean zP = p(recyclerView$p, i, i2);
        if (zP && view != null) {
            return recyclerView$p.h0(view);
        }
        if (!zP && view2 != null) {
            return recyclerView$p.h0(view2);
        }
        if (zP) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iH0 = recyclerView$p.h0(view) + (q(recyclerView$p) == zP ? -1 : 1);
        if (iH0 < 0 || iH0 >= iY) {
            return -1;
        }
        return iH0;
    }

    public final int k(View view, j jVar) {
        return (jVar.g(view) + (jVar.e(view) / 2)) - (jVar.m() + (jVar.n() / 2));
    }

    public final View l(RecyclerView$p recyclerView$p, j jVar) {
        int iJ = recyclerView$p.J();
        View view = null;
        if (iJ == 0) {
            return null;
        }
        int iM = jVar.m() + (jVar.n() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iJ; i2++) {
            View viewI = recyclerView$p.I(i2);
            int iAbs = Math.abs((jVar.g(viewI) + (jVar.e(viewI) / 2)) - iM);
            if (iAbs < i) {
                view = viewI;
                i = iAbs;
            }
        }
        return view;
    }

    public final j m(RecyclerView$p recyclerView$p) {
        j jVar = this.e;
        if (jVar != null && jVar.a == recyclerView$p) {
            return jVar;
        }
        j jVarA = j.a(recyclerView$p);
        this.e = jVarA;
        return jVarA;
    }

    public final j n(RecyclerView$p recyclerView$p) {
        if (recyclerView$p.l()) {
            return o(recyclerView$p);
        }
        if (recyclerView$p.k()) {
            return m(recyclerView$p);
        }
        return null;
    }

    public final j o(RecyclerView$p recyclerView$p) {
        j jVar = this.d;
        if (jVar != null && jVar.a == recyclerView$p) {
            return jVar;
        }
        j jVarC = j.c(recyclerView$p);
        this.d = jVarC;
        return jVarC;
    }

    public final boolean p(RecyclerView$p recyclerView$p, int i, int i2) {
        if (recyclerView$p.k()) {
            return i > 0;
        }
        return i2 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean q(RecyclerView$p recyclerView$p) {
        PointF pointFA;
        int iY = recyclerView$p.Y();
        if (!(recyclerView$p instanceof RecyclerView$a0$b) || (pointFA = ((RecyclerView$a0$b) recyclerView$p).a(iY - 1)) == null) {
            return false;
        }
        return pointFA.x < BitmapDescriptorFactory.HUE_RED || pointFA.y < BitmapDescriptorFactory.HUE_RED;
    }
}
