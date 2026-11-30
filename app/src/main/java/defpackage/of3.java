package defpackage;

import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class of3 extends ce3 {
    public of3(Class cls, long j, List list) {
        super(cls, null, null, j, list);
    }

    @Override // defpackage.ce3, defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.d) {
            writeJSONB(ig2Var, obj, obj2, type, j);
            return;
        }
        if (hasFilter(ig2Var)) {
            writeWithFilter(ig2Var, obj);
            return;
        }
        ig2Var.E0();
        if ((ig2Var.U(j) & (ig2$b.WriteClassName.mask | ig2$b.WriteThrowableClassName.mask)) != 0) {
            writeTypeInfo(ig2Var);
        }
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((gm1) it.next()).l(ig2Var, obj);
        }
        ig2Var.i();
    }

    @Override // defpackage.ce3, defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        d(ig2Var);
        int size = this.h.size();
        ig2Var.E0();
        for (int i = 0; i < size; i++) {
            ((gm1) this.h.get(i)).l(ig2Var, obj);
        }
        ig2Var.i();
    }
}
