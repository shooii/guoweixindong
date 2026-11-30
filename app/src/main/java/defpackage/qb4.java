package defpackage;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class qb4 {
    public static Bundle a(Bundle bundle) {
        bundle.getClass();
        return bundle;
    }

    public static final boolean b(Bundle bundle, String str) {
        str.getClass();
        return bundle.containsKey(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: ki2 */
    public static final Bundle c(Bundle bundle, String str) throws ki2 {
        str.getClass();
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        rb4.a(str);
        throw new ki2();
    }

    public static final Bundle d(Bundle bundle, String str) {
        str.getClass();
        return bundle.getBundle(str);
    }

    public static final List e(Bundle bundle, String str) {
        str.getClass();
        return bundle.getStringArrayList(str);
    }

    public static final boolean f(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final Map g(Bundle bundle) {
        Map mapC = kr2.c(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            mapC.put(str, bundle.get(str));
        }
        return kr2.a(mapC);
    }
}
