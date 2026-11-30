package androidx.lifecycle;

import defpackage.mb4;
import defpackage.tb4$b;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q {
    public static final q$a c = new q$a(null);
    public final Map a;
    public mb4 b;

    public q(Map map) {
        map.getClass();
        this.a = new LinkedHashMap();
        this.b = new mb4(map);
    }

    public final tb4$b a() {
        return this.b.b();
    }

    public q() {
        this.a = new LinkedHashMap();
        this.b = new mb4(null, 1, null);
    }
}
