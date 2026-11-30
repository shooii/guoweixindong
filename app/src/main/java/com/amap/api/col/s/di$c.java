package com.amap.api.col.s;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class di$c {
    Map<String, List<di$a>> a;
    Map<String, String> b;

    private di$c() {
        this.a = new HashMap(8);
        this.b = new HashMap(8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && di$c.class == obj.getClass()) {
            di$c di_c = (di$c) obj;
            if (this.a.equals(di_c.a) && this.b.equals(di_c.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Map<String, List<di$a>> map = this.a;
        int iHashCode = map != null ? map.hashCode() : 0;
        Map<String, String> map2 = this.b;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public /* synthetic */ di$c(byte b) {
        this();
    }
}
