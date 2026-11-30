package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nb5 {
    public final Map a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((hb5) it.next()).clear$lifecycle_viewmodel_release();
        }
        this.a.clear();
    }

    public final hb5 b(String str) {
        str.getClass();
        return (hb5) this.a.get(str);
    }

    public final Set c() {
        return new HashSet(this.a.keySet());
    }

    public final void d(String str, hb5 hb5Var) {
        str.getClass();
        hb5Var.getClass();
        hb5 hb5Var2 = (hb5) this.a.put(str, hb5Var);
        if (hb5Var2 != null) {
            hb5Var2.clear$lifecycle_viewmodel_release();
        }
    }
}
