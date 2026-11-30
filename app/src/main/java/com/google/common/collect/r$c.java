package com.google.common.collect;

import defpackage.e65;
import defpackage.j82;
import defpackage.k82;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class r$c extends r {
    @Override // com.google.common.collect.r
    public v createEntrySet() {
        return new r$c$a(this);
    }

    @Override // com.google.common.collect.r
    public v createKeySet() {
        return new j82(this);
    }

    @Override // com.google.common.collect.r
    public o createValues() {
        return new k82(this);
    }

    public abstract e65 entryIterator();

    @Override // com.google.common.collect.r, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.r, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.r, java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.r
    public Object writeReplace() {
        return super.writeReplace();
    }
}
