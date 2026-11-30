package com.google.common.collect;

import java.util.Collection;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c0$d$a$a extends e0$a {
    public final /* synthetic */ Map$Entry a;
    public final /* synthetic */ c0$d$a b;

    public c0$d$a$a(c0$d$a c0_d_a, Map$Entry map$Entry) {
        this.a = map$Entry;
        this.b = c0_d_a;
    }

    @Override // com.google.common.collect.d0$a
    public int getCount() {
        return ((Collection) this.a.getValue()).size();
    }

    @Override // com.google.common.collect.d0$a
    public Object getElement() {
        return this.a.getKey();
    }
}
