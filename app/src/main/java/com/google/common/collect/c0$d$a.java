package com.google.common.collect;

import defpackage.w25;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c0$d$a extends w25 {
    public final /* synthetic */ c0$d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0$d$a(c0$d c0_d, Iterator it) {
        super(it);
        this.b = c0_d;
    }

    @Override // defpackage.w25
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        return b((Map$Entry) obj);
    }

    public d0$a b(Map$Entry map$Entry) {
        return new c0$d$a$a(this, map$Entry);
    }
}
