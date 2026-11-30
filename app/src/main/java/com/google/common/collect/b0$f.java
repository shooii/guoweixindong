package com.google.common.collect;

import defpackage.df0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class b0$f {
    public b0$e a() {
        return b(2);
    }

    public b0$e b(int i) {
        df0.b(i, "expectedValuesPerKey");
        return new b0$f$a(this, i);
    }

    public abstract Map c();

    public b0$g d() {
        return e(2);
    }

    public b0$g e(int i) {
        df0.b(i, "expectedValuesPerKey");
        return new b0$f$b(this, i);
    }
}
