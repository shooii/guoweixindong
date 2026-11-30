package defpackage;

import java.util.HashMap;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class th1 extends cb4 {
    public final HashMap e = new HashMap();

    @Override // defpackage.cb4
    public cb4$c c(Object obj) {
        return (cb4$c) this.e.get(obj);
    }

    public boolean contains(Object obj) {
        return this.e.containsKey(obj);
    }

    @Override // defpackage.cb4
    public Object h(Object obj, Object obj2) {
        cb4$c cb4_cC = c(obj);
        if (cb4_cC != null) {
            return cb4_cC.b;
        }
        this.e.put(obj, g(obj, obj2));
        return null;
    }

    @Override // defpackage.cb4
    public Object i(Object obj) {
        Object objI = super.i(obj);
        this.e.remove(obj);
        return objI;
    }

    public Map$Entry j(Object obj) {
        if (contains(obj)) {
            return ((cb4$c) this.e.get(obj)).d;
        }
        return null;
    }
}
