package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xz3 {
    public final List a;

    public xz3(List list) {
        this.a = new ArrayList(list);
    }

    public static String d(xz3 xz3Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = xz3Var.a.iterator();
        while (it.hasNext()) {
            arrayList.add(((tz3) it.next()).getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    public boolean a(Class cls) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((tz3) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public tz3 b(Class cls) {
        for (tz3 tz3Var : this.a) {
            if (tz3Var.getClass() == cls) {
                return tz3Var;
            }
        }
        return null;
    }

    public List c(Class cls) {
        ArrayList arrayList = new ArrayList();
        for (tz3 tz3Var : this.a) {
            if (cls.isAssignableFrom(tz3Var.getClass())) {
                arrayList.add(tz3Var);
            }
        }
        return arrayList;
    }
}
