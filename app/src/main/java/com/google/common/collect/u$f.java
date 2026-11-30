package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class u$f implements Serializable {
    private final p ranges;

    public u$f(p pVar) {
        this.ranges = pVar;
    }

    public Object readResolve() {
        if (this.ranges.isEmpty()) {
            return u.of();
        }
        return this.ranges.equals(p.of(g0.all())) ? u.all() : new u(this.ranges);
    }
}
