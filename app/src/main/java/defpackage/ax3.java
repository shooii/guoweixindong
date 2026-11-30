package defpackage;

import android.graphics.Rect;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ax3 {
    public List a(List list, xi4 xi4Var) {
        if (xi4Var == null) {
            return list;
        }
        Collections.sort(list, new ax3$a(this, xi4Var));
        return list;
    }

    public xi4 b(List list, xi4 xi4Var) {
        List listA = a(list, xi4Var);
        Objects.toString(xi4Var);
        Objects.toString(listA);
        return (xi4) listA.get(0);
    }

    public abstract float c(xi4 xi4Var, xi4 xi4Var2);

    public abstract Rect d(xi4 xi4Var, xi4 xi4Var2);
}
