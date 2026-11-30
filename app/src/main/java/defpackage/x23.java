package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x23 implements h03 {
    public final List a;
    public final rv3 b;

    public x23(List list, rv3 rv3Var) {
        this.a = list;
        this.b = rv3Var;
    }

    @Override // defpackage.h03
    public boolean a(Object obj) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((h03) it.next()).a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.h03
    public h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        h03$a h03_aB;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        fi2 fi2Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            h03 h03Var = (h03) this.a.get(i3);
            if (h03Var.a(obj) && (h03_aB = h03Var.b(obj, i, i2, jn3Var)) != null) {
                fi2Var = h03_aB.a;
                arrayList.add(h03_aB.c);
            }
        }
        if (arrayList.isEmpty() || fi2Var == null) {
            return null;
        }
        return new h03$a(fi2Var, new x23$a(arrayList, this.b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + '}';
    }
}
