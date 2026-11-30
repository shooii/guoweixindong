package com.google.common.collect;

import defpackage.dm2;
import defpackage.vl2;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c0$e extends c0$f implements vl2 {
    public c0$e(vl2 vl2Var, z$k z_k) {
        super(vl2Var, z_k);
    }

    @Override // com.google.common.collect.c0$f
    public /* bridge */ /* synthetic */ Collection b(Object obj, Collection collection) {
        return c(obj, collection);
    }

    public List c(Object obj, Collection collection) {
        return dm2.j((List) collection, z.d(this.b, obj));
    }

    @Override // com.google.common.collect.c0$f, defpackage.b33
    public List get(Object obj) {
        return c(obj, this.a.get(obj));
    }

    @Override // com.google.common.collect.c0$f, defpackage.b33
    public /* bridge */ /* synthetic */ Collection get(Object obj) {
        return get(obj);
    }
}
