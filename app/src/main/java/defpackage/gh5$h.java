package defpackage;

import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh5$h extends gh5$g {
    public gh5$h(gh5 gh5Var, WindowInsets windowInsets) {
        super(gh5Var, windowInsets);
    }

    @Override // defpackage.gh5$k
    public gh5 a() {
        return gh5.t(this.c.consumeDisplayCutout());
    }

    @Override // defpackage.gh5$f, defpackage.gh5$k
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh5$h)) {
            return false;
        }
        gh5$h gh5_h = (gh5$h) obj;
        return Objects.equals(this.c, gh5_h.c) && Objects.equals(this.g, gh5_h.g);
    }

    @Override // defpackage.gh5$k
    public n21 f() {
        return n21.e(this.c.getDisplayCutout());
    }

    @Override // defpackage.gh5$k
    public int hashCode() {
        return this.c.hashCode();
    }

    public gh5$h(gh5 gh5Var, gh5$h gh5_h) {
        super(gh5Var, gh5_h);
    }
}
