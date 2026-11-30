package defpackage;

import android.content.Context;
import android.transition.Transition;
import android.util.AttributeSet;
import android.view.MenuItem;
import androidx.appcompat.view.menu.e;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ax2 extends wl2 implements xw2 {
    public xw2 G;

    public ax2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public void S(Object obj) {
        ax2$a.a(this.F, (Transition) obj);
    }

    public void T(Object obj) {
        ax2$a.b(this.F, (Transition) obj);
    }

    public void U(xw2 xw2Var) {
        this.G = xw2Var;
    }

    public void V(boolean z) {
        ax2$b.a(this.F, z);
    }

    @Override // defpackage.xw2
    public void c(e eVar, MenuItem menuItem) {
        xw2 xw2Var = this.G;
        if (xw2Var != null) {
            xw2Var.c(eVar, menuItem);
        }
    }

    @Override // defpackage.xw2
    public void n(e eVar, MenuItem menuItem) {
        xw2 xw2Var = this.G;
        if (xw2Var != null) {
            xw2Var.n(eVar, menuItem);
        }
    }

    @Override // defpackage.wl2
    public j41 s(Context context, boolean z) {
        ax2$c ax2_c = new ax2$c(context, z);
        ax2_c.setHoverListener(this);
        return ax2_c;
    }
}
