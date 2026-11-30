package com.google.common.collect;

import defpackage.df0;
import defpackage.fw3;
import defpackage.uv1;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class i {
    public static boolean a(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static StringBuilder b(int i) {
        df0.b(i, "size");
        return new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
    }

    public static boolean c(Collection collection, Object obj) {
        fw3.n(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static String d(Collection collection) {
        StringBuilder sbB = b(collection.size());
        sbB.append('[');
        boolean z = true;
        for (Object obj : collection) {
            if (!z) {
                sbB.append(", ");
            }
            if (obj == collection) {
                sbB.append("(this Collection)");
            } else {
                sbB.append(obj);
            }
            z = false;
        }
        sbB.append(']');
        return sbB.toString();
    }

    public static Collection e(Collection collection, uv1 uv1Var) {
        return new i$b(collection, uv1Var);
    }
}
