package com.google.common.collect;

import defpackage.z0;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$d$a$a extends z0 {
    public final /* synthetic */ Map$Entry a;
    public final /* synthetic */ r$d$a b;

    public r$d$a$a(r$d$a r_d_a, Map$Entry map$Entry) {
        this.a = map$Entry;
        this.b = r_d_a;
    }

    public v a() {
        return v.of(this.a.getValue());
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public Object getKey() {
        return this.a.getKey();
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public /* bridge */ /* synthetic */ Object getValue() {
        return a();
    }
}
