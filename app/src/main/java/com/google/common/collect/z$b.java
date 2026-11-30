package com.google.common.collect;

import defpackage.uv1;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class z$b implements uv1 {
    public final /* synthetic */ z$k a;

    public z$b(z$k z_k) {
        this.a = z_k;
    }

    public Object a(Map$Entry map$Entry) {
        return this.a.a(map$Entry.getKey(), map$Entry.getValue());
    }

    @Override // defpackage.uv1
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((Map$Entry) obj);
    }
}
