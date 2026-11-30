package defpackage;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l11$d implements aj3 {
    public final /* synthetic */ l11 a;

    public l11$d(l11 l11Var) {
        this.a = l11Var;
    }

    public void a(uk2 uk2Var) {
        if (uk2Var == null || !l11.Q1(this.a)) {
            return;
        }
        View viewX1 = this.a.x1();
        if (viewX1.getParent() != null) {
            uk5.a("DialogFragment can not be attached to a container view");
        } else if (l11.O1(this.a) != null) {
            if (qt1.G0(3)) {
                toString();
                Objects.toString(l11.O1(this.a));
            }
            l11.O1(this.a).setContentView(viewX1);
        }
    }

    @Override // defpackage.aj3
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        a((uk2) obj);
    }
}
