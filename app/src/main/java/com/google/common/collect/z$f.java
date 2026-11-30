package com.google.common.collect;

import defpackage.w25;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class z$f extends w25 {
    public z$f(Iterator it) {
        super(it);
    }

    @Override // defpackage.w25
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        return b((Map$Entry) obj);
    }

    public Object b(Map$Entry map$Entry) {
        return map$Entry.getValue();
    }
}
