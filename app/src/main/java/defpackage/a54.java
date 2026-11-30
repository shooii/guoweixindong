package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class a54 implements ur2$a {
    public final List a;
    public final List b;
    public final Set c = new HashSet(3);

    public a54(List list) {
        this.a = list;
        this.b = new ArrayList(list.size());
    }

    public final void a(ur2 ur2Var) {
        if (this.b.contains(ur2Var)) {
            return;
        }
        boolean zContains = this.c.contains(ur2Var);
        Set set = this.c;
        if (zContains) {
            qh4.a("Cyclic dependency chain found: ", set);
            return;
        }
        set.add(ur2Var);
        ur2Var.b(this);
        this.c.remove(ur2Var);
        if (this.b.contains(ur2Var)) {
            return;
        }
        boolean zIsAssignableFrom = zk0.class.isAssignableFrom(ur2Var.getClass());
        List list = this.b;
        if (zIsAssignableFrom) {
            list.add(0, ur2Var);
        } else {
            list.add(ur2Var);
        }
    }

    public List b() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a((ur2) it.next());
        }
        return this.b;
    }
}
