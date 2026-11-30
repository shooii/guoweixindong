package com.google.common.collect;

import defpackage.xm5;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class o$b {
    public static int f(int i, int i2) {
        if (i2 < 0) {
            xm5.a("cannot store more than MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public abstract o$b a(Object obj);

    public o$b b(Object... objArr) {
        for (Object obj : objArr) {
            a(obj);
        }
        return this;
    }

    public o$b c(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }

    public o$b d(Iterator it) {
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }

    public abstract o e();
}
