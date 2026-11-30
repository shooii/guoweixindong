package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class v20 {
    public static u20 a(List list) {
        if (list.isEmpty()) {
            return c();
        }
        return list.size() == 1 ? (u20) list.get(0) : new v20$a(list);
    }

    public static u20 b(u20... u20VarArr) {
        return a(Arrays.asList(u20VarArr));
    }

    public static u20 c() {
        return new v20$b();
    }
}
