package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vl4 extends rl4 {
    public final List a;

    public vl4(List list) {
        this.a = Collections.unmodifiableList(list);
    }

    public static vl4 d(op3 op3Var) {
        int iQ = op3Var.Q();
        ArrayList arrayList = new ArrayList(iQ);
        for (int i = 0; i < iQ; i++) {
            arrayList.add(vl4$c.a(op3Var));
        }
        return new vl4(arrayList);
    }
}
