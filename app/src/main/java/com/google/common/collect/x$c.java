package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class x$c extends r$e {
    private static final long serialVersionUID = 0;
    private final Comparator<Object> comparator;

    public x$c(x xVar) {
        super(xVar);
        this.comparator = xVar.comparator();
    }

    @Override // com.google.common.collect.r$e
    public x$b makeBuilder(int i) {
        return new x$b(this.comparator);
    }

    @Override // com.google.common.collect.r$e
    public /* bridge */ /* synthetic */ r$b makeBuilder(int i) {
        return makeBuilder(i);
    }
}
