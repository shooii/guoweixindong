package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j03 {
    public final y23 a;
    public final j03$a b;

    public j03(y23 y23Var) {
        this.b = new j03$a();
        this.a = y23Var;
    }

    public static Class b(Object obj) {
        return obj.getClass();
    }

    public synchronized void a(Class cls, Class cls2, i03 i03Var) {
        this.a.b(cls, cls2, i03Var);
        this.b.a();
    }

    public synchronized List c(Class cls) {
        return this.a.g(cls);
    }

    public List d(Object obj) {
        List listE = e(b(obj));
        if (listE.isEmpty()) {
            throw new z44$c(obj);
        }
        int size = listE.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            h03 h03Var = (h03) listE.get(i);
            if (h03Var.a(obj)) {
                if (z) {
                    arrayList = new ArrayList(size - i);
                    z = false;
                }
                arrayList.add(h03Var);
            }
        }
        if (arrayList.isEmpty()) {
            throw new z44$c(obj, (List<h03>) listE);
        }
        return arrayList;
    }

    public final synchronized List e(Class cls) {
        List listB;
        listB = this.b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.a.e(cls));
            this.b.c(cls, listB);
        }
        return listB;
    }

    public j03(rv3 rv3Var) {
        this(new y23(rv3Var));
    }
}
