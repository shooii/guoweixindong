package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s$g implements Serializable {
    final s multimap;

    public s$g(s sVar) {
        this.multimap = sVar;
    }

    public Object readResolve() {
        return this.multimap.keys();
    }
}
