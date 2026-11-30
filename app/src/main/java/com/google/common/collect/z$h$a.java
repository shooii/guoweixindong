package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class z$h$a extends z$j {
    public final /* synthetic */ z$h a;

    public z$h$a(z$h z_h) {
        this.a = z_h;
    }

    @Override // com.google.common.collect.z$j
    public Map a() {
        return this.a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.a.c();
    }
}
