package com.google.common.collect;

import defpackage.id2;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class z$l extends AbstractMap {
    public abstract Iterator a();

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        id2.c(a());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return new z$l$a(this);
    }
}
