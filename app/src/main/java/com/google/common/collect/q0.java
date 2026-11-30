package com.google.common.collect;

import defpackage.co3;
import defpackage.dm2;
import defpackage.fw3;
import defpackage.uv1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class q0 {
    public static int a(List list, uv1 uv1Var, Comparable comparable, q0$c q0_c, q0$b q0_b) {
        fw3.n(comparable);
        return b(list, uv1Var, comparable, co3.natural(), q0_c, q0_b);
    }

    public static int b(List list, uv1 uv1Var, Object obj, Comparator comparator, q0$c q0_c, q0$b q0_b) {
        return c(dm2.j(list, uv1Var), obj, comparator, q0_c, q0_b);
    }

    public static int c(List list, Object obj, Comparator comparator, q0$c q0_c, q0$b q0_b) {
        fw3.n(comparator);
        fw3.n(list);
        fw3.n(q0_c);
        fw3.n(q0_b);
        if (!(list instanceof RandomAccess)) {
            list = new ArrayList(list);
        }
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            int iCompare = comparator.compare(obj, list.get(i2));
            if (iCompare < 0) {
                size = i2 - 1;
            } else {
                if (iCompare <= 0) {
                    return i + q0_c.resultIndex(comparator, obj, list.subList(i, size + 1), i2 - i);
                }
                i = i2 + 1;
            }
        }
        return q0_b.resultIndex(i);
    }
}
