package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class h54 {
    public final Map a = new HashMap();

    public h54(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            h54$a h54_a = (h54$a) it.next();
            this.a.put(h54_a.b(), h54_a.a());
        }
    }
}
