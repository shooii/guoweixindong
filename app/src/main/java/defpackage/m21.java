package defpackage;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class m21 {
    public xi4 a;
    public int b;
    public boolean c = false;
    public ax3 d = new wp1();

    public m21(int i, xi4 xi4Var) {
        this.b = i;
        this.a = xi4Var;
    }

    public xi4 a(List list, boolean z) {
        return this.d.b(list, b(z));
    }

    public xi4 b(boolean z) {
        xi4 xi4Var = this.a;
        if (xi4Var == null) {
            return null;
        }
        return z ? xi4Var.b() : xi4Var;
    }

    public int c() {
        return this.b;
    }

    public Rect d(xi4 xi4Var) {
        return this.d.d(xi4Var, this.a);
    }

    public void e(ax3 ax3Var) {
        this.d = ax3Var;
    }
}
