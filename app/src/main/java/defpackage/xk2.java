package defpackage;

import android.content.Context;
import androidx.lifecycle.g;
import com.bumptech.glide.a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xk2 {
    public final Map a = new HashMap();
    public final z54$b b;

    public xk2(z54$b z54_b) {
        this.b = z54_b;
    }

    public x54 a(g gVar) {
        b85.a();
        return (x54) this.a.get(gVar);
    }

    public x54 b(Context context, a aVar, g gVar, qt1 qt1Var, boolean z) {
        b85.a();
        x54 x54VarA = a(gVar);
        if (x54VarA != null) {
            return x54VarA;
        }
        rk2 rk2Var = new rk2(gVar);
        x54 x54VarA2 = this.b.a(aVar, rk2Var, new xk2$b(this, qt1Var), context);
        this.a.put(gVar, x54VarA2);
        rk2Var.a(new xk2$a(this, gVar));
        if (z) {
            x54VarA2.onStart();
        }
        return x54VarA2;
    }
}
