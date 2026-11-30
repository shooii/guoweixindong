package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class id1 {
    public static final Object a = new Object();
    public static final Map b = new HashMap();

    public static w30 a(Object obj) {
        w30 w30Var;
        synchronized (a) {
            w30Var = (w30) b.get(obj);
        }
        return w30Var == null ? w30.a : w30Var;
    }
}
