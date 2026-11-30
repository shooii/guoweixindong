package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b0$b extends b0$f {
    public final /* synthetic */ Comparator a;

    public b0$b(Comparator comparator) {
        this.a = comparator;
    }

    @Override // com.google.common.collect.b0$f
    public Map c() {
        return new TreeMap(this.a);
    }
}
