package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class l$b implements Serializable {
    private static final long serialVersionUID = 0;
    private final k domain;

    private l$b(k kVar) {
        this.domain = kVar;
    }

    private Object readResolve() {
        return new l(this.domain);
    }

    public /* synthetic */ l$b(k kVar, l$a l_a) {
        this(kVar);
    }
}
