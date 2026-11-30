package defpackage;

import android.os.Bundle;
import androidx.lifecycle.q;
import androidx.lifecycle.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ob4 implements tb4$b {
    public final tb4 a;
    public boolean b;
    public Bundle c;
    public final lj2 d;

    public ob4(tb4 tb4Var, ob5 ob5Var) {
        tb4Var.getClass();
        ob5Var.getClass();
        this.a = tb4Var;
        this.d = rj2.a(new nb4(ob5Var));
    }

    public static pb4 b(ob5 ob5Var) {
        return t.e(ob5Var);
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
        Bundle bundleA2 = ac4.a(bundleA);
        Bundle bundle = this.c;
        if (bundle != null) {
            ac4.b(bundleA2, bundle);
        }
        for (Map$Entry map$Entry2 : d().a().entrySet()) {
            String str = (String) map$Entry2.getKey();
            Bundle bundleA3 = ((q) map$Entry2.getValue()).a().a();
            if (!qb4.f(qb4.a(bundleA3))) {
                ac4.c(bundleA2, str, bundleA3);
            }
        }
        this.b = false;
        return bundleA;
    }

    public final Bundle c(String str) {
        ep3[] ep3VarArr;
        str.getClass();
        e();
        Bundle bundle = this.c;
        if (bundle == null || !qb4.b(qb4.a(bundle), str)) {
            return null;
        }
        Bundle bundleD = qb4.d(qb4.a(bundle), str);
        if (bundleD == null) {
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
            bundleD = iu.a((ep3[]) Arrays.copyOf(ep3VarArr, ep3VarArr.length));
            ac4.a(bundleD);
        }
        ac4.e(ac4.a(bundle), str);
        if (qb4.f(qb4.a(bundle))) {
            this.c = null;
        }
        return bundleD;
    }

    public final pb4 d() {
        return (pb4) this.d.getValue();
    }

    public final void e() {
        ep3[] ep3VarArr;
        if (this.b) {
            return;
        }
        Bundle bundleA = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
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
        Bundle bundleA2 = iu.a((ep3[]) Arrays.copyOf(ep3VarArr, ep3VarArr.length));
        Bundle bundleA3 = ac4.a(bundleA2);
        Bundle bundle = this.c;
        if (bundle != null) {
            ac4.b(bundleA3, bundle);
        }
        if (bundleA != null) {
            ac4.b(bundleA3, bundleA);
        }
        this.c = bundleA2;
        this.b = true;
        d();
    }
}
