package defpackage;

import android.graphics.Point;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class cw0 implements jw0$i$a {
    public final /* synthetic */ jw0$e a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ Point d;

    public /* synthetic */ cw0(jw0$e jw0_e, String str, int[] iArr, Point point) {
        this.a = jw0_e;
        this.b = str;
        this.c = iArr;
        this.d = point;
    }

    @Override // defpackage.jw0$i$a
    public final List a(int i, d25 d25Var, int[] iArr) {
        return jw0.u(this.a, this.b, this.c, this.d, i, d25Var, iArr);
    }
}
