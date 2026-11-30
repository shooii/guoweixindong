package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b44$b implements tb4$b {
    public final Set a;

    public b44$b(tb4 tb4Var) {
        tb4Var.getClass();
        this.a = new LinkedHashSet();
        tb4Var.c("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.tb4$b
    public Bundle a() {
        ep3[] ep3VarArr;
        Map mapG = lr2.g();
        if (mapG.isEmpty()) {
            ep3VarArr = new ep3[0];
        } else {
            ArrayList arrayList = new ArrayList(mapG.size());
            for (Map$Entry map$Entry : mapG.entrySet()) {
                arrayList.add(q45.a((String) map$Entry.getKey(), map$Entry.getValue()));
            }
            ep3VarArr = (ep3[]) arrayList.toArray(new ep3[0]);
        }
        Bundle bundleA = iu.a((ep3[]) Arrays.copyOf(ep3VarArr, ep3VarArr.length));
        ac4.d(ac4.a(bundleA), "classes_to_restore", pf0.j0(this.a));
        return bundleA;
    }

    public final void b(String str) {
        str.getClass();
        this.a.add(str);
    }
}
