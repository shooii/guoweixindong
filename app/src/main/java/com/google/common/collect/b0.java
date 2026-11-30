package com.google.common.collect;

import defpackage.co3;
import defpackage.df0;
import defpackage.fw3;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class b0 {
    public /* synthetic */ b0(a0 a0Var) {
        this();
    }

    public static b0$f a() {
        return b(8);
    }

    public static b0$f b(int i) {
        df0.b(i, "expectedKeys");
        return new b0$a(i);
    }

    public static b0$f c() {
        return d(co3.natural());
    }

    public static b0$f d(Comparator comparator) {
        fw3.n(comparator);
        return new b0$b(comparator);
    }

    public b0() {
    }
}
