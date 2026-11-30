package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zj2 implements s40 {
    public final int b;

    public zj2(int i) {
        this.b = i;
    }

    @Override // defpackage.s40
    public List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v40 v40Var = (v40) it.next();
            hw3.b(v40Var instanceof w40, "The camera info doesn't contain internal implementation.");
            if (v40Var.i() == this.b) {
                arrayList.add(v40Var);
            }
        }
        return arrayList;
    }

    public int b() {
        return this.b;
    }
}
