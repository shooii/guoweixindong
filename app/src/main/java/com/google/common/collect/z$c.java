package com.google.common.collect;

import defpackage.z0;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class z$c extends z0 {
    public final /* synthetic */ Map$Entry a;
    public final /* synthetic */ z$k b;

    public z$c(Map$Entry map$Entry, z$k z_k) {
        this.a = map$Entry;
        this.b = z_k;
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public Object getKey() {
        return this.a.getKey();
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public Object getValue() {
        return this.b.a(this.a.getKey(), this.a.getValue());
    }
}
