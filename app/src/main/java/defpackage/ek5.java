package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ek5 {
    public static Map b = new HashMap();
    public fk5 a;

    public ek5(Context context, dk5 dk5Var) {
        try {
            this.a = new fk5(context.getApplicationContext(), dk5Var.a(), dk5Var);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized dk5 a(Class cls) {
        try {
            if (b.get(cls) == null) {
                b.put(cls, cls.newInstance());
            }
            ch5.a(b.get(cls));
        } catch (Throwable th) {
            throw th;
        }
        return null;
    }

    public final List b(String str, Class cls) {
        return d(str, cls);
    }

    public final void c(Object obj, String str) {
        throw null;
    }

    public final List d(String str, Class cls) {
        throw null;
    }
}
