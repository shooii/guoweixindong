package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cl5$c {
    public Map a;
    public Map b;

    public cl5$c() {
        this.a = new HashMap(8);
        this.b = new HashMap(8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cl5$c.class == obj.getClass()) {
            cl5$c cl5_c = (cl5$c) obj;
            if (this.a.equals(cl5_c.a) && this.b.equals(cl5_c.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Map map = this.a;
        int iHashCode = map != null ? map.hashCode() : 0;
        Map map2 = this.b;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public /* synthetic */ cl5$c(byte b) {
        this();
    }
}
