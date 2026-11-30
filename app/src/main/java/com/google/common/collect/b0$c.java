package com.google.common.collect;

import defpackage.df0;
import defpackage.mr4;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b0$c implements mr4, Serializable {
    private final int expectedValuesPerKey;

    public b0$c(int i) {
        this.expectedValuesPerKey = df0.b(i, "expectedValuesPerKey");
    }

    @Override // defpackage.mr4
    public List<Object> get() {
        return new ArrayList(this.expectedValuesPerKey);
    }

    @Override // defpackage.mr4
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
