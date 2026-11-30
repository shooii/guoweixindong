package com.google.common.collect;

import defpackage.b33;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$a extends c0$c {
    public final /* synthetic */ d a;

    public d$a(d dVar) {
        this.a = dVar;
    }

    @Override // com.google.common.collect.c0$c
    public b33 a() {
        return this.a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.a.entryIterator();
    }
}
