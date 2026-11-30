package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class hq3 {
    public static final List d = new ArrayList();
    public Object a;
    public sp4 b;
    public hq3 c;

    public hq3(Object obj, sp4 sp4Var) {
        this.a = obj;
        this.b = sp4Var;
    }

    public static hq3 a(sp4 sp4Var, Object obj) {
        List list = d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new hq3(obj, sp4Var);
                }
                hq3 hq3Var = (hq3) list.remove(size - 1);
                hq3Var.a = obj;
                hq3Var.b = sp4Var;
                hq3Var.c = null;
                return hq3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(hq3 hq3Var) {
        hq3Var.a = null;
        hq3Var.b = null;
        hq3Var.c = null;
        List list = d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(hq3Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
