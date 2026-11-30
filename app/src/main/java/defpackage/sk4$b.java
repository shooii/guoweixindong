package defpackage;

import android.util.Log;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sk4$b extends sk4$c {
    public final yt1 h;

    /* JADX WARN: Illegal instructions before constructor call */
    public sk4$b(sk4$c$b sk4_c_b, sk4$c$a sk4_c_a, yt1 yt1Var, d70 d70Var) {
        sk4_c_b.getClass();
        sk4_c_a.getClass();
        yt1Var.getClass();
        d70Var.getClass();
        ws1 ws1VarK = yt1Var.k();
        ws1VarK.getClass();
        super(sk4_c_b, sk4_c_a, ws1VarK, d70Var);
        this.h = yt1Var;
    }

    @Override // defpackage.sk4$c
    public void d() {
        super.d();
        this.h.m();
    }

    @Override // defpackage.sk4$c
    public void m() {
        if (h() != sk4$c$a.ADDING) {
            if (h() == sk4$c$a.REMOVING) {
                ws1 ws1VarK = this.h.k();
                ws1VarK.getClass();
                View viewX1 = ws1VarK.x1();
                viewX1.getClass();
                if (qt1.G0(2)) {
                    Log.v("FragmentManager", "Clearing focus " + viewX1.findFocus() + " on view " + viewX1 + " for Fragment " + ws1VarK);
                }
                viewX1.clearFocus();
                return;
            }
            return;
        }
        ws1 ws1VarK2 = this.h.k();
        ws1VarK2.getClass();
        View viewFindFocus = ws1VarK2.I.findFocus();
        if (viewFindFocus != null) {
            ws1VarK2.D1(viewFindFocus);
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + ws1VarK2);
            }
        }
        View viewX2 = g().x1();
        viewX2.getClass();
        if (viewX2.getParent() == null) {
            this.h.b();
            viewX2.setAlpha(BitmapDescriptorFactory.HUE_RED);
        }
        if (viewX2.getAlpha() == BitmapDescriptorFactory.HUE_RED && viewX2.getVisibility() == 0) {
            viewX2.setVisibility(4);
        }
        viewX2.setAlpha(ws1VarK2.O());
    }
}
