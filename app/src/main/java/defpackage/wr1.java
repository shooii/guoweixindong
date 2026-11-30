package defpackage;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wr1 {
    public final CaptureSessionOnClosedNotCalledQuirk a;

    public wr1(xz3 xz3Var) {
        this.a = (CaptureSessionOnClosedNotCalledQuirk) xz3Var.b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    public final void a(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            lu4 lu4Var = (lu4) it.next();
            lu4Var.n().s(lu4Var);
        }
    }

    public final void b(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            lu4 lu4Var = (lu4) it.next();
            lu4Var.n().t(lu4Var);
        }
    }

    public void c(lu4 lu4Var, List list, List list2, wr1$a wr1_a) {
        lu4 lu4Var2;
        lu4 lu4Var3;
        if (d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext() && (lu4Var3 = (lu4) it.next()) != lu4Var) {
                linkedHashSet.add(lu4Var3);
            }
            b(linkedHashSet);
        }
        wr1_a.a(lu4Var);
        if (d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it2 = list2.iterator();
            while (it2.hasNext() && (lu4Var2 = (lu4) it2.next()) != lu4Var) {
                linkedHashSet2.add(lu4Var2);
            }
            a(linkedHashSet2);
        }
    }

    public boolean d() {
        return this.a != null;
    }
}
