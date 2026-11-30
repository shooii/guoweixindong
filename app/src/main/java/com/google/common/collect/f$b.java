package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class f$b extends z$h {
    public final /* synthetic */ f d;

    public f$b(f fVar) {
        this.d = fVar;
    }

    @Override // com.google.common.collect.z$h
    public Iterator c() {
        return this.d.b();
    }

    @Override // com.google.common.collect.z$h
    public NavigableMap d() {
        return this.d;
    }

    public /* synthetic */ f$b(f fVar, f$a f_a) {
        this(fVar);
    }
}
